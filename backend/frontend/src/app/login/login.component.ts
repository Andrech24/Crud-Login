import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../core/auth.service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrl: '../app.css'
})
export class LoginComponent {
  correo: string = '';
  password: string = '';
  private authService = inject(AuthService);
  private router = inject(Router);

  login(): void {
    if (this.correo.trim() === '' || this.password.trim() === '') {
      alert('Debe ingresar correo y contraseña');
      return;
    }

    this.authService.login({
      correo: this.correo,
      password: this.password
    }).subscribe({
      next: () => {
        this.router.navigate(['/productos']);
      },
      error: (error) => {
        const mensaje = error?.error?.mensaje || 'Correo o contraseña incorrectos';
        alert(mensaje);
      }
    });
  }
}
