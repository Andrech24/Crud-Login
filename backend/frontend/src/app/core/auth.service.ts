import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private http = inject(HttpClient);
  private apiUrl = 'http://localhost:8080';

  login(datos: { correo: string; password: string }): Observable<any> {
    return this.http.post(`${this.apiUrl}/auth/login`, datos, {
      withCredentials: true
    });
  }

  register(datos: { correo: string; password: string }): Observable<any> {
    return this.http.post(`${this.apiUrl}/auth/register`, datos, {
      withCredentials: true
    });
  }

  verificarSesion(): Observable<any> {
    return this.http.get(`${this.apiUrl}/auth/verificar`, {
      withCredentials: true
    });
  }

  logout(): Observable<any> {
    return this.http.post(`${this.apiUrl}/auth/logout`, {}, {
      withCredentials: true
    });
  }
}
