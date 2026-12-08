package br.com.petweb.petweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.petweb.petweb.entity.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Integer> {
    // Suposto método para contar os dados para mandar para os gráficos da chart.js usando JPQL
    @Query("SELECT COUNT(c) FROM Consulta c")
    Long contarConsultas();

}
