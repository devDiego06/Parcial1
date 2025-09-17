package com.example.parcial

import android.R.attr.icon
import android.R.attr.label
import android.os.Bundle
import android.util.Log
import android.util.Printer
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import java.util.Calendar
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavType
import androidx.navigation.navArgument

import java.time.Instant
import java.time.ZoneId
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "registro"){
                composable ("registro") { ScreenRegister(navController) }
                composable ("screendate/{fullname}/{phone}") { backStackEntry-> ScreenDate(
                    fullname = backStackEntry.arguments?.getString("fullname") ?: "",
                    phone = backStackEntry.arguments?.getString("phone") ?: "",
                    navController = navController
                ) }
                composable(
                    "screendetails/{fullname}/{phone}/{day}/{month}/{year}/{hour}/{minute}",
                    arguments = listOf(
                        navArgument("fullname") { type = NavType.StringType },
                        navArgument("phone") { type = NavType.StringType },
                        navArgument("day") { type = NavType.StringType },
                        navArgument("month") { type = NavType.StringType },
                        navArgument("year") { type = NavType.StringType },
                        navArgument("hour") { type = NavType.StringType },
                        navArgument("minute") { type = NavType.StringType }
                    )
                ) { backStackEntry ->

                    val day = backStackEntry.arguments?.getString("day")?.toIntOrNull() ?: 0
                    val month = backStackEntry.arguments?.getString("month")?.toIntOrNull() ?: 0
                    val year = backStackEntry.arguments?.getString("year")?.toIntOrNull() ?: 0
                    val hour = backStackEntry.arguments?.getString("hour")?.toIntOrNull() ?: 0 // Obtener como String y luego convertir
                    val minute = backStackEntry.arguments?.getString("minute")?.toIntOrNull() ?: 0 // Obtener como String y luego convertir

                    Log.d("NavHost", "Parsed Integers - Hour: $hour, Minute: $minute")

                    ScreenDetails(
                        fullname = backStackEntry.arguments?.getString("fullname") ?: "",
                        phone = backStackEntry.arguments?.getString("phone") ?: "",
                        day = day,
                        month = month,
                        year = year,
                        hour = hour,
                        minute = minute,
                        navController = navController
                    )
                }
        }
    }
}




@Composable
fun ScreenRegister(navController: NavController) {

                var fullName by remember { mutableStateOf("") }
                var phone by remember { mutableStateOf("") }

                val isFullNameValid = fullName.length > 2
                val isPhoneValid = phone.length == 10 && phone.all { it.isDigit() }
                val isValidated = isFullNameValid && isPhoneValid

                Surface( // Surface para el fondo del tema
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(32.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {

                            Text(
                                text = "Registro",
                                style = MaterialTheme.typography.headlineMedium,
                                modifier = Modifier.padding(bottom = 24.dp)
                            )

                            OutlinedTextField(
                                value = fullName,
                                onValueChange = { fullName = it },
                                label = { Text("Nombre Completo") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                            )

                            OutlinedTextField(
                                value = phone,
                                onValueChange = {
                                    if (it.all { char -> char.isDigit() } && it.length <= 10) {
                                        phone = it
                                    }
                                },
                                label = { Text("Teléfono") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                            )

                            Button(
                                onClick = {
                                    navController.navigate("screendate/$fullName/$phone")
                                },
                                enabled = isValidated,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 16.dp)
                                    .height(50.dp)
                            ) {
                                Text("Siguiente")
                            }
                        }
                    }
                }
            }
}


