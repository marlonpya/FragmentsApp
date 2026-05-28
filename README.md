# CineFood App

Proyecto Android educativo creado para enseñar navegación moderna con Fragments, Navigation Component y Bottom Navigation.

---

## Español

### Descripción

CineFood es una aplicación Android de aprendizaje que muestra una lista de películas y comidas. Al tocar una tarjeta, navega a una pantalla de detalle. El objetivo es enseñar los fundamentos de la navegación Android moderna sin agregar complejidad innecesaria.

### Objetivos pedagógicos

- Navegación principal con `BottomNavigationView`
- Navegación secundaria hacia pantallas de detalle
- Uso correcto de `Fragment` y su ciclo de vida
- Uso correcto de `ViewBinding` en Fragments
- Paso de argumentos entre Fragments usando `Bundle`
- Manejo del BackStack con Navigation Component
- Estructura de paquetes simple y entendible

### Stack tecnológico

| Tecnología | Uso |
|---|---|
| Kotlin | Lenguaje principal |
| XML | Layouts de UI |
| Fragments | Pantallas de la app |
| Navigation Component | Navegación entre pantallas |
| `nav_graph.xml` | Definición del grafo de navegación |
| `BottomNavigationView` | Menú inferior de navegación |
| ViewBinding | Acceso seguro a las vistas |
| `bundleOf` | Paso de argumentos entre Fragments |
| Material Components | Tarjetas y componentes visuales |

### Estructura del proyecto

```
com.android.fragmentsapp
├── model/
│   ├── Movie.kt               ← data class con title y description
│   └── Food.kt                ← data class con name y description
├── ui/
│   ├── movies/
│   │   └── MoviesFragment.kt  ← lista de películas con cards
│   ├── detailmovie/
│   │   └── DetailMovieFragment.kt  ← detalle de película
│   ├── foods/
│   │   └── FoodsFragment.kt   ← lista de comidas con cards
│   └── detailfood/
│       └── DetailFoodFragment.kt   ← detalle de comida
├── utils/
│   └── SampleData.kt          ← object singleton con datos hardcodeados
└── MainActivity.kt            ← única Activity con NavController
```

```
res/
├── layout/
│   ├── activity_main.xml          ← FragmentContainerView + BottomNavigationView
│   ├── fragment_movies.xml        ← 3 MaterialCardView clickeables
│   ├── fragment_detail_movie.xml  ← título y descripción de película
│   ├── fragment_foods.xml         ← 3 MaterialCardView clickeables
│   └── fragment_detail_food.xml   ← nombre y descripción de comida
├── navigation/
│   └── nav_graph.xml              ← grafo con 4 destinos y 2 acciones
└── menu/
    └── bottom_nav_menu.xml        ← 2 tabs: Movies y Foods
```

### Flujo de navegación

```
Bottom Navigation
├── MoviesFragment
│   └── (tap card) → DetailMovieFragment
└── FoodsFragment
    └── (tap card) → DetailFoodFragment
```

### Conceptos clave explicados

#### Single Activity Architecture
La app tiene una sola `MainActivity`. Todas las pantallas son `Fragment`. Esto simplifica el ciclo de vida y el manejo del BackStack.

#### ViewBinding en Fragment
```kotlin
private var _binding: FragmentMoviesBinding? = null
private val binding get() = _binding!!

override fun onDestroyView() {
    super.onDestroyView()
    _binding = null  // evita memory leaks
}
```
Se usa `_binding = null` en `onDestroyView()` porque el ciclo de vida de la vista de un Fragment es más corto que el del Fragment mismo. Si no se limpia, la vista destruida quedaría referenciada en memoria.

#### Navigation Component
`nav_graph.xml` define todas las pantallas (destinations) y las rutas entre ellas (actions). `NavController` ejecuta la navegación. No se usan `FragmentTransaction` manuales.

#### Paso de argumentos con Bundle
```kotlin
val args = bundleOf(
    "movieTitle" to movie.title,
    "movieDescription" to movie.description
)
findNavController().navigate(R.id.action_moviesFragment_to_detailMovieFragment, args)
```
En el Fragment de destino:
```kotlin
binding.tvMovieTitle.text = arguments?.getString("movieTitle") ?: ""
```

#### SampleData object
```kotlin
object SampleData {
    val movies = listOf(
        Movie(title = "Batman", description = "DC movie..."),
        // ...
    )
}
```
El keyword `object` crea un singleton. Los datos se acceden como `SampleData.movies` desde cualquier Fragment, sin instanciar la clase.

### Errores comunes de estudiantes

| Error | Causa | Solución |
|---|---|---|
| `NullPointerException` en binding | Acceder a binding fuera de `onViewCreated` | Usar binding solo entre `onViewCreated` y `onDestroyView` |
| La app no navega al hacer tap | No se llamó a `findNavController().navigate()` | Verificar el listener y el ID de la action |
| ID de acción no encontrado | El ID en `navigate()` no coincide con `nav_graph.xml` | Copiar el ID exacto del grafo |
| Bottom Navigation no cambia de tab | Los IDs del menú no coinciden con los IDs del grafo | Los IDs en `bottom_nav_menu.xml` deben ser iguales a los IDs de los fragments en `nav_graph.xml` |
| Memory leak en Fragment | No se limpió `_binding` | Siempre setear `_binding = null` en `onDestroyView()` |

