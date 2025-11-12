package com.example.examen_app.ui.theme.pages




import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.examen_app.ui.theme.components.SocialButton
import com.example.examen_app.ui.theme.ErrorRed
import com.example.examen_app.ui.theme.PrimaryBlue
import com.example.examen_app.R
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape




@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onGoToSignup: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    fun validate(): Boolean {
        var valid = true
        emailError = null
        passwordError = null

        if (email.isBlank()) {
            emailError = "El email es requerido"
            valid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailError = "Formato de correo inválido"
            valid = false
        }

        if (password.isBlank()) {
            passwordError = "La contraseña es requerida"
            valid = false
        }

        return valid
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = "Login",
                fontSize = 30.sp,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Welcome back!",
                fontSize = 40.sp,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))


            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    if (it.isNotBlank()) emailError = null
                },
                label = { Text("Email") },
                isError = emailError != null,
                modifier = Modifier
                    .fillMaxWidth()
            )
            if (emailError != null) {
                Text(
                    text = emailError!!,
                    color = ErrorRed,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 4.dp),
                    textAlign = TextAlign.End
                )
            }

            Spacer(modifier = Modifier.height(12.dp))


            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    if (it.isNotBlank()) passwordError = null
                },
                label = { Text("Password") },
                isError = passwordError != null,
                visualTransformation = PasswordVisualTransformation(),
                trailingIcon = {

                    Image(
                        painter = painterResource(id = R.drawable.ic_eye),
                        contentDescription = "Mostrar/Ocultar contraseña"
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
            )
            if (passwordError != null) {
                Text(
                    text = passwordError!!,
                    color = ErrorRed,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 4.dp),
                    textAlign = TextAlign.End
                )
            }

            Spacer(modifier = Modifier.height(10.dp))


            Box(
                modifier = Modifier.fillMaxWidth(),

                contentAlignment = Alignment.Center
            ) {
                TextButton(onClick = {  }) {
                    Text(
                        text = "Forgot Password?",
                        fontSize = 18.sp,
                        color = PrimaryBlue,
                        style = MaterialTheme.typography.bodySmall,

                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))


            Button(
                onClick = {
                    if (validate()) {
                        onLoginSuccess()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryBlue,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Login", fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))


            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Don't have an account? ", fontSize = 20.sp)
                TextButton(onClick = onGoToSignup) {
                    Text("Signup", color = PrimaryBlue, fontSize = 20.sp)
                }
            }
        }


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 64.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Divider(modifier = Modifier.weight(1f))
                Text(
                    text = "   Or   ",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                Divider(modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(26.dp))


            SocialButton(
                text = "Login with Facebook",
                icon = painterResource(id = R.drawable.ic_facebook)
            )

            Spacer(modifier = Modifier.height(12.dp))


            SocialButton(
                text = "Login with Google",
                icon = painterResource(id = R.drawable.ic_google)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}
