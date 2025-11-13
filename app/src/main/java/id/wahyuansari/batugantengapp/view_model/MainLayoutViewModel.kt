package id.wahyuansari.batugantengapp.view_model

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

@HiltViewModel
class MainLayoutViewModel @Inject constructor() : ViewModel() {

    private val _menuShown = MutableStateFlow(false)
    val menuShown = _menuShown
}