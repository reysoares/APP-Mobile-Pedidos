package com.example.pedidoscompose

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Botão colorido do Menu Principal
@Composable
fun BotaoMenuCustom(texto: String, cor: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = cor)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = texto, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

// Cartão que exibe os detalhes do pedido na lista
@Composable
fun CardPedido(
    pedido: Pedido,
    onAcao: ((Pedido) -> Unit)?,
    onDeletar: (Pedido) -> Unit,
    isAtivo: Boolean
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Mesa ${pedido.mesa}", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF2D3250))
                Text("R$ %.2f".format(pedido.valor), fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F5F72))
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            Text("Itens:", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Gray)
            Text(pedido.itens, fontSize = 16.sp, modifier = Modifier.padding(bottom = 8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Pagamento: ", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.Gray)
                Text(pedido.pagamento, fontSize = 14.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                // Botão de Deletar
                IconButton(onClick = { onDeletar(pedido) }) {
                    Icon(Icons.Default.Delete, contentDescription = "Deletar", tint = Color.Red)
                }

                if (isAtivo && onAcao != null) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = { onAcao(pedido) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF66BB6A))
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("ENTREGAR")
                    }
                } else {
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        color = Color(0xFFE8F5E9),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "CONCLUÍDO",
                            color = Color(0xFF2E7D32),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

