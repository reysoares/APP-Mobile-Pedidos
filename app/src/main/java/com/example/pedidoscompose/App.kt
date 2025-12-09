package com.example.pedidoscompose

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun AppGerenciadorPedidos() {
    // ESTADO GLOBAL DO APP
    var telaAtual by remember { mutableStateOf(Tela.HOME) }
    val listaPedidos = remember { mutableStateListOf<Pedido>() }

    // Calcula o total apenas dos pedidos ENTREGUES
    val totalEntregues = listaPedidos.filter { it.entregue }.sumOf { it.valor }

    // Controle do botão "Voltar" do celular
    BackHandler(enabled = telaAtual != Tela.HOME) {
        telaAtual = Tela.HOME
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFF5F5F5)
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            // Navegação simples
            when (telaAtual) {
                Tela.HOME -> TelaHome(
                    total = totalEntregues,
                    onNavegar = { novaTela -> telaAtual = novaTela }
                )
                Tela.ADICIONAR -> TelaAdicionar(
                    onVoltar = { telaAtual = Tela.HOME },
                    onSalvar = { novoPedido ->
                        listaPedidos.add(novoPedido)
                        telaAtual = Tela.HOME
                    }
                )
                Tela.ATIVOS -> TelaLista(
                    titulo = "Pedidos Ativos",
                    pedidos = listaPedidos.filter { !it.entregue },
                    onVoltar = { telaAtual = Tela.HOME },
                    onAcao = { pedido ->
                        // Marca como entregue
                        val index = listaPedidos.indexOf(pedido)
                        if (index != -1) {
                            listaPedidos[index] = listaPedidos[index].copy(entregue = true)
                        }
                    },
                    onDeletar = { pedido -> listaPedidos.remove(pedido) },
                    isAtivos = true
                )
                Tela.ENTREGUES -> TelaLista(
                    titulo = "Pedidos Entregues",
                    pedidos = listaPedidos.filter { it.entregue },
                    onVoltar = { telaAtual = Tela.HOME },
                    onAcao = null,
                    onDeletar = { pedido -> listaPedidos.remove(pedido) },
                    isAtivos = false
                )
            }
        }
    }
}
