# Control de Stock de Productos

API REST para administrar productos y usuarios. Ejercicio de entrevista.

## Tecnologías

- Java 21
- Spring Boot 3.3.2 (Web, Data JPA, Validation)
- Base de datos H2 en memoria
- BCrypt (Spring Security Crypto) para cifrar contraseñas
- Lombok
- Maven

## Estructura

```
task-manager/src/main/java/com/example/taskmanager
├── config       # Configuración (cifrado de contraseñas)
├── controller   # Endpoints REST
├── dto          # Objetos de petición y respuesta
├── model        # Entidades JPA
├── repository   # Acceso a datos
└── service      # Lógica de negocio y validaciones
```

## Cómo ejecutarlo

Requisitos: JDK 21 y Maven.

```bash
git clone https://github.com/DilanUC10-pixel/Entrevista.git
cd Entrevista/task-manager
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

## Consola H2

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:taskdb`
- Usuario: `sa`
- Contraseña: vacía

Los datos se pierden al detener la aplicación.

## Endpoints

### Productos

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/api/producto` | Registrar producto |
| GET | `/api/producto` | Listar productos |
| GET | `/api/producto/{id}` | Buscar por ID |
| PUT | `/api/producto/{id}` | Actualizar producto |
| DELETE | `/api/producto/{id}` | Eliminar producto |

```json
{
  "nombre": "Teclado",
  "descripcion": "Teclado mecánico",
  "precio": 599.90,
  "cantidad": 10
}
```

### Usuarios

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/api/usuarios` | Registrar usuario |
| POST | `/api/usuarios/login` | Iniciar sesión |
| GET | `/api/usuarios` | Listar usuarios |
| GET | `/api/usuarios/{id}` | Buscar por ID |
| PUT | `/api/usuarios/{id}` | Actualizar usuario |
| DELETE | `/api/usuarios/{id}` | Eliminar usuario |

Registro:

```json
{
  "nombre": "Juan",
  "apellidoPaterno": "Pérez",
  "apellidoMaterno": "López",
  "telefono": "5512345678",
  "correo": "juan.perez@example.com",
  "direccion": "Av. Reforma 123, Ciudad de México",
  "contrasena": "Segura123"
}
```

Login:

```json
{
  "correo": "juan.perez@example.com",
  "contrasena": "Segura123"
}
```

## Validaciones

**Productos**
- Nombre obligatorio, máximo 100 caracteres.
- Descripción opcional, máximo 255 caracteres.
- Precio obligatorio y mayor a cero.
- Cantidad obligatoria y no negativa.

**Usuarios**
- Nombre obligatorio.
- Correo con formato válido y sin repetirse.
- Contraseña de al menos 8 caracteres al registrarse; se guarda cifrada y no se devuelve en las respuestas.

## Mejoras pendientes

- Proteger los endpoints con Spring Security y JWT.
- Control de ventas con descuento de stock.
- Pruebas unitarias con JUnit y Mockito.
- Documentación con Swagger.
