package com.example.JetpackComposeStarter

import org.junit.Assert.assertEquals
import org.junit.Test

class HomeViewModelTest {
    @Test
    fun increment_updatesCount() {
        val vm = com.example.JetpackComposeStarter.ui.HomeViewModel()
        vm.increment()
        assertEquals(1, vm.uiState.value.count)
    }
}

