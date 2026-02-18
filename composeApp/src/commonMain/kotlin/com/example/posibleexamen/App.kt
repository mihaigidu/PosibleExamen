package com.example.posibleexamen

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.* // Para WindowInsets y safeDrawing
import androidx.compose.foundation.lazy.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
// Importes generados para el logo
import posibleexamen.composeapp.generated.resources.Res
import posibleexamen.composeapp.generated.resources.logo

@Composable
fun App() {
    var pantallaActual by remember { mutableStateOf("Bienvenida") }
    val listaPersonas = remember { mutableStateListOf<Persona>() }

    MaterialTheme {
        Scaffold(
            // CORRECCIÓN: Este modificador empuja la barra debajo del notch/cámara
            modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing),
            topBar = {
                TopAppBar(
                    backgroundColor = BlueNav,
                    elevation = 4.dp,
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Punto 1: Logo y título [cite: 10, 11]
                            Image(
                                painter = painterResource(Res.drawable.logo),
                                contentDescription = "Logo",
                                modifier = Modifier.size(30.dp)
                            )
                            Text(" Empleo", color = Color.White)
                        }
                    },
                    actions = {
                        // Navegación
                        TextButton(onClick = { pantallaActual = "Inscripción" }) { Text("Insc.", color = Color.White) }
                        TextButton(onClick = { pantallaActual = "Solicitudes" }) { Text("Sol.", color = Color.White) }
                        TextButton(onClick = { pantallaActual = "Ayuda" }) { Text("Ayuda", color = Color.White) }
                    }
                )
            }
        ) { padding ->
            Box(modifier = Modifier.padding(padding).fillMaxSize()) {
                when (pantallaActual) {
                    "Inscripción" -> PantallaInscripcion { listaPersonas.add(it) }
                    "Solicitudes" -> PantallaSolicitudes(listaPersonas) { listaPersonas.remove(it) }
                    "Ayuda" -> PantallaAyuda()
                    else -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Bienvenido a la App de Empleo", style = MaterialTheme.typography.h5, color = Color344C92)
                    }
                }
            }
        }
    }
}

@Composable
fun PantallaInscripcion(onGuardar: (Persona) -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var dni by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf(18f) }
    var sexo by remember { mutableStateOf("Masculino") }
    var email by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var habilidades by remember { mutableStateOf("") }

    val opcionesSexo = listOf("Masculino", "Femenino", "Otro", "No desea compartirlo")

    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        // Campos obligatorios [cite: 23-30]
        OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre y Apellidos") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = dni, onValueChange = { dni = it }, label = { Text("DNI") }, modifier = Modifier.fillMaxWidth())

        // Edad (18 a 67) [cite: 26]
        Text("Edad: ${edad.toInt()}", modifier = Modifier.padding(top = 8.dp))
        Slider(
            value = edad,
            onValueChange = { edad = it },
            valueRange = 18f..67f,
            colors = SliderDefaults.colors(thumbColor = Color308B85) // Corregido el nombre del color
        )

        // Sexo [cite: 27]
        Text("Sexo:")
        opcionesSexo.forEach { opcion ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = (sexo == opcion), onClick = { sexo = opcion })
                Text(opcion)
            }
        }

        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Teléfono") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = habilidades, onValueChange = { habilidades = it }, label = { Text("Habilidades") }, modifier = Modifier.fillMaxWidth().height(100.dp))

        Row(modifier = Modifier.padding(top = 16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            // Punto 2: Botones [cite: 31]
            Button(onClick = { nombre = ""; dni = ""; habilidades = ""; email = ""; telefono = "" }, colors = ButtonDefaults.buttonColors(backgroundColor = Color8A9586)) {
                Text("Borrar", color = Color.White)
            }
            Button(onClick = {
                onGuardar(Persona(nombre, dni, edad.toInt(), sexo, email, telefono, habilidades))
                nombre = ""; dni = ""; habilidades = ""; email = ""; telefono = ""
            }, colors = ButtonDefaults.buttonColors(backgroundColor = Color344C92)) {
                Text("Guardar", color = Color.White)
            }
        }
    }
}

@Composable
fun PantallaSolicitudes(personas: List<Persona>, onBorrar: (Persona) -> Unit) {
    var filtro by remember { mutableStateOf("") }
    var seleccionado by remember { mutableStateOf<Persona?>(null) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        // Punto 4: Filtro [cite: 36]
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(value = filtro, onValueChange = { filtro = it }, label = { Text("Filtrar por nombre") }, modifier = Modifier.weight(1f))
            Button(onClick = { filtro = "" }, modifier = Modifier.padding(start = 4.dp), colors = ButtonDefaults.buttonColors(backgroundColor = Color4898BB)) {
                Text("X")
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Punto 3: Listado [cite: 32, 33]
        LazyColumn {
            items(personas.filter { it.nombre.contains(filtro, ignoreCase = true) }) { p ->
                Card(elevation = 4.dp, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { seleccionado = p }, backgroundColor = Color82A1D1) {
                    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(p.nombre)
                        IconButton(onClick = { onBorrar(p) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Borrar")
                        }
                    }
                }
            }
        }

        // Mostrar detalles [cite: 34, 35]
        seleccionado?.let { p ->
            AlertDialog(
                onDismissRequest = { seleccionado = null },
                confirmButton = { Button(onClick = { seleccionado = null }) { Text("Cerrar") } },
                title = { Text("Detalles de ${p.nombre}") },
                text = { Text("DNI: ${p.dni}\nEdad: ${p.edad}\nSexo: ${p.sexo}\nEmail: ${p.email}\nTel: ${p.telefono}\nHabilidades: ${p.habilidades}") }
            )
        }
    }
}

@Composable
fun PantallaAyuda() {
    val uriHandler = LocalUriHandler.current
    // Texto de ayuda literal del enunciado
    val textoAyuda = """Esta aplicación busca facilitarte la búsqueda de trabajo mediante la presentación de un minicurriculo. Buscar trabajo supone asumir un proceso activo, estructurado y exigente que requiere planificación, disciplina y estrategia, más que una simple búsqueda pasiva. No se trata solo de enviar currículos, sino de gestionar una "carrera profesional" personal, entendiendo que es un trabajo en sí mismo. 
        
Buscar trabajo implica dedicar tiempo diario, establecer metas, mantener un horario y desarrollar hábitos como investigar empresas, redactar currículos personalizados y preparar entrevistas.
        
El proceso incluye múltiples pasos: desde autoevaluarse (qué te gusta, qué habilidades tienes), localizar ofertas (a través de portales como Indeed, LinkedIn, o redes personales), enviar candidaturas, prepararse para entrevistas y mantener una red activa."""

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // CORRECCIÓN: Añadimos el componente Text para mostrar el contenido
        Text(
            text = textoAyuda,
            style = MaterialTheme.typography.body1,
            color = Color.Black // Aseguramos que el color sea visible sobre el fondo blanco
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Punto 5: Botón enlace SEPE
        Button(
            onClick = { uriHandler.openUri("https://www.sepe.es/HomeSepe/es/") },
            colors = ButtonDefaults.buttonColors(backgroundColor = Color48AABB),
            modifier = Modifier.fillMaxWidth() // Opcional: hace el botón más fácil de pulsar en móvil
        ) {
            Text("Visitar Web SEPE", color = Color.White)
        }
    }
}