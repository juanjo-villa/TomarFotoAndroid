package com.villa.camarataller.viewmodel

import android.net.Uri
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CameraViewModel : ViewModel() {

    var imagenUri = mutableStateOf<Uri?>(null)
        private set

    fun setImagen(uri: Uri?) {
        imagenUri.value = uri
    }
}