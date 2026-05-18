package Cliente.Cadastro.service;

import Cliente.Cadastro.model.Cliente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteService {
    private List<Cliente> clientes = new ArrayList<>();
    private Long nextId = 1L;

    public List<Cliente> listar(){
        return clientes;
    }

    public Cliente criar(Cliente cliente) {
        cliente.setId(nextId++);
        clientes.add(cliente);
        return cliente;
    }
    public Cliente buscarPorId(Long id) {

        for (Cliente c : clientes) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public boolean remover(Long id) {

        return clientes.removeIf(c -> c.getId().equals(id));
    }

    public Cliente atualizar(Long id, Cliente novo) {

        Cliente existente = buscarPorId(id);

        if (existente != null) {
            existente.setNome(novo.getNome());
            existente.setEmail(novo.getEmail());
            existente.setIdade(novo.getIdade());

            return existente;
        }
        return null;
    }
}
