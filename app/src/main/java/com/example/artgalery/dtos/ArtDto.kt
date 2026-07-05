package com.example.artgalery.dtos

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.painter.Painter

data class ArtDto(@DrawableRes val  imagenRes: Int, val titulo : String, val descripcion : String )
