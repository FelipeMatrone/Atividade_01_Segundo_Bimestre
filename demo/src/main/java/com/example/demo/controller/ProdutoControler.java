package com.example.demo.controller;


import com.example.demo.models.ProdutoModel;
import com.example.demo.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path ="/produtos")

public class ProdutoControler {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public List<ProdutoModel> findAll(){
        return  produtoService.findAll();
    }
    @PostMapping
    public ProdutoModel criarPessoa(@RequestBody ProdutoModel produtoModel ){
        return  produtoService.criarProduto(produtoModel);
    }

}
