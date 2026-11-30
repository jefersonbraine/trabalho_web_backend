package br.com.uninter.baozi.controller;

import br.com.uninter.baozi.model.Pedido;
import br.com.uninter.baozi.repository.PedidoRepository;
import br.com.uninter.baozi.repository.ClienteRepository;
import br.com.uninter.baozi.repository.ProdutoRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(PedidoRepository pedidoRepository,
                            ClienteRepository clienteRepository,
                            ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pedido criar(@Valid @RequestBody Pedido pedido) {
        clienteRepository.findById(pedido.getClienteId()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cliente informado não existe"));
        produtoRepository.findById(pedido.getProdutoId()).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.BAD_REQUEST, "Produto informado não existe"));
        pedido.setId(null);
        return pedidoRepository.save(pedido);
    }

    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return pedidoRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));
    }

    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id, @Valid @RequestBody Pedido pedido) {
        buscar(id);
        pedido.setId(id);
        return pedidoRepository.save(pedido);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        buscar(id);
        pedidoRepository.deleteById(id);
    }
}
