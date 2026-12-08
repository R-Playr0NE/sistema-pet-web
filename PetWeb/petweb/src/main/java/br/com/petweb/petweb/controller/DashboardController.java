
package br.com.petweb.petweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.petweb.petweb.service.DashboardService;

@Controller
@RequestMapping("/admin")
public class DashboardController {

    private final DashboardService dashboardService;

    // Injeção do Service
    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // Página principal da Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        // Busca as estatísticas no Service
        model.addAllAttributes(
                dashboardService.obterEstatisticas());

        return "admin/dashboard";
    }
}
