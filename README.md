# 🎨 Art Gallery - Museo Digital en Android

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=android&logoColor=white)
![Material 3](https://img.shields.io/badge/Material%203-757575?style=for-the-badge&logo=material-design&logoColor=white)

**Art Gallery** es una aplicación móvil nativa para Android desarrollada con **Kotlin** y **Jetpack Compose**. La aplicación ofrece una experiencia interactiva de museo digital o galería de arte, permitiendo a los usuarios explorar pinturas icónicas de la historia del arte a través de un carrusel moderno, elegante y fluido.

---

## ✨ Características Principales

* 🖼️ **Carrusel Interactivo (`HorizontalPager`):** Navegación fluida mediante gestos de deslizamiento (swipe) entre las distintas obras de arte o utilizando botones de control interactivos.
* 🌊 **Animaciones y Efectos Visuales 3D:** Transiciones dinámicas de escala (`graphicsLayer` con interpolación `lerp`) que reducen y amplían suavemente las tarjetas al deslizar entre páginas, creando una sensación de profundidad.
* 🎨 **Diseño Moderno (Material Design 3):** Implementación de tarjetas elevadas con bordes redondeados y sombras suaves para resaltar cada obra.
* 🔤 **Tipografía Premium:** Integración de Google Fonts (**Montserrat**) de manera nativa mediante `ui-text-google-fonts` para una legibilidad y estética sobresalientes.
* 🌓 **Soporte de Temas y Colores Dinámicos:** Compatible con el modo oscuro y claro del sistema, implementando *Material You* (colores dinámicos en dispositivos Android 12+).
* 📝 **Degradado para Lectura Perfecta:** Superposición de un gradiente vertical oscuro (`Brush.verticalGradient`) sobre las imágenes para garantizar la legibilidad perfecta del título y la descripción sin perder el detalle del cuadro.

---

## 🏛️ Obras de Arte Destacadas

La colección actual del museo digital incluye obras maestras de diversos períodos y estilos:

1. **Miguel Ángel - *Ignudo*** (Siglo XVI)  
   *Detalle de las figuras juveniles atléticas pintadas en la bóveda de la Capilla Sixtina.*
2. **José María Velasco - *El Valle de México*** (Siglo XIX)  
   *La majestuosa obra del paisajista mexicano que captura la inmensidad del valle, los volcanes y la belleza natural del territorio nacional.*
3. **Jean-François Millet - *Las espigadoras*** (1857)  
   *Representación realista que dignifica el arduo trabajo rural, mostrando a tres campesinas recogiendo espigas de trigo.*
4. **Gustav Klimt - *El beso*** (1907-1908)  
   *La obra cumbre del simbolismo y el periodo dorado de Klimt, donde los amantes están envueltos en túnicas doradas con patrones geométricos.*
5. **Vincent van Gogh - *Colección Adicional***  
   *Recursos integrados que incluyen obras icónicas como La noche estrellada, Almendro en flor y Noche estrellada sobre el Ródano.*

---

## 🛠️ Tecnologías y Arquitectura

* **Lenguaje:** [Kotlin](https://kotlinlang.org/)
* **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Android nativo declarativo)
* **Diseño:** [Material Design 3 (M3)](https://m3.material.io/)
* **Asincronía:** Kotlin Coroutines (`rememberCoroutineScope` para animaciones programáticas del Pager)
* **Fuentes:** Google Fonts Compose Provider
* **Gestión de Dependencias:** Gradle (Kotlin DSL) con Version Catalogs (`libs.versions.toml`)
* **SDK Mínimo:** API 24 (Android 7.0 Nougat)
* **SDK Objetivo:** API 36 (Android 15 / 16 Preview)

---

## 📁 Estructura del Proyecto

```text
ArtGalery/
├── app/src/main/java/com/example/artgalery/
│   ├── MainActivity.kt        # Actividad principal, lógica del carrusel y UI de tarjetas
│   ├── dtos/
│   │   └── ArtDto.kt          # Modelo de datos para las obras de arte (imagen, título, descripción)
│   └── ui/theme/              # Sistema de diseño (Color, Tema Material 3, Tipografía Montserrat)
└── app/src/main/res/
    ├── drawable/              # Iconos vectoriales y recursos gráficos
    └── drawable-nodpi/        # Pinturas y obras de arte en alta resolución
```

---

## 🚀 Cómo Ejecutar el Proyecto

### Requisitos Previos
* **Android Studio** (Koala, Ladybug, Meerkat o superior recomendado).
* **JDK 11** o superior.
* Un dispositivo físico Android o emulador con API 24+.

### Pasos de Instalación
1. **Clona este repositorio** en tu máquina local:
   ```bash
   git clone https://github.com/tu-usuario/art-gallery-android.git
   ```
2. Abre **Android Studio** y selecciona **Open an existing Project**.
3. Navega hasta la carpeta del proyecto y selecciónala.
4. Espera a que Gradle sincronice las dependencias y descargue las librerías necesarias.
5. Conecta tu dispositivo Android o inicia un emulador y presiona el botón **Run (`Shift + F10`)**.

---

## 📜 Licencia

Este proyecto fue creado con fines educativos y de demostración de desarrollo nativo en Android con Jetpack Compose. Las imágenes de las obras de arte pertenecen al dominio público.
