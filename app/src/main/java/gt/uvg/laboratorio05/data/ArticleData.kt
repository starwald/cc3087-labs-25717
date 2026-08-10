package gt.uvg.laboratorio05.data

// IA utilizada para generar la información de cada artículo
import gt.uvg.laboratorio05.model.Article

val articles = listOf(
    Article(
        name = "Ana Robles",
        title = "Entrenar más no siempre significa mejorar",
        resume = "El descanso y la recuperación tambíen forman parte de una buena rutina de entrenamiento",
        readTime = 5,
        date = "12 dic"
    ),
    Article(
        name = "Diego Marroquín",
        title = "La importancia de mantenerse hidratado",
        resume = "Una hidratación adecuada puede influir en el rendimiento y la recuperación durante la actividad física",
        readTime = 4,
        date = "10 dic"
    ),
    Article(
        name = "Sofía René",
        title = "Pequeños hábitos para una vida más activa",
        resume = "Caminar, dormir bien y mantener una rutina constante puede ser más importante que hacer cambios extremos",
        readTime = 6,
        date = "8 dic"
    )
)