# Catálogo de Eventos y Venues (versión sencilla)

Proyecto Spring Boot que guarda eventos y venues en memoria usando listas simples. La idea es practicar una arquitectura muy básica por capas (controller → service → repository) sin configuraciones extra.

## Requisitos
- Java 17 instalado.
- Maven Wrapper incluido (`mvnw` / `mvnw.cmd`), no hace falta tener Maven global.

## Cómo ejecutar
```bash
# Windows (PowerShell o CMD)
.\mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```
El servidor queda escuchando en `http://localhost:8080`.

## Capas del proyecto
- `dto/`: clases simples para transportar los datos de eventos y venues.
- `controller/`: expone los endpoints REST.
- `service/`: contiene reglas básicas como validar nombres vacíos.
- `repository/`: guarda los datos en listas en memoria y genera IDs incrementales.

## Endpoints disponibles
| Método | Ruta | Descripción |
|--------|------|-------------|
| POST   | `/events` | Crea un evento (requiere un `venueId` existente). |
| GET    | `/events` | Lista todos los eventos. |
| GET    | `/events/{id}` | Busca un evento por su ID. |
| PUT    | `/events/{id}` | Actualiza un evento existente. |
| DELETE | `/events/{id}` | Elimina un evento. |
| POST   | `/venues` | Crea un venue. |
| GET    | `/venues` | Lista todos los venues. |
| GET    | `/venues/{id}` | Busca un venue por su ID. |
| PUT    | `/venues/{id}` | Actualiza un venue. |
| DELETE | `/venues/{id}` | Elimina un venue. |

## Notas
- El perfil `dev` se activa por defecto (ver `application.properties`). También existe `application-test.properties` para futuras pruebas.
- Si reinicias la aplicación, los datos se pierden porque todo está en memoria.
