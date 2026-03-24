package com.bn.Order.models;
import com.bn.Order.enums.PedidoEnum;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_pedido")
public class PedidoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "DataPedido")
    private LocalDateTime data;
    @Column(name = "ValorTotalPedido")
    private BigDecimal valorTotal;
    @Column(name = "StatusPedido")
    private PedidoEnum status;

    public PedidoModel() {
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getData() {
        return data;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public PedidoEnum getStatus() {
        return status;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void setStatus(PedidoEnum status) {
        this.status = status;
    }
}
