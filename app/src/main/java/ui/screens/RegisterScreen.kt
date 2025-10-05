package com.example.authportal.ui.screens

import android.app.DatePickerDialog
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.authportal.data.UserStore
import com.example.authportal.util.*
import kotlinx.coroutines.launch
import java.util.Calendar

@Composable
fun RegisterScreen(onRegistered: () -> Unit) {
    val ctx = LocalContext.current
    val store = remember { UserStore(ctx) }
    val scope = rememberCoroutineScope()

    var first by remember { mutableStateOf("") }
    var last  by remember { mutableStateOf("") }
    var dob   by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass  by remember { mutableStateOf("") }

    var errors by remember { mutableStateOf(mapOf<String, String?>()) }
    var showSuccess by remember { mutableStateOf(false) }

    val cal = Calendar.getInstance()
    val dp = DatePickerDialog(
        ctx,
        { _, y, m, d -> dob = "%02d/%02d/%04d".format(m + 1, d, y) },
        cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)
    )

    fun validateAll(): Boolean {
        val e = mapOf(
            "first" to validateFirst(first),
            "last"  to validateLast(last),
            "dob"   to validateDob(dob),
            "email" to validateEmail(email),
            "pass"  to validatePassword(pass)
        )
        errors = e
        return e.values.all { it == null }
    }

    // Wrap in a Box so we can center the form nicely on tablets too
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 700.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Create Account", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = first, onValueChange = { first = it },
                label = { Text("First name") },
                isError = errors["first"] != null,
                supportingText = { errors["first"]?.let { Text(it) } },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = last, onValueChange = { last = it },
                label = { Text("Family name") },
                isError = errors["last"] != null,
                supportingText = { errors["last"]?.let { Text(it) } },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = dob, onValueChange = { dob = it },
                label = { Text("Date of birth (MM/DD/YYYY)") },
                readOnly = true,
                trailingIcon = { TextButton(onClick = { dp.show() }) { Text("Pick") } },
                isError = errors["dob"] != null,
                supportingText = { errors["dob"]?.let { Text(it) } },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = email, onValueChange = { email = it },
                label = { Text("Email") },
                isError = errors["email"] != null,
                supportingText = { errors["email"]?.let { Text(it) } },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = pass, onValueChange = { pass = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                isError = errors["pass"] != null,
                supportingText = { errors["pass"]?.let { Text(it) } },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = {
                    if (validateAll()) {
                        scope.launch {
                            store.saveUser(first.trim(), last.trim(), dob.trim(), email.trim(), pass)
                            showSuccess = true
                        }
                    }
                }),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    if (validateAll()) {
                        scope.launch {
                            store.saveUser(first.trim(), last.trim(), dob.trim(), email.trim(), pass)
                            showSuccess = true
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Register") }

            AnimatedVisibility(
                visible = showSuccess,
                enter = fadeIn(tween(250)),
                exit = fadeOut(tween(250))
            ) {
                AlertDialog(
                    onDismissRequest = { showSuccess = false },
                    title = { Text("Registration successful") },
                    text = { Text("You can now log in with your email and password.") },
                    confirmButton = {
                        TextButton(onClick = { showSuccess = false; onRegistered() }) { Text("OK") }
                    }
                )
            }
        }
    }
}
