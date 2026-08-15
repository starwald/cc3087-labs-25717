package gt.uvg.laboratorio05.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import gt.uvg.laboratorio05.data.articles
import gt.uvg.laboratorio05.model.Article
import gt.uvg.laboratorio05.ui.components.MediumArticle
import gt.uvg.laboratorio05.ui.components.Separator
import gt.uvg.laboratorio05.ui.components.Tabs
import gt.uvg.laboratorio05.ui.components.TopBar

@Composable
fun MediumScreen(
    articles: List<Article>,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    var showShortReadsOnly by rememberSaveable {
        mutableStateOf(false)
    }

    var selectedTab by rememberSaveable {
        mutableStateOf("Para ti")
    }

    var applauseCount by rememberSaveable {
        mutableStateOf(0)
    }

    val visibleArticles = articles.filter { article ->
        val matchesSearch =
            article.title.contains(searchQuery, ignoreCase = true) ||
            article.author.contains(searchQuery, ignoreCase = true)

        val matchesShortRead = !showShortReadsOnly || article.readingMinutes <= 5

        val matchesTab = when (selectedTab) {
            "Siguiendo" -> article.isAuthorFollowed
            "Destacados" -> article.isFeatured
            else -> true
        }

        matchesSearch && matchesShortRead && matchesTab
    }

    Column(
        modifier = modifier
    ) {
        TopBar(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
        )
        Tabs(
            selectedTab = selectedTab,
            onTabSelected = { newTab ->
                selectedTab = newTab
            },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { newValue -> searchQuery = newValue },
            placeholder = {
                Text(
                    "Buscar por título o autor"
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Switch(
                checked = showShortReadsOnly,
                onCheckedChange = {
                    checked -> showShortReadsOnly = checked
                }
            )

            Text(
                text = "Solo lecturas cortas",
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Text(
            text = "${visibleArticles.size} resultados",
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        TextButton(
            onClick = {
                applauseCount++
            }
        ) {
            Text(
                text = "Aplaudir · $applauseCount"
            )
        }
        Separator()

        if (visibleArticles.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("No se encontraron artículos")

                Text("Cambia la pestaña, la búsqueda o el filtro")
            }
        } else {
            visibleArticles.forEach { article ->
                MediumArticle(
                    article = article,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                )
                Separator()
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MediumScreenPreview() {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        MediumScreen(
            articles = articles,
            modifier = Modifier.padding(innerPadding)
        )
    }
}