package com.smartshop.auth
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.Login
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.smartshop.auth.LoginState
import com.smartshop.ui.theme.BabyPink
import com.smartshop.ui.theme.LightBabyPink
import com.smartshop.ui.theme.TextColor
// Couleur bleu bébé pour le titre et l'icône
val BabyBlue = Color(0xFF89CFF0)  // Bleu bébé clair
val LightBabyBlue = Color(0xFFE1F5FE) // Bleu bébé très clair
val TextColor = Color(0xFF333333) // Gris foncé pour le texte


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    viewModel: LoginViewModel = viewModel()
) {
    // Observe le state directement depuis le ViewModel
    val state by viewModel::state

    // Navigation automatique en cas de succès
    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) {
            onLoginSuccess()
            viewModel.resetState()
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = LightBabyPink  // Fond rose bébé clair
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo SmartShop avec icône en bleu bébé sur fond rose
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(
                        color = BabyPink.copy(alpha = 0.3f), // Fond rose transparent
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Storefront, // Icône moderne de boutique
                    contentDescription = "SmartShop",
                    tint = BabyBlue, // Icône en BLEU BÉBÉ
                    modifier = Modifier.size(64.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "SmartShop",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = BabyBlue, // Titre en BLEU BÉBÉ
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Votre boutique intelligente",
                style = MaterialTheme.typography.bodyMedium,
                color = TextColor.copy(alpha = 0.7f),
                modifier = Modifier.padding(bottom = 48.dp)
            )

            // Champ email avec icône rose bébé
            OutlinedTextField(
                value = state.email,
                onValueChange = viewModel::onEmailChanged,
                label = {
                    Text(
                        "Email",
                        color = TextColor.copy(alpha = 0.6f)
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Email,
                        contentDescription = null,
                        tint = BabyPink // Icône en ROSE BÉBÉ
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BabyPink, // Bordure rose lorsqu'actif
                    unfocusedBorderColor = Color.Gray.copy(alpha = 0.5f),
                    focusedLabelColor = BabyPink,
                    focusedTextColor = TextColor,
                    unfocusedTextColor = TextColor
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = state.error != null
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Champ mot de passe avec icône rose bébé
            OutlinedTextField(
                value = state.password,
                onValueChange = viewModel::onPasswordChanged,
                label = {
                    Text(
                        "Mot de passe",
                        color = TextColor.copy(alpha = 0.6f)
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.Lock,
                        contentDescription = null,
                        tint = BabyPink // Icône en ROSE BÉBÉ
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BabyPink, // Bordure rose lorsqu'actif
                    unfocusedBorderColor = Color.Gray.copy(alpha = 0.5f),
                    focusedLabelColor = BabyPink,
                    focusedTextColor = TextColor,
                    unfocusedTextColor = TextColor
                ),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = state.error != null
            )

            if (state.error != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = state.error!!,
                    color = Color(0xFFE53935), // Rouge pour les erreurs
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Bouton de connexion en rose bébé
            Button(
                onClick = { viewModel.login() },
                enabled = !state.isLoading,
                colors = ButtonDefaults.buttonColors(
                    containerColor = BabyPink, // Bouton en ROSE BÉBÉ
                    contentColor = Color.White // Texte blanc
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = Color.White
                    )
                } else {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            Icons.Filled.Login,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            "Se connecter",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Message de test
            Text(
                text = "Utilisez test@example.com / password123 pour tester",
                style = MaterialTheme.typography.bodySmall,
                color = TextColor.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}