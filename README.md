# 📚 ForoHub - Challenge Alura Latam

¡Bienvenido al backend del foro! Esta API REST permite a los usuarios gestionar tópicos de discusión, incluyendo la creación, listado, actualización y eliminación de los mismos, todo protegido mediante autenticación JWT.

## 🚀 Tecnologías Utilizadas

* **Java 17**
* **Spring Boot 3**
* **Spring Security** (Autenticación y Autorización)
* **JWT (JSON Web Token)**
* **Spring Data JPA** (Hibernate)
* **MySQL** (Base de datos)
* **Flyway** (Migraciones de base de datos)
* **Lombok**
* **Maven**

## ✨ Funcionalidades

### 🔐 Autenticación
* **Login de Usuarios:** `/login`
    * Recibe credenciales (email/clave) y retorna un Token JWT.
    * Este token debe enviarse en el header `Authorization: Bearer <token>` para todas las demás peticiones.

### 📝 Gestión de Tópicos
* **Crear Tópico:** `POST /topicos`
* **Listar Tópicos:** `GET /topicos` (Incluye paginación)
* **Detalle de un Tópico:** `GET /topicos/{id}`
* **Actualizar Tópico:** `PUT /topicos`
* **Eliminar Tópico:** `DELETE /topicos/{id}`

## 🛠️ Cómo ejecutar el proyecto

1.  Clonar el repositorio:
    ```bash
    git clone [https://github.com/FaustoTraversaro/forohub-challenge.git](https://github.com/FaustoTraversaro/forohub-challenge.git)
    ```
2.  Configurar las variables de entorno o el archivo `application.properties` con tus credenciales de MySQL.
3.  Ejecutar el proyecto desde IntelliJ IDEA o mediante consola:
    ```bash
    mvn spring-boot:run
    ```

## 🧪 Pruebas (Endpoints)

Puedes probar la API importando la colección de endpoints en **Postman** o **Insomnia**.

1.  Registra un usuario manualmente en la BD (o usa el `CommandLineRunner` incluido).
2.  Realiza el login para obtener el Token.
3.  Usa el token para crear y consultar tópicos.

---
Hecho por [Fausto Traversaro](https://github.com/FaustoTraversaro) 👨‍💻