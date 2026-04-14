import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { AuthService } from '../core/auth.service';

interface Producto {
  id?: number;
  nombre: string;
  descripcion: string;
  precio: number;
  stock: number;
}

@Component({
  selector: 'app-productos',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './productos.html',
  styleUrl: './productos.css'
})
export class Productos implements OnInit {
  private http = inject(HttpClient);
  private authService = inject(AuthService);
  private router = inject(Router);
  private apiUrl = 'http://localhost:8080/productos';

  productos: Producto[] = [];
  producto: Producto = this.nuevoProducto();
  editando = false;

  ngOnInit(): void {
    this.listarProductos();
  }

  nuevoProducto(): Producto {
    return {
      nombre: '',
      descripcion: '',
      precio: 0,
      stock: 0
    };
  }

  listarProductos(): void {
    this.http.get<Producto[]>(this.apiUrl, { withCredentials: true }).subscribe({
      next: (respuesta) => {
        this.productos = respuesta;
      },
      error: () => {
        alert('Debe iniciar sesión para ver los productos');
        this.router.navigate(['']);
      }
    });
  }

  guardarProducto(): void {
    if (
      this.producto.nombre.trim() === '' ||
      this.producto.descripcion.trim() === '' ||
      this.producto.precio <= 0 ||
      this.producto.stock < 0
    ) {
      alert('Complete correctamente todos los campos');
      return;
    }

    if (this.editando && this.producto.id) {
      this.http.put(`${this.apiUrl}/${this.producto.id}`, this.producto, { withCredentials: true }).subscribe({
        next: () => {
          alert('Producto actualizado correctamente');
          this.cancelarEdicion();
          this.listarProductos();
        },
        error: () => {
          alert('No se pudo actualizar el producto');
        }
      });
    } else {
      this.http.post(this.apiUrl, this.producto, { withCredentials: true }).subscribe({
        next: () => {
          alert('Producto creado correctamente');
          this.producto = this.nuevoProducto();
          this.listarProductos();
        },
        error: () => {
          alert('No se pudo crear el producto');
        }
      });
    }
  }

  editarProducto(producto: Producto): void {
    this.producto = { ...producto };
    this.editando = true;
  }

  eliminarProducto(id?: number): void {
    if (!id) {
      return;
    }

    this.http.delete(`${this.apiUrl}/${id}`, { withCredentials: true }).subscribe({
      next: () => {
        alert('Producto eliminado correctamente');
        this.listarProductos();
      },
      error: () => {
        alert('No se pudo eliminar el producto');
      }
    });
  }

  cancelarEdicion(): void {
    this.producto = this.nuevoProducto();
    this.editando = false;
  }

  cerrarSesion(): void {
    this.authService.logout().subscribe({
      next: () => {
        this.router.navigate(['']);
      },
      error: () => {
        this.router.navigate(['']);
      }
    });
  }
}
