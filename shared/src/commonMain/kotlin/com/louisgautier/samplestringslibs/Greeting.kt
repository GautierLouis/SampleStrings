package com.louisgautier.samplestringslibs

import androidx.compose.runtime.Composable
import com.louisgautier.samplestringslibs.strings.Strings

class Greeting {
    @Composable
    fun greet(): String = Strings.current.greeting(getPlatform().name)
}
