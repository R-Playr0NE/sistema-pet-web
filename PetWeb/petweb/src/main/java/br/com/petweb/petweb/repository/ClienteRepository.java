package br.com.petweb.petweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.petweb.petweb.entity.Cliente;

//extends é bastante utilizada para herança
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    // Suposto método para contar os dados para mandar para os gráficos da chart.js usando JPQL
    @Query("SELECT COUNT(c) FROM Cliente c")
    Long contarClientes();
}
