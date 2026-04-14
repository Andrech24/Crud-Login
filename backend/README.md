#  Gym Store - Aplicación Web CRUD con Login

##  Descripción del Proyecto

Este proyecto consiste en el desarrollo de una aplicación web tipo tienda de ropa deportiva, creada como parte de una tarea académica.

La aplicación permite a los usuarios registrarse, iniciar sesión y acceder a una sección protegida donde pueden gestionar productos mediante operaciones CRUD (Crear, Leer, Actualizar y Eliminar).

El sistema fue desarrollado utilizando:

- Frontend: Angular  
- Backend: Spring Boot  
- Base de datos: Supabase (PostgreSQL)  

---

##  Objetivo

Aplicar el patrón MVC y desarrollar una aplicación funcional que incluya:

- Sistema de autenticación (Login)  
- Rutas protegidas  
- Operaciones CRUD  
- Conexión a base de datos  

---

##  Arquitectura

El proyecto sigue una arquitectura cliente-servidor:

###  Frontend (Angular)
- Manejo de vistas (login, registro, productos)  
- Navegación mediante rutas  
- Consumo del backend mediante peticiones HTTP  

###  Backend (Spring Boot)
- Lógica del sistema  
- Controladores (AuthController, ProductoController)  
- Persistencia de datos con JPA  
- Manejo de sesión con HttpSession  

###  Base de datos (Supabase)
- PostgreSQL en la nube  
- Almacenamiento de usuarios y productos  

---

##  Patrón MVC

Se aplicó el patrón Modelo - Vista - Controlador:

- Modelo: Entidades `Usuario` y `Producto`  
- Vista: Componentes de Angular  
- Controlador: Controladores en Spring Boot  

---

##  Autenticación

El sistema implementa autenticación mediante login:

- Registro de nuevos usuarios  
- Validación de credenciales  
- Creación de sesión con HttpSession  
- Restricción de acceso a rutas protegidas  

---

##  Funcionalidades CRUD

En la sección de productos se pueden realizar las siguientes operaciones:

- Crear productos  
- Listar productos  
- Editar productos  
- Eliminar productos  


---

## 🗄️ Base de Datos

El sistema utiliza Supabase con PostgreSQL.

### Tabla: usuarios
- id  
- correo  
- password  

### Tabla: productos
- id  
- nombre  
- descripcion  
- precio  
- stock  

---

##  Endpoints principales

### Autenticación
- POST /auth/login  
- POST /auth/register  
- POST /auth/logout  

### Productos
- GET /productos  
- POST /productos  
- PUT /productos/{id}  
- DELETE /productos/{id}  

---

##  Requisitos cumplidos

 Aplicación con patrón MVC  
 Sistema de autenticación (login)  
 Rutas protegidas  
 CRUD completo  
 Conexión a base de datos  
 Uso de Angular y Spring Boot  

---

## 👨 Autor

Andrés Chicaiza  

---

##  Notas

- El sistema utiliza autenticación básica con sesión.  
- No se implementó encriptación de contraseñas ya que es un proyecto académico.  
- El acceso a productos está restringido a usuarios autenticados.  

---