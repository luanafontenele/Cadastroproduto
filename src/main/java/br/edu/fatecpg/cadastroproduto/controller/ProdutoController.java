package br.edu.fatecpg.cadastroproduto.controller;

import br.edu.fatecpg.cadastroproduto.model.Produto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ProdutoController {
    private static final List<Produto> produtos = new ArrayList<>();

    @GetMapping("/")
    public String index(){                 //método
        return "redirect:/cadastrar";
    }

    @PostMapping("/cadastrar")
    public String cadastrarproduto(@ModelAttribute Produto produto, Model model){
        if(produto.getPreco() < 0){
            model.addAttribute("erro", "Preço não pode ser negativo!");
            return "cadastrar";
        }
        produtos.add(produto);
        return "redirect:/lista";
    }

    @GetMapping("/cadastrar")
    public String exibirFormulario(Model model) {
        model.addAttribute("produto", new Produto());
        return "cadastrar";
    }

    @GetMapping("/lista")
    public String exibirlista(Model model){
        model.addAttribute("produtos", produtos);
        return "lista";
    }

    @GetMapping("/remover/{index}")
    public String remover(@PathVariable int index){
        if(index >= 0 && index < produtos.size()){
            produtos.remove(index);
        }
        return "redirect:/lista";
    }
}
