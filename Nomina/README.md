# Camx Nomina

Sistema web JSF para calculo de nomina.

Camx Corporation Technology. Todos los derechos reservados.

## Requisitos

- JDK 17 o superior.
- Apache Maven 3.9 o superior.
- Apache Tomcat 10.1 o servidor compatible con Jakarta Servlet 6.

## Ejecutar

```powershell
mvn clean package
```

Luego despliega `target/CamxNomina.war` en Tomcat 10.1 y abre:

```text
http://localhost:8080/CamxNomina/
```

## Pruebas

```powershell
mvn test
```

## Estructura

- `com.camx.nomina.model`: clases de datos.
- `com.camx.nomina.service`: reglas y formulas de nomina.
- `com.camx.nomina.web`: bean JSF usado por las paginas.
- `src/main/webapp`: vistas XHTML y recursos visuales.
