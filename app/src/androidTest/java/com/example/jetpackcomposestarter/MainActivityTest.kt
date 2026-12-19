package com.example.JetpackComposeStarter

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class MainActivityTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    @Test
    fun starterScreen_showsStarterContent() {
        rule.onNodeWithText("Edit MainActivity.kt and save to reload.").assertIsDisplayed()
        rule.onNodeWithText("GitHub source").assertIsDisplayed()
    }
}

