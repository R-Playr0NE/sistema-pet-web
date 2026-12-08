
package br.com.petweb.petweb.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import br.com.petweb.petweb.repository.ClienteRepository;
import br.com.petweb.petweb.repository.AnimalRepository;
import br.com.petweb.petweb.repository.VeterinarioRepository;
import br.com.petweb.petweb.repository.ConsultaRepository;
import br.com.petweb.petweb.repository.ProdutoRepository;

@Service
public class DashboardService {

    // Injeção dos Repositories
    private final ClienteRepository clienteRepository;
    private final AnimalRepository animalRepository;
    private final VeterinarioRepository veterinarioRepository;
    private final ConsultaRepository consultaRepository;
    private final ProdutoRepository produtoRepository;

    // Construtor
    public DashboardService(
            ClienteRepository clienteRepository,
            AnimalRepository animalRepository,
            VeterinarioRepository veterinarioRepository,
            ConsultaRepository consultaRepository,
            ProdutoRepository produtoRepository) {

        this.clienteRepository = clienteRepository;
        this.animalRepository = animalRepository;
        this.veterinarioRepository = veterinarioRepository;
        this.consultaRepository = consultaRepository;
        this.produtoRepository = produtoRepository;
    }

    // Método responsável por reunir as estatísticas
    public Map<String, Long> obterEstatisticas() {

        return Map.of(
                "clientes", clienteRepository.contarClientes(),
                "animais", animalRepository.contarAnimais(),
                "veterinarios", veterinarioRepository.contarVeterinarios(),
                "consultas", consultaRepository.contarConsultas(),
                "produtos", produtoRepository.contarProdutos());
    }
}