@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun ScreenDate(navController: NavController, fullname: String, phone: String) {


        val datePickerState = rememberDatePickerState()
        var showDatePickerDialog by remember { mutableStateOf(false) }

        // Estado para el TimePicker
        val timePickerState = rememberTimePickerState(
            initialHour = Calendar.getInstance()
                .get(Calendar.HOUR_OF_DAY),
            initialMinute = Calendar.getInstance()
                .get(Calendar.MINUTE),

        )
        var showTimePickerDialog by remember { mutableStateOf(false) }
        var selectedHour by remember { mutableStateOf<Int?>(null) }
        var selectedMinute by remember { mutableStateOf<Int?>(null) }



        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background,
        ) {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Sección DatePicker
                Text("Selecciona una Fecha:", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = {
                    showDatePickerDialog = true
                }) {
                    Text(text = "Escoger Fecha")
                }

                if (showDatePickerDialog) {
                    DatePickerDialog(
                        onDismissRequest = { showDatePickerDialog = false },
                        confirmButton = {
                            Button(onClick = {
                                showDatePickerDialog = false

                            }) {
                                Text("Seleccionar")
                            }
                        },
                        dismissButton = {
                            Button(onClick = { showDatePickerDialog = false }) {
                                Text("Cancelar")
                            }
                        }
                    ) {
                        DatePicker(state = datePickerState)
                    }
                }

                val selectedDateMillis = datePickerState.selectedDateMillis
                selectedDateMillis?.let {
                    val localDate =
                        Instant.ofEpochMilli(it).atZone(ZoneId.systemDefault()).toLocalDate()
                    Text(
                        "Fecha seleccionada: ${localDate.dayOfMonth}/${localDate.monthValue}/${localDate.year}",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Sección TimePicker
                Text("Selecciona una Hora:", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { showTimePickerDialog = true }) {
                    Text(text = "Escoger Hora")
                }

                if (showTimePickerDialog) {
                    TimePickerDialog(
                        onDismissRequest = { showTimePickerDialog = false },
                        confirmButton = {
                            Button(
                                onClick = {
                                    showTimePickerDialog = false
                                    selectedHour = timePickerState.hour
                                    selectedMinute = timePickerState.minute
                                }
                            ) {
                                Text("Confirmar Hora")
                            }
                        },
                        dismissButton = {
                            Button(onClick = { showTimePickerDialog = false }) {
                                Text("Cancelar")
                            }
                        }
                    ) {
                        TimePicker(
                            state = timePickerState,
                        )
                    }
                }

                if (selectedHour != null && selectedMinute != null) {
                    Text(
                        "Hora seleccionada: ${
                            String.format(
                                "%02d:%02d",
                                selectedHour,
                                selectedMinute
                            )
                        }",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))


                val isDateSelected = selectedDateMillis != null
                val isTimeSelected = selectedHour != null && selectedMinute != null
                val datenow = Instant.now().atZone(ZoneId.systemDefault()).toLocalDate()


                  Button(
                      onClick = {
                          selectedDateMillis?.let { dateMillis ->
                              val localDate = Instant.ofEpochMilli(dateMillis).atZone(ZoneId.systemDefault()).toLocalDate()
                              val hourToPass = selectedHour
                              val minuteToPass = selectedMinute


                              Log.d("ScreenDate", "Navegando con Hora: $hourToPass, Minuto: $minuteToPass")


                              if (hourToPass != null && minuteToPass != null && localDate >= datenow && hourToPass.hours.inWholeHours > 8 && hourToPass.hours.inWholeHours < 18
                                  ) {
                                  navController.navigate(
                                      "screendetails/$fullname/$phone/" +
                                              "${localDate.dayOfMonth}/${localDate.monthValue}/${localDate.year}/" +
                                              "$hourToPass/$minuteToPass"
                                  )
                              } else {
                                        Toast.makeText(
                                            navController.context,
                                            "No se puede agendar una cita con fecha anterior a la actual",
                                            Toast.LENGTH_SHORT
                                        ).show()

                              }
                          }
                      },

                      enabled = isDateSelected && isTimeSelected

                  ) {
                      Text("Confirmar Fecha y Hora")
                  }
              }
            }
        }



    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun TimePickerDialog(
        title: String = "Selecciona Hora",
        onDismissRequest: () -> Unit,
        confirmButton: @Composable () -> Unit,
        dismissButton: @Composable (() -> Unit)? = null,
        containerColor: Color = MaterialTheme.colorScheme.surface,
        content: @Composable () -> Unit,
    ) {
        Dialog(
            onDismissRequest = onDismissRequest,
            properties = DialogProperties(
                usePlatformDefaultWidth = false
            ),
        ) {
            Surface(
                shape = MaterialTheme.shapes.extraLarge,
                tonalElevation = 6.dp,
                modifier = Modifier
                    .width(IntrinsicSize.Min)
                    .height(IntrinsicSize.Min)
                    .background(
                        shape = MaterialTheme.shapes.extraLarge,
                        color = containerColor
                    ),
                color = containerColor
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 20.dp),
                        text = title,
                        style = MaterialTheme.typography.labelMedium
                    )
                    content()
                    Row(
                        modifier = Modifier
                            .height(40.dp)
                            .fillMaxWidth()
                    ) {
                        Spacer(modifier = Modifier.weight(1f))
                        dismissButton?.invoke()
                        confirmButton()
                    }
                }
            }
        }
    }


@Composable
fun ScreenDetails(fullname: String, phone: String, day: Int, month: Int, year: Int, hour: Int, minute: Int, navController: NavController){


                Surface( // Fondo general de la pantalla
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Detalles de la Cita",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(bottom = 24.dp, top = 24.dp)
                        )

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(16.dp) // Padding interno de la Card
                                    .fillMaxWidth()
                            ) {
                                DetailItem(
                                    icon = Icons.Filled.CalendarToday,
                                    label = "Fecha",
                                    value = String.format("%02d/%02d/%04d", day, month, year)
                                )
                                Divider(modifier = Modifier.padding(vertical = 8.dp))

                                DetailItem(
                                    icon = Icons.Filled.Schedule,
                                    label = "Hora (Formato 24 Horas)",
                                    value = String.format("%02d:%02d", hour, minute)
                                )

                                if (fullname.isNotBlank()) {
                                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                                    DetailItem(
                                        icon = Icons.Filled.Person,
                                        label = "Paciente",
                                        value = fullname
                                    )
                                }

                                if (phone.isNotBlank()) {
                                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                                    DetailItem(
                                        icon = Icons.Filled.Phone,
                                        label = "Teléfono",
                                        value = phone
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(onClick = {
                            navController.navigate("registro")
                            Toast.makeText(
                                navController.context,
                                "Cita confirmada con exito",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp)
                                .height(50.dp))
                        {

                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = "Confirmar Cita",
                                modifier = Modifier.size(ButtonDefaults.IconSize)
                            )
                            Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                            Text("Confirmar Cita")


                        }
                    }
                }
            }

    @Composable
    fun DetailItem(icon: ImageVector, label: String, value: String) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }










