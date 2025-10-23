package com.example.bankmasr_login

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.bankmasr_login.ui.theme.BankMasr_LoginTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BankMasr_LoginTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginDesign(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LoginDesign(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var emailField by rememberSaveable { mutableStateOf("") }
    var passwordField by rememberSaveable { mutableStateOf("") }
    var currentLanguage by remember { mutableStateOf("en") }
    var isPasswordVisible by remember { mutableStateOf(false) }

    val localizedContext = remember(currentLanguage) {
        val locale = Locale(currentLanguage)
        Locale.setDefault(locale)
        val config = context.resources.configuration
        config.setLocale(locale)
        config.setLayoutDirection(locale)
        context.createConfigurationContext(config)
    }

    val layoutDirection = if (currentLanguage == "ar") LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        Column(
            modifier = modifier.padding(horizontal = 20.dp, vertical = 20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(R.drawable.bm_icon),
                    contentDescription = "logo",
                    modifier = Modifier
                        .padding(top = 32.dp)
                        .size(120.dp)
                )
                TextButton(onClick = {
                    currentLanguage = if (currentLanguage == "en") "ar" else "en"
                }) {
                    Text(
                        text = localizedContext.getString(R.string.Language),
                        color = colorResource(id = R.color.DarkRed),
                        fontWeight = FontWeight.W800,
                        fontFamily = FontFamily(Font(R.font.bank)),
                        textAlign = TextAlign.End,
                        modifier = Modifier.padding(top = 50.dp)
                    )
                }
            }

            OutlinedTextField(
                value = emailField,
                onValueChange = { emailField = it },
                label = {
                    Text(
                        text = localizedContext.getString(R.string.username),
                        fontFamily = FontFamily(Font(R.font.bank)),
                        fontWeight = FontWeight.W700,
                        color = colorResource(id = R.color.grey)
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 5.dp)
            )

            OutlinedTextField(
                value = passwordField,
                onValueChange = { passwordField = it },
                label = {
                    Text(
                        text = localizedContext.getString(R.string.password),
                        fontFamily = FontFamily(Font(R.font.bank)),
                        fontWeight = FontWeight.W700,
                        color = colorResource(id = R.color.grey)
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 18.dp),
                visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    val icon = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                    val description = if (isPasswordVisible) "Hide password" else "Show password"

                    IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                        Icon(imageVector = icon, contentDescription = description)
                    }
                },
            )


            Text(
                text = buildAnnotatedString {
                    withLink(LinkAnnotation.Url("https://www.banquemisr.com/")) {
                        append(localizedContext.getString(R.string.forgot))
                    }
                },
                textDecoration = TextDecoration.Underline,
                fontWeight = FontWeight.SemiBold,
                color = colorResource(id = R.color.dark_grey),
                modifier = modifier.padding(top = 20.dp)
            )

            val color =
                if (passwordField.length >= 6 && emailField.isNotEmpty()) R.color.DarkRed else R.color.LightRed

            Button(
                onClick = {
                    if (passwordField.length >= 6 && emailField.isNotEmpty()) {
                        Toast.makeText(context, "Logged In!!", Toast.LENGTH_SHORT).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(id = color)
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .padding(top = 40.dp)
                    .fillMaxWidth()
                    .height(55.dp)
            ) {
                Text(
                    localizedContext.getString(R.string.login),
                    fontFamily = FontFamily(Font(R.font.bank)),
                    fontWeight = FontWeight.Bold,
                )
            }

            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 25.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = localizedContext.getString(R.string.help),
                        modifier = modifier.padding(horizontal = 1.dp)
                    )
                    Text(
                        text = buildAnnotatedString {
                            withLink(LinkAnnotation.Url("https://www.banquemisr.com/")) {
                                append(localizedContext.getString(R.string.contact))
                            }
                        },
                        color = colorResource(id = R.color.DarkRed),
                        fontWeight = FontWeight.Bold,
                        textDecoration = TextDecoration.Underline,
                    )
                }

                Divider(
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(top = 40.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = R.drawable.our_products),
                            contentDescription = "our products",
                            modifier = Modifier.size(65.dp)
                        )
                        Text(
                            text = localizedContext.getString(R.string.ourProducts),
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.W600,
                            fontFamily = FontFamily(Font(R.font.bank)),
                            modifier = modifier.padding(top = 5.dp)
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier.width(80.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.exchange_rate),
                            contentDescription = "exchange rate",
                            modifier = Modifier.size(70.dp)
                        )
                        Text(
                            text = localizedContext.getString(R.string.ExchangeRate),
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.W600,
                            fontFamily = FontFamily(Font(R.font.bank))
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier.width(90.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.security_tips),
                            contentDescription = "security tips",
                            modifier = Modifier.size(70.dp)
                        )
                        Text(
                            text = localizedContext.getString(R.string.security),
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.W600,
                            fontFamily = FontFamily(Font(R.font.bank)),
                            fontSize = 14.sp
                        )
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier.width(85.dp)) {
                        Image(
                            painter = painterResource(id = R.drawable.nearest_branch_or_atm),
                            contentDescription = "nearest branch",
                            modifier = Modifier.size(70.dp)
                        )
                        Text(
                            text = localizedContext.getString(R.string.Nearest),
                            lineHeight = 1.2.em,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.W600,
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.bank)),
                            modifier = modifier.height(70.dp)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun LoginPreview() {
    LoginDesign()
}
