package com.boligon.gerenciamento_pedidos.repository;

import com.boligon.gerenciamento_pedidos.entity.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<PedidoEntity, Long> {
}
