package br.com.petweb.petweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.petweb.petweb.entity.Veterinario;

public interface VeterinarioRepository extends JpaRepository<Veterinario, Integer> {
    // Suposto método para contar os dados para mandar para os gráficos da chart.js usando JPQL
    @Query("SELECT COUNT(v) FROM Veterinario v")
    Long contarVeterinarios();

}