### Requisitos

- Android Studio Meerkat o superior
- Android SDK 24 (mínimo) — Android 7.0 Nougat
- AGP 9.1.0-rc01

### Cómo ejecutar

1. Clonar o abrir el proyecto en Android Studio
2. Esperar a que Gradle sincronice
3. Ejecutar en un emulador o dispositivo físico (API 24+)

---

## English

### Description

CineFood is an Android learning application that displays a list of movies and foods. Tapping a card navigates to a detail screen. The goal is to teach the fundamentals of modern Android navigation without adding unnecessary complexity.

### Learning objectives

- Main navigation with `BottomNavigationView`
- Secondary navigation to detail screens
- Correct use of `Fragment` and its lifecycle
- Correct use of `ViewBinding` in Fragments
- Passing arguments between Fragments using `Bundle`
- BackStack management with Navigation Component
- Simple and understandable package structure

### Tech stack

| Technology | Purpose |
|---|---|
| Kotlin | Main language |
| XML | UI layouts |
| Fragments | App screens |
| Navigation Component | Navigation between screens |
| `nav_graph.xml` | Navigation graph definition |
| `BottomNavigationView` | Bottom navigation menu |
| ViewBinding | Type-safe view access |
| `bundleOf` | Passing arguments between Fragments |
| Material Components | Cards and visual components |

### Project structure

```
com.android.fragmentsapp
├── model/
│   ├── Movie.kt               ← data class with title and description
│   └── Food.kt                ← data class with name and description
├── ui/
│   ├── movies/
│   │   └── MoviesFragment.kt  ← movie list with cards
│   ├── detailmovie/
│   │   └── DetailMovieFragment.kt  ← movie detail screen
│   ├── foods/
│   │   └── FoodsFragment.kt   ← food list with cards
│   └── detailfood/
│       └── DetailFoodFragment.kt   ← food detail screen
├── utils/
│   └── SampleData.kt          ← singleton object with hardcoded data
└── MainActivity.kt            ← single Activity with NavController
```

```
res/
├── layout/
│   ├── activity_main.xml          ← FragmentContainerView + BottomNavigationView
│   ├── fragment_movies.xml        ← 3 clickable MaterialCardViews
│   ├── fragment_detail_movie.xml  ← movie title and description
│   ├── fragment_foods.xml         ← 3 clickable MaterialCardViews
│   └── fragment_detail_food.xml   ← food name and description
├── navigation/
│   └── nav_graph.xml              ← graph with 4 destinations and 2 actions
└── menu/
    └── bottom_nav_menu.xml        ← 2 tabs: Movies and Foods
```

### Navigation flow

```
Bottom Navigation
├── MoviesFragment
│   └── (tap card) → DetailMovieFragment
└── FoodsFragment
    └── (tap card) → DetailFoodFragment
```

### Key concepts explained

#### Single Activity Architecture
The app has a single `MainActivity`. All screens are `Fragment`s. This simplifies the lifecycle and BackStack management.

#### ViewBinding in Fragment
```kotlin
private var _binding: FragmentMoviesBinding? = null
private val binding get() = _binding!!

override fun onDestroyView() {
    super.onDestroyView()
    _binding = null  // prevents memory leaks
}
```
`_binding = null` is set in `onDestroyView()` because a Fragment's view lifecycle is shorter than the Fragment itself. If not cleared, the destroyed view would remain referenced in memory.

#### Navigation Component
`nav_graph.xml` defines all screens (destinations) and the routes between them (actions). `NavController` executes the navigation. No manual `FragmentTransaction` calls are used.

#### Passing arguments with Bundle
```kotlin
val args = bundleOf(
    "movieTitle" to movie.title,
    "movieDescription" to movie.description
)
findNavController().navigate(R.id.action_moviesFragment_to_detailMovieFragment, args)
```
In the destination Fragment:
```kotlin
binding.tvMovieTitle.text = arguments?.getString("movieTitle") ?: ""
```

#### SampleData object
```kotlin
object SampleData {
    val movies = listOf(
        Movie(title = "Batman", description = "DC movie..."),
        // ...
    )
}
```
The `object` keyword creates a singleton. Data is accessed as `SampleData.movies` from any Fragment without instantiating a class.

### Common student mistakes

| Mistake | Cause | Fix |
|---|---|---|
| `NullPointerException` on binding | Accessing binding outside `onViewCreated` | Use binding only between `onViewCreated` and `onDestroyView` |
| App doesn't navigate on tap | `findNavController().navigate()` was not called | Verify the listener and action ID |
| Action ID not found | ID in `navigate()` doesn't match `nav_graph.xml` | Copy the exact ID from the graph |
| Bottom Navigation doesn't switch tabs | Menu IDs don't match graph IDs | IDs in `bottom_nav_menu.xml` must match fragment IDs in `nav_graph.xml` |
| Memory leak in Fragment | `_binding` was not cleared | Always set `_binding = null` in `onDestroyView()` |

### Requirements

- Android Studio Meerkat or higher
- Android SDK 24 (minimum) — Android 7.0 Nougat
- AGP 9.1.0-rc01

### How to run

1. Clone or open the project in Android Studio
2. Wait for Gradle to sync
3. Run on an emulator or physical device (API 24+)
