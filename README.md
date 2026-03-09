# LiterAlura

<p align="center">  
  <img width="250" height="250" alt="Badge-Literalura" src="https://github.com/user-attachments/assets/632a441f-70de-408f-aebc-befbf0f8fa86" />
</p>
<p align="center">
  <img src="https://img.shields.io/badge/Estado-Finalizado-purple">
  <img src="https://img.shields.io/badge/Fecha%20de%20lanzamiento-Marzo%202026-gold">
</p>

## Índice
- [Descripción del proyecto](#descripción-del-proyecto)
- [Características de la aplicación y demostración](#características-de-la-aplicación-y-demostración)
- [Acceso al proyecto](#acceso-al-proyecto)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Licencia](#licencia)

---

## Descripción del proyecto

Proyecto hecho para el curso de 'Practicando Spring Boot: Challenge Literalura' ONE G9.

## Características de la aplicación y demostración

Una aplicación de consola que sirve para buscar libros y registrarlos en una base de datos relacional local para que puedas tener el historial de tus búsquedas.
Esta es la interfaz que verás cuando ejecutes la aplicación:

<img width="693" height="282" alt="image" src="https://github.com/user-attachments/assets/30eb6159-4b13-4db6-b033-d43f2f2e8291" />

Es una interfaz de consla donde lo primero que veremos será la bienvenida a la aplicación y el menú de las diferentes opciones para consultar los libros que queramos o tenemos registrados.
La aplicación nos pedirá que indiquemos la opción que queramos consultar.

Veremos un ejemplo de cada una:

- Buscar un libro: Indicaremos la opción 1 e ingresaremos el titulo del libro que queramos buscar.

<img width="615" height="441" alt="image" src="https://github.com/user-attachments/assets/b02770d5-6500-4853-abc2-b36cdae81e79" />

Una vez ingresado el título del libro a buscar, presionamos Enter y la aplicación nos indicará si se encontraron libros o no. A su vez, los registrará en nuestra base de datos.

- Listar libros registrados: Indicaremos la opción 2 y la aplicación nos mostrará el listado de los libros que hemos buscado hasta el momento.

<img width="398" height="308" alt="image" src="https://github.com/user-attachments/assets/236ec609-53dd-46d2-bb92-67e7331fc551" />

- Listar autores registrados: Indicaremos la opción 3 y la aplicación nos mostrará el listado de los autores de los libros que hemos buscado al momento.

<img width="353" height="333" alt="image" src="https://github.com/user-attachments/assets/175e4f11-82e7-45b5-8837-a5e74cf40963" />

- Listar autores vivos de un determinado año: Indicaremos la opción 4 e indicaremos un año del cuál queramos saber si para entonces habían autores vivos de los libros que hemos buscado.

<img width="638" height="278" alt="image" src="https://github.com/user-attachments/assets/2be8d8d3-dbd3-43b7-8c8c-2a4c02351435" />

- Listar libros por idioma: Indicaremos la opción 5 e indicaremos el código de idioma que queramos buscar de nuestros libros registrados. (en, es, pt, etc.)

<img width="352" height="367" alt="image" src="https://github.com/user-attachments/assets/2d9fa029-6c4e-4e0e-84f0-ad18280aa0db" />

## Acceso al proyecto

Pre-requisitos:
- IntelliJ IDEA
- PostgreSQL (Instalación, nombre de usuario y contraseña y creación de una base de datos)

Para acceder a la aplicación debes seguir estos pasos:

- Descarga el comprimido del proyecto y alójalo donde gustes.
- Abrimos el proyecto usando el IDE de tu preferencia. Para este caso se usará IntelliJ IDEA.
- Una vez abierto el proyecto, debemos abrir el archivo src>main>resources>application.properties. Allí veremos varias variables, debemos modificar
y colocar nuestras credenciales en las variables spring.datasource.url (Aquí colocamos el nombre de nuestra base de datos), spring.datasource.username (Aquí colocamos nuestro usuario) y spring.datasource.password (Aquí colocamos nuestra contraseña).

Este es un ejemplo de mis credenciales:
<img width="870" height="272" alt="Ejemplo de credenciales" src="https://github.com/user-attachments/assets/4b9880ce-d832-42c7-ae2b-fd13b98c3622" />

Luego de cplocar nuestras credenciales, ya podremos iniciar y probar la aplicación.

## Tecnologías utilizadas

Para la creación de este proyecto, se usó JAVA con Spring Boot.

## Licencia

El proyecto es libre, no cuenta con licencia.
