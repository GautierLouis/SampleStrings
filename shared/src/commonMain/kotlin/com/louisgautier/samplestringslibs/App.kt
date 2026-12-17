package com.louisgautier.samplestringslibs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.louisgautier.samplestringslibs.strings.Strings
import androidx.compose.ui.graphics.Color

@Composable
fun App() {
    CompositionLocalProvider(*Strings.providedValues) {
        MaterialTheme {
            Column(Modifier.size(200.dp).background(MaterialTheme.colorScheme.background)) {
                Text(Strings.current.greeting("Lou"))
                Text(Strings.current.hello)
                Text(Strings.current.promo("50%", Color(0xFFE53935)))
                Text(Strings.current.items(3))
            }
        }
    }
}

@Composable
@Preview(locale = "en")
private fun AppPreviewEN() {
    App()
}

@Composable
@Preview(locale = "fr")
private fun AppPreviewFR() {
    App()
}
