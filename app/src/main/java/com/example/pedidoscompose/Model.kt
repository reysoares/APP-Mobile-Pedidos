package com.example.pedidoscompose

// Modelo de Dados do Pedido
data class Pedido(
    val id: Long,
    val mesa: String,
    val itens: String,
    val valor: Double,
    val pagamento: String, // PIX, Cartão, Espécie
    var entregue: Boolean = false
)

// Enumeração para controlar a navegação
enum class Tela { HOME, ADICIONAR, ATIVOS, ENTREGUES }

