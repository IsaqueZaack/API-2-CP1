package br.com.fiap.api_2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ComidaController {

    @GetMapping("/comidas")
    public String listarComidas() {
        return "Comidas disponíveis: Pizza, Hambúrguer, Sushi";
    }

    @GetMapping("/comidas/destaque")
    public String comidaDestaque() {
        return "Comida destaque do dia: Pizza";
    }

}
