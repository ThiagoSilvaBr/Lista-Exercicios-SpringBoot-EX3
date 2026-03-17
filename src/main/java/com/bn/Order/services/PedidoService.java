package com.bn.Order.services;

import com.bn.Order.models.PedidoModel;
import com.bn.Order.repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public List<PedidoModel> findAll(){
        return pedidoRepository.findAll();
    }

    public Optional<PedidoModel> procurarById(Long Id){
        return pedidoRepository.findById(Id);
    }

    public PedidoModel criarPedido(PedidoModel pedidoModel){
        return pedidoRepository.save(pedidoModel);
    }

    /*
    public PedidoModel atualizarPedido(Long Id, PedidoModel pedidoModel){
        PedidoModel pedido = procurarById(Id).get();
        pedido.setStatus(pedidoModel.getStatus());

        return pedidoRepository.save(pedido);
    }
     */

    public void deleteById(Long id){
        pedidoRepository.deleteById(id);
    }
}
