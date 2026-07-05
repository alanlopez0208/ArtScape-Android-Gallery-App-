package com.example.artgalery

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import androidx.compose.ui.unit.sp
import com.example.artgalery.dtos.ArtDto
import com.example.artgalery.ui.theme.ArtGaleryTheme
import kotlin.math.absoluteValue
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtGaleryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ArtGaleryLayout(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ArtGaleryLayout( modifier: Modifier = Modifier){
    val listaArtes = listOf(
        ArtDto(
            imagenRes = R.drawable.michelangelo__ignudo_15,
            titulo = "Michelangelo, ignudo",
            descripcion = "20 figuras de jóvenes atléticos totalmente desnudos pintadas por Miguel Ángel en el techo de la Capilla Sixtina"),
        ArtDto(
            imagenRes = R.drawable.valle_de_mexico,
            titulo = "El Valle de México",
            descripcion = "La majestuosa obra del paisajista José María Velasco que captura la inmensidad del valle, los volcanes y la belleza natural del territorio nacional en el siglo XIX."
        ),
        ArtDto(
            imagenRes = R.drawable.las_espigadoras,
            titulo = "Las espigadoras",
            descripcion = "Pintura de Jean-François Millet que dignifica el arduo trabajo agropecuario, mostrando a tres mujeres campesinas recogiendo los restos de la cosecha de trigo."
        ),
        ArtDto(
            imagenRes = R.drawable.el_beso,
            titulo = "El beso",
            descripcion = "La pintura más famosa de Gustav Klimt, donde los amantes están envueltos en túnicas doradas adornadas con intrincados patrones geométricos."
        )
    )

    Log.d("MI_PRUEBA","😍 Se esta redibujando esto una y otra vezs")

    val pagerState = rememberPagerState(pageCount = {
        listaArtes.size
    })
    val coroutineScope = rememberCoroutineScope()

    HorizontalPager(
        state = pagerState, modifier = modifier.fillMaxSize(),
    ) { page ->
        val arte = listaArtes.get(page)
        val pageOffset = pagerState.getOffsetDistanceInPages(page).absoluteValue

        Log.d("MI_PRUEBA", "🔄 Redibujando página $page. Offset actual: $pageOffset")
        Box(
            modifier = Modifier.fillMaxSize()
        ){
            ArtComponent(
                painter = painterResource(arte.imagenRes),
                titulo = arte.titulo,
                descripcion = arte.descripcion,
                modifier = Modifier
                    .align(Alignment.Center)
                    .fillMaxHeight(0.75f)
                    .graphicsLayer{
                        val scale = lerp(1f, 0.75f, pageOffset)
                        scaleY *= scale
                    }

            )
            Button(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(
                        horizontal = 24.dp,

                    )
                    .padding(
                        bottom = 10.dp,
                    ),
                onClick = {
                    coroutineScope.launch {
                        if(pagerState.currentPage < pagerState.pageCount -1){
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }else{
                            pagerState.animateScrollToPage(0)
                        }
                    }
                }
            ) {
                Text("Siguiente")
            }
        }
    }
}


@Composable
fun ArtComponent(painter : Painter, titulo : String, descripcion: String, modifier: Modifier = Modifier) {
   Box(
       modifier = modifier
           .padding(
               horizontal = 10.dp
           )
           .shadow(
               elevation = 10.dp,
               shape = RoundedCornerShape(16.dp),
               clip = true
           )
   ) {
       Image(
           painter = painter,
           contentDescription = null,
           contentScale = ContentScale.Crop,
           modifier= Modifier.fillMaxSize(),
       )
       Box(
           modifier = Modifier
               .fillMaxSize()
               .background(
                   Brush.verticalGradient(
                       0.4f to Color.Transparent,
                       0.5f to Color.Black.copy(alpha = 0.5f),
                       1.0f to Color.Black
                   )
               )
       )
       Column (
           modifier = Modifier
               .fillMaxSize()
               .padding(start = 24.dp, end = 24.dp, bottom = 48.dp),
           verticalArrangement = Arrangement.Bottom
       ){
           Text(
               titulo,
               style = MaterialTheme.typography.headlineMedium.copy(
                   color = Color.White,
                   fontWeight = FontWeight.Bold
               )
           )
           Spacer(modifier = Modifier.padding(vertical = 8.dp))
           Text(
              descripcion,
               style = MaterialTheme.typography.bodyLarge.copy(
                   color = Color.White,
                   lineHeight = 24.sp
               )
           )
      }
   }
}

@Preview(showBackground = true)
@Composable
fun ArtGaleryLayoutPreview() {
    ArtGaleryTheme {
        ArtGaleryLayout()
    }
}