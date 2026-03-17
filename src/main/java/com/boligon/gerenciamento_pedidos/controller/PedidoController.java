package com.boligon.gerenciamento_pedidos.controller;

import com.boligon.gerenciamento_pedidos.entity.PedidoEntity;
import com.boligon.gerenciamento_pedidos.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<PedidoEntity> save(@RequestBody PedidoEntity novoPedido) {
        PedidoEntity pedido = pedidoService.save(novoPedido);
        return ResponseEntity.status(201).body(pedido);
    }

    @GetMapping
    public ResponseEntity<List<PedidoEntity>> findAll() {
        List<PedidoEntity> pedidosList = pedidoService.findAll();
        return ResponseEntity.ok().body(pedidosList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoEntity> findById(@PathVariable Long id) {
        Optional<PedidoEntity> pedido = pedidoService.findById(id);
        if(pedido.isPresent()) {
            return ResponseEntity.ok().body(pedido.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        pedidoService.deleteById(id);
        return ResponseEntity.status(204).build();
    }
}
