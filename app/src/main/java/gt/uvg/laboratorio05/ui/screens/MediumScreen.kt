package gt.uvg.laboratorio05.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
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
    Column(
        modifier = modifier
    ) {
        TopBar(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
        )
        Tabs(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        Separator()

        articles.forEach { article ->
            MediumArticle(
                article = article,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
            )
            Separator()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MediumScreenPreview() {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {
        innerPadding ->
        MediumScreen(
            articles = articles,
            modifier = Modifier.padding(innerPadding)
        )
    }

}