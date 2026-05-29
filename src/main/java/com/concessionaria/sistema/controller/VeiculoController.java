package com.concessionaria.sistema.controller;

import com.concessionaria.sistema.entity.Veiculo;
import com.concessionaria.sistema.repository.VeiculoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class VeiculoController {

    @Autowired
    private VeiculoRepository repository;

    @GetMapping("/")
public String listar(@RequestParam(required = false) String marca, Model model){

    if(marca != null && !marca.isEmpty()){

        model.addAttribute("veiculos",
                repository.findByMarcaContainingIgnoreCase(marca));

    }else{

        model.addAttribute("veiculos", repository.findAll());

    }

    return "index";
}

    @PostMapping("/salvar")
    public String salvar(Veiculo veiculo){

        repository.save(veiculo);

        return "redirect:/";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id){

        repository.deleteById(id);

        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){

        Veiculo veiculo = repository.findById(id).orElse(null);

        model.addAttribute("veiculo", veiculo);

        return "editar";
    }

    @PostMapping("/atualizar")
    public String atualizar(Veiculo veiculo){

        repository.save(veiculo);

        return "redirect:/";
    }

}