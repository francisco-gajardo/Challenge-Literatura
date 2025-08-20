# Biblioteca CLI (Spring Boot + PostgreSQL)

Aplicación de consola para registrar y consultar libros y autores.

## Requisitos
- Java 17+
- Maven 3.9+
- PostgreSQL 13+ (base de datos `biblioteca` creada)

## Configurar BD
1. Crear BD:
   ```sql
   CREATE DATABASE biblioteca;
   ```
2. Editar `src/main/resources/application.properties` con tu usuario/clave.

## Ejecutar
```bash
mvn spring-boot:run
```
El menú en consola ofrece:
```
Elija la opcion a traves de su numero:
1.- buscar libro por titulo
2.- listar libros regsitrados
3.- listar autores resgistrados
4.- listar autores vivos en un determinado año
5.- listar libros por idioma
0.- salir
```

## Datos de ejemplo
`data.sql` inserta autores y libros para probar rápidamente.
