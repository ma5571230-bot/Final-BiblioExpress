
# Evidencias — BiblioExpress (Programación III)

## 1. Arquitectura y Programación Orientada a Objetos (POO)
El proyecto está organizado en capas dentro de `src/main/java/com/biblioexpress`: Ruta estandar de carpetas y paquetes donde se acomodan las clases java del proyecto
* **`controller` (`BibliotecaController.java`)**: expone los endpoints REST y delega la lógica de negocio al servicio.
* **`service` (`BibliotecaService.java`)**: coordina préstamos, devoluciones, cálculo de multas y depuración de duplicados.
* **`model`**: modela el dominio mediante herencia y polimorfismo:
  * Materiales: `Material` (base/abstracta) con subclases `Libro` y `Revista`.
  * Socios: `Socio` con tipos como `SocioRegular` y `SocioPremium` (aplicando reglas/beneficios según categoría).
  * Estrategias de multa: `MultaStrategy` y sus implementaciones (`MultaNormal`, `MultaCampania`, `MultaFinDeSemana`).
* **`dto`**: objetos de transferencia (`PrestamoRequest`, `DevolucionRequest`, `DevolucionResponse`, `MaterialResponse`) para desacoplar las entradas y salidas JSON de las entidades internas.

## 2. Patrón de Diseño Strategy (Cálculo de Multas)
* **Problema**: calcular multas por atraso de forma flexible según el escenario (`normal`, `campania`, `findesemana`) sin llenar `BibliotecaService` de condicionales rígidos.
* **Solución**: se define la interfaz/estrategia `MultaStrategy` y cada regla concreta (`MultaNormal`, `MultaCampania`, `MultaFinDeSemana`) encapsula su propia fórmula de cálculo.
* **Beneficio**: permite intercambiar o agregar nuevas políticas de multa manteniendo el código limpio, extensible y fácil de probar.

## 3. Pruebas de Endpoints en Postman (`localhost:8080`)
Colección exportada en `postman/BiblioExpress.postman_collection.json`:

| Método  --> Ruta  --> Propósito  --> Resultado observado 
| `GET` --> `/api/materiales/disponibles`  --> Listar materiales disponibles  --> `200 OK` con materiales disponibles  
| `POST`--> `/api/prestamos/prestar`  --> Registrar préstamo (`socioId`, `codigoMaterial`)  --> `200 OK` (y el material pasa a no disponible) 
| `POST` --> `/api/prestamos/devolver` --> Registrar devolución y calcular multa (`diasAtraso`, `tipoMulta`)  --> `200 OK` con detalle de devolución y multa  
| `POST`  --> `/api/socios/depurar-duplicados`  --> Eliminar DNIs repetidos de una lista  --> `200 OK` con lista sin duplicados  


> **Nota técnica:** al probar rutas `POST` desde el navegador se produce `405 Method Not Allowed` porque el navegador envía `GET` por defecto; por eso las pruebas `POST` se realizan desde Postman con `Body -> raw -> JSON`.
> **Nota técnica 2:** Al enviar un socioId/CodigoMaterial inexistente, el servicio lanzó `IllegalArgumentException("Socio o material inexistente")`, pero Spring Boot respondió con un `500 Internal Server Error` genérico sin mostrar el mensaje en el JSON porque, sin un manejador de excepciones `(@RestControllerAdvice)`, trata esa excepción como error interno y oculta su detalle.

## 4. Checklist de Entrega
- [ ] `pom.xml` en la raíz del proyecto y compilación limpia con `mvn spring-boot:run`.
- [ ] Colección `.json` guardada en `postman/`.
- [ ] Archivo `EVIDENCIAS.md` completado con los resultados/capturas reales de tus pruebas.
- [ ] Repositorio subido a GitHub con estructura limpia (sin subir carpetas innecesarias como `target/`).
