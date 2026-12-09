# Lista de Autos México - Kotlin

## Descripción

Aplicación móvil desarrollada en Android Studio utilizando Kotlin, como parte de una actividad académica sobre el uso de ListView.

La aplicación muestra una lista de siete automóviles con su modelo, marca y segmento. Al seleccionar un elemento, se muestra un mensaje Toast con la información del vehículo seleccionado.

## Tecnologías utilizadas

- Kotlin
- Android Studio
- XML
- ListView
- BaseAdapter
- ViewBinding
- Gradle

## Estructura del proyecto

| Archivo | Función |
|---|---|
| MainActivity.kt | Control principal de la aplicación. |
| Auto.kt | Clase de datos de los automóviles. |
| AutoAdapter.kt | Adaptador personalizado de la lista. |
| activity_main.xml | Diseño de la pantalla principal. |
| item_auto.xml | Diseño individual de cada elemento. |

## Funcionalidades

- Visualización de siete modelos de automóviles.
- Presentación personalizada de cada elemento.
- Reutilización de vistas mediante BaseAdapter.
- Selección interactiva de automóviles.
- Visualización de información mediante mensajes Toast.

## Ejecución

1. Clonar el repositorio.
2. Abrir el proyecto en Android Studio.
3. Sincronizar Gradle.
4. Conectar un dispositivo Android o iniciar un emulador.
5. Ejecutar la aplicación.

## Pruebas

La aplicación fue compilada, instalada y probada satisfactoriamente en un dispositivo físico OPPO Reno12 5G.

## Objetivo académico

Comprender la implementación de listas personalizadas en Android, la separación de responsabilidades y la interacción entre los datos y la interfaz gráfica.