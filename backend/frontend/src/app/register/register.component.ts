import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../core/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './register.component.html',
  styleUrl: '../app.css'
})
export class RegisterComponent {
  correo: string = '';
  password: string = '';
  private authService = inject(AuthService);
  private router = inject(Router);

  registrar(): void {
    if (this.correo.trim() === '' || this.password.trim() === '') {
      alert('Debe ingresar correo y contraseña');
      return;
    }

    this.authService.register({
      correo: this.correo,
      password: this.password
    }).subscribe({
      next: (respuesta) => {
        alert(respuesta.mensaje);
        this.router.navigate(['']);
      },
      error: (error) => {
        const mensaje = error?.error?.mensaje || 'No se pudo crear el usuario';
        alert(mensaje);
      }
    });
  }
}
