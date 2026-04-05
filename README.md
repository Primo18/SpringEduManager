# SpringEduManager

**Evaluación Módulo 6 — Desarrollo de aplicaciones JEE con Spring Framework**
Alkemy Bootcamp de Programación — 2026

---

## Descripcion del proyecto

Aplicación web educativa desarrollada con el ecosistema Spring que permite gestionar **estudiantes** y **cursos** de un bootcamp. Incluye autenticación con roles, persistencia con JPA y una API REST completa.

---

## Tecnologías utilizadas

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 17 | Lenguaje principal |
| Spring Boot | 3.2.4 | Framework base |
| Spring MVC | 6.x | Patrón MVC, controladores web |
| Spring Data JPA | 3.x | Acceso a datos / ORM |
| Spring Security | 6.x | Autenticación y autorización |
| Thymeleaf | 3.x | Motor de plantillas HTML |
| H2 Database | Runtime | Base de datos embebida |
| Maven | 3.x | Gestor de dependencias |

---

## Estructura del proyecto

```
SpringEduManager/
├── pom.xml
├── src/main/java/com/alkemy/springedumanager/
│   ├── SpringEduManagerApplication.java
│   ├── config/
│   │   └── SecurityConfig.java          # Configuración de Spring Security
│   ├── controller/
│   │   ├── HomeController.java          # Rutas / y /login
│   │   ├── EstudianteController.java    # CRUD web de estudiantes
│   │   ├── CursoController.java         # CRUD web de cursos
│   │   └── rest/
│   │       ├── EstudianteRestController.java  # API REST estudiantes
│   │       └── CursoRestController.java       # API REST cursos
│   ├── model/
│   │   ├── Estudiante.java              # Entidad JPA
│   │   └── Curso.java                   # Entidad JPA
│   ├── repository/
│   │   ├── EstudianteRepository.java    # JpaRepository
│   │   └── CursoRepository.java         # JpaRepository
│   └── service/
│       ├── EstudianteService.java        # Interfaz
│       ├── EstudianteServiceImpl.java    # Implementación
│       ├── CursoService.java             # Interfaz
│       └── CursoServiceImpl.java         # Implementación
└── src/main/resources/
    ├── application.properties            # Configuración general
    ├── data.sql                          # Datos de ejemplo
    ├── static/css/style.css              # Estilos
    └── templates/
        ├── index.html                    # Página de inicio
        ├── login.html                    # Formulario de login
        ├── cursos/
        │   ├── lista.html
        │   └── formulario.html
        └── estudiantes/
            ├── lista.html
            └── formulario.html
```

---

## Cómo ejecutar el proyecto

### Prerrequisitos
- Java 17+
- Maven 3.6+

### Pasos (Lección 1 — ciclo de vida Maven)

```bash
# 1. Limpiar el proyecto
mvn clean

# 2. Compilar e instalar dependencias
mvn install

# 3. Generar el JAR ejecutable
mvn package

# 4. Ejecutar la aplicación
mvn spring-boot:run
# o directamente:
java -jar target/SpringEduManager-1.0.0.jar
```

La aplicación queda disponible en: **http://localhost:8080**

---

## Credenciales de acceso

| Usuario | Contraseña | Rol | Permisos |
|---|---|---|---|
| `admin` | `admin123` | ADMIN | CRUD completo, crear/editar/eliminar cursos |
| `user` | `user123` | USER | Ver listados, agregar/editar estudiantes |

---

## Rutas de la aplicación web

| Ruta | Método | Acceso | Descripción |
|---|---|---|---|
| `/` o `/home` | GET | Público | Página de inicio |
| `/login` | GET/POST | Público | Login |
| `/logout` | GET | Autenticado | Cerrar sesión |
| `/cursos` | GET | Autenticado | Listar cursos |
| `/cursos/nuevo` | GET | ADMIN | Formulario nuevo curso |
| `/cursos/guardar` | POST | ADMIN | Guardar curso |
| `/cursos/editar/{id}` | GET | ADMIN | Editar curso |
| `/cursos/eliminar/{id}` | GET | ADMIN | Eliminar curso |
| `/estudiantes` | GET | Autenticado | Listar estudiantes |
| `/estudiantes/nuevo` | GET | Autenticado | Formulario nuevo estudiante |
| `/estudiantes/guardar` | POST | Autenticado | Guardar estudiante |
| `/estudiantes/editar/{id}` | GET | Autenticado | Editar estudiante |
| `/estudiantes/eliminar/{id}` | GET | ADMIN | Eliminar estudiante |

---

## API REST (Lección 5)

Base URL: `http://localhost:8080/api`

### Estudiantes

```
GET    /api/estudiantes          → Listar todos
GET    /api/estudiantes/{id}     → Buscar por ID
POST   /api/estudiantes          → Crear (ADMIN)
PUT    /api/estudiantes/{id}     → Actualizar (ADMIN)
DELETE /api/estudiantes/{id}     → Eliminar (ADMIN)
```

### Cursos

```
GET    /api/cursos               → Listar todos
GET    /api/cursos/{id}          → Buscar por ID
POST   /api/cursos               → Crear (ADMIN)
PUT    /api/cursos/{id}          → Actualizar (ADMIN)
DELETE /api/cursos/{id}          → Eliminar (ADMIN)
```

### Ejemplo con curl (Postman o RestTemplate)

```bash
# Listar cursos (sin auth)
curl http://localhost:8080/api/cursos

# Crear estudiante (con autenticación básica admin)
curl -X POST http://localhost:8080/api/estudiantes \
  -u admin:admin123 \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Laura","apellido":"Gomez","email":"laura@test.com","dni":"99887766"}'
```

---

## Consola H2 (base de datos embebida)

Disponible en: **http://localhost:8080/h2-console**

- JDBC URL: `jdbc:h2:mem:edudb`
- Usuario: `sa`
- Contraseña: *(vacía)*

![alt text](image.png)

---

## Lecciones completadas

- [x] **Lección 1** — Maven: pom.xml configurado, ciclo de vida (clean, install, package)
- [x] **Lección 2** — Spring MVC: entidades, controladores, vistas Thymeleaf, formularios
- [x] **Lección 3** — Spring Data JPA: repositorios, servicios, persistencia con H2
- [x] **Lección 4** — Spring Security: login/logout, roles ADMIN/USER, rutas protegidas
- [x] **Lección 5** — REST API: endpoints CRUD completos, validación con Postman/curl


![alt text](image-4.png)
![alt text](image-1.png)
![alt text](image-2.png)
![alt text](image-3.png)
![alt text](image-5.png)