package gt.uvg.laboratorio05.data

// IA utilizada para generar la información de cada artículo
import gt.uvg.laboratorio05.model.Article

val articles = listOf(
    Article(
        author = "Ana Robles",
        title = "Entrenar más no siempre significa mejorar",
        excerpt = "El descanso y la recuperación tambíen forman parte de una buena rutina de entrenamiento",
        readingMinutes = 5,
        date = "12 dic",
        isAuthorFollowed = true,
        isFeatured = false
    ),
    Article(
        author = "Diego Marroquín",
        title = "La importancia de mantenerse hidratado",
        excerpt = "Una hidratación adecuada puede influir en el rendimiento y la recuperación durante la actividad física",
        readingMinutes = 4,
        date = "10 dic",
        isAuthorFollowed = false,
        isFeatured = true
    ),
    Article(
        author = "Sofía René",
        title = "Pequeños hábitos para una vida más activa",
        excerpt = "Caminar, dormir bien y mantener una rutina constante puede ser más importante que hacer cambios extremos",
        readingMinutes = 6,
        date = "8 dic",
        isAuthorFollowed = true,
        isFeatured = true
    )
)