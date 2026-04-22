package com.example.ProjetoMiriam

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color


data class ItemCompra(
    val id: Int,
    val nome: String,
    var marca: String,
    val imagem: String,
    var comprado: Boolean = false

)

@Composable
fun ListaComprasScreen(
    modifier: Modifier = Modifier,
) {
    val itens = remember {
        mutableStateListOf(
            ItemCompra(1, "Lápis", "Faber Castell", "https://picsum.photos/200/300?grayscale"),
            ItemCompra(2, "Borracha", "Faber Castell","https://picsum.photos/200/300?random=2"),
            ItemCompra(3, "Caneta", "Faber Castell","https://picsum.photos/200/300?random=3"),
            ItemCompra(4, "Estojo", "Disney","https://picsum.photos/200/300?random=4"),
            ItemCompra(5, "Mochila", "RBB","https://picsum.photos/200/300?random=5"),
            ItemCompra(6, "Marca-Texto", "Stabilo","https://picsum.photos/200/300?random=6"),
            ItemCompra(7, "Tesoura", "Tris","https://picsum.photos/200/300?random=7"),
            ItemCompra(8, "Cola", "Glinorte","https://picsum.photos/200/300?random=8"),
            ItemCompra(9, "Caderno", "Capricho","https://picsum.photos/200/300?random=9"),
            ItemCompra(10, "Grampeador", "Tris","https://picsum.photos/200/300?random=10"),
            ItemCompra(11, "Agenda", "Capricho","https://picsum.photos/200/300?random=11"),
            ItemCompra(12, "lápis de cor", "Faber Castell","https://picsum.photos/200/300?random=12"),
            ItemCompra(13, "Farda", "Sem Marca","https://picsum.photos/200/300?random=13"),
            ItemCompra(14, "Chaveiro", "Disney","https://picsum.photos/200/300?random=14"),









            )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(
            items = itens,
            key = { it.id },
        ) { item ->
            ItemCompraRow(
                item = item,
                onCompradoChange = { marcado -> item.comprado = marcado },
            )
        }
    }
}

@Composable
private fun ItemCompraRow(
    item: ItemCompra,
    modifier: Modifier = Modifier,
    onCompradoChange: (Boolean) -> Unit,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,

    androidx.compose.foundation.layout.Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Checkbox(
            checked = item.comprado,
            onCheckedChange = onCompradoChange,
        )


        AsyncImage(
            model = item.imagem,
            contentDescription = item.nome,
            modifier = Modifier.size(48.dp),
            contentScale = ContentScale.Crop
        )

        Text(
            text = item.nome,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.titleMedium,
        )
    }
}








@Preview(showBackground = true)
@Composable
private fun ListaComprasScreenPreview() {
    MaterialTheme {
        ListaComprasScreen()
    }
}