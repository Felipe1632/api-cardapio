/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cardapio.democardapio.service;

import com.cardapio.democardapio.model.CardapioBean;
import com.cardapio.democardapio.repository.CardapioDAO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class CardapioService {
    
    @Autowired
    private CardapioDAO repository;
    
        public List<CardapioBean> lerTodos() {
        return repository.lerTodos();
    }
       
    public void editar(CardapioBean itens) {
        repository.editar(itens);
    }
    
    public void adicionar(CardapioBean itens) {
        repository.adicionar(itens);
    }
    
    public void deletar(int id) {
        repository.deletar(id);
    }
}
