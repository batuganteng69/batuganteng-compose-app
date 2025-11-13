package id.wahyuansari.batugantengapp.ui.layout

import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import id.wahyuansari.batugantengapp.R
import id.wahyuansari.batugantengapp.view_model.MainLayoutViewModel
import id.wahyuansari.batugantengapp.view_model.SettingViewModel

class MainLayout {
    private val settingDialog = SettingDialog()

    @Composable
    fun Initialize() {
        Scaffold(
            topBar = { TopBar() },
            content = { it },
        )
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    private fun TopBar() {
        val context = LocalContext.current
        val activity = context as? ComponentActivity
        val viewModel = hiltViewModel<MainLayoutViewModel>()
        val settingViewModel = hiltViewModel<SettingViewModel>()

        settingDialog.Show()

        TopAppBar(
            title = { Text(text = stringResource(R.string.app_name), fontWeight = FontWeight.SemiBold) },
            modifier = Modifier.fillMaxWidth(), actions = {
                IconButton(onClick = { viewModel.menuShown.value = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "More options")
                }

                DropdownMenu(
                    expanded = viewModel.menuShown.collectAsState().value, onDismissRequest = { viewModel.menuShown.value = false },
                    modifier = Modifier.clip(RoundedCornerShape(16.dp))
                ) {
                    DropdownMenuItem(
                        leadingIcon = {
                            Icon(
                                ImageVector.vectorResource(R.drawable.settings_24px),
                                contentDescription = null
                            )
                        },
                        text = { Text(stringResource(R.string.settings)) },
                        onClick = {
                            viewModel.menuShown.value = false
                            settingViewModel.isShown.value = true
                        }
                    )

                    DropdownMenuItem(
                        leadingIcon = {
                            Icon(
                                ImageVector.vectorResource(R.drawable.logout_24px),
                                contentDescription = null
                            )
                        }, text = { Text(stringResource(R.string.quit)) },
                        onClick = { activity?.finish() }
                    )
                }
            }
        )
    }
}