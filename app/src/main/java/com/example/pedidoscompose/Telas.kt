package com.example.pedidoscompose

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- TELA HOME ---
@Composable
fun TelaHome(total: Double, onNavegar: (Tela) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Cabeçalho Azul Curvo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(Color(0xFF2D3250))
                .padding(24.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Gerenciar Pedidos",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total:", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Surface(
                        color = Color.White,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.width(120.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                            Text("R$ %.2f".format(total), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color.Black)
                        }
                    }
                }
            }
        }

        // Menu de Botões
        Column(
            modifier = Modifier.padding(24.dp).fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            BotaoMenuCustom("ADICIONAR", Color(0xFF1F5F72)) { onNavegar(Tela.ADICIONAR) }
            BotaoMenuCustom("ATIVOS", Color(0xFF42C2EE)) { onNavegar(Tela.ATIVOS) }
            BotaoMenuCustom("ENTREGUES", Color(0xFF66BB6A)) { onNavegar(Tela.ENTREGUES) }
        }
    }
}

// --- TELA ADICIONAR ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaAdicionar(onVoltar: () -> Unit, onSalvar: (Pedido) -> Unit) {
    var mesa by remember { mutableStateOf("") }
    var itens by remember { mutableStateOf("") }
    var valor by remember { mutableStateOf("") }
    val opcoesPagamento = listOf("PIX", "Cartão", "Espécie")
    var pagamentoSelecionado by remember { mutableStateOf(opcoesPagamento[0]) }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Novo Pedido", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF0F0F0))
            )
        },
        containerColor = Color(0xFFF0F0F0)
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(24.dp).fillMaxSize()
        ) {
            OutlinedTextField(
                value = mesa, onValueChange = { mesa = it },
                label = { Text("Número da Mesa") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = itens, onValueChange = { itens = it },
                label = { Text("Itens do Pedido") },
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = valor, onValueChange = { valor = it },
                label = { Text("Valor Total (R$)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White)
            )
            Spacer(modifier = Modifier.height(24.dp))

            Text("Forma de Pagamento:", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(8.dp))

            Column(modifier = Modifier.background(Color.White, RoundedCornerShape(8.dp)).padding(8.dp)) {
                opcoesPagamento.forEach { opcao ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth().clickable { pagamentoSelecionado = opcao }.padding(vertical = 4.dp)
                    ) {
                        RadioButton(selected = (opcao == pagamentoSelecionado), onClick = { pagamentoSelecionado = opcao })
                        Text(text = opcao, fontSize = 16.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (mesa.isNotEmpty() && itens.isNotEmpty() && valor.isNotEmpty()) {
                        try {
                            val valorDouble = valor.replace(",", ".").toDouble()
                            val novoPedido = Pedido(
                                id = System.currentTimeMillis(),
                                mesa = mesa, itens = itens, valor = valorDouble, pagamento = pagamentoSelecionado
                            )
                            onSalvar(novoPedido)
                            Toast.makeText(context, "Pedido Salvo!", Toast.LENGTH_SHORT).show()
                        } catch (e: Exception) {
                            Toast.makeText(context, "Valor inválido", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(context, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1F5F72))
            ) {
                Text("SALVAR", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// --- TELA DE LISTAGEM ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaLista(
    titulo: String,
    pedidos: List<Pedido>,
    onVoltar: () -> Unit,
    onAcao: ((Pedido) -> Unit)?,
    onDeletar: (Pedido) -> Unit,
    isAtivos: Boolean
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(titulo, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = if (isAtivos) Color(0xFF42C2EE) else Color(0xFF66BB6A),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF0F0F0)
    ) { padding ->
        if (pedidos.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Nenhum pedido encontrado.", color = Color.Gray, fontSize = 18.sp)
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(pedidos) { pedido ->
                    CardPedido(pedido, onAcao, onDeletar, isAtivos)
                }
            }
        }
    }
}

