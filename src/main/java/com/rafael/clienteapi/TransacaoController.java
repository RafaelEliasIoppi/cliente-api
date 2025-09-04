package com.rafael.clienteapi;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TransacaoController {

    private final TransacaoClient client = new TransacaoClient();

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("transacao", new TransacaoRequestDTO());
        model.addAttribute("estatisticas", null);
        return "index";
    }

    @PostMapping("/enviar")
    public String enviarTransacao(@ModelAttribute TransacaoRequestDTO transacao,
                                  RedirectAttributes redirectAttributes) {
        client.adicionarTransacao(transacao);
        redirectAttributes.addFlashAttribute("mensagem", "Transação enviada com sucesso!");
        return "redirect:/estatisticas?intervaloBusca=60";
    }

    @GetMapping("/estatisticas")
    public String consultarEstatisticas(@RequestParam int intervaloBusca, Model model,
                                        @ModelAttribute("mensagem") String mensagem) {
        EstatisticasResponseDTO estatisticas = client.consultarEstatisticas(intervaloBusca);
        model.addAttribute("estatisticas", estatisticas);
        model.addAttribute("transacao", new TransacaoRequestDTO());
        model.addAttribute("mensagem", mensagem);
        return "index";
    }
}
