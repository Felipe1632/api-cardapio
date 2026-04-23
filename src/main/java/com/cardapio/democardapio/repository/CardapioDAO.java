/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cardapio.democardapio.repository;

import com.cardapio.democardapio.model.CardapioBean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Aluno
 */
public class CardapioDAO {
    
    //Metodo READ
    public List<CardapioBean> lerTodos() {
        List<CardapioBean> dados = new ArrayList();
                try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            ResultSet rs = null;
            
            stmt = conn.prepareStatement("SELECT * FROM itens");
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                CardapioBean itens = new CardapioBean();
                itens.setId(rs.getInt("id"));
                itens.setNome(rs.getString("nome"));
                itens.setPreco(rs.getDouble("preco"));
                itens.setCategoria(rs.getString("categoria"));
                itens.setDisponivel(rs.getBoolean("disponivel"));
                dados.add(itens);
            }
        } catch(SQLException e ) {
            e.printStackTrace();
        }
        return dados;
    }
    
    //Metodo UPDATE
    public void editar(CardapioBean itens) {
                try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(
                "UPDATE itens SET nome=?, preco=?, categoria=?, disponivel=? WHERE id=?"
            );
            stmt.setString(1, itens.getNome());
            stmt.setDouble(2, itens.getPreco());
            stmt.setString(3, itens.getCategoria());
            stmt.setBoolean(4, itens.getDisponivel());
            stmt.setInt(5, itens.getId());
            
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    
    //Metodo CREATE
        public void adicionar(CardapioBean itens) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = null;
            stmt = conn.prepareStatement("INSERT INTO itens (nome, preco, categoria, disponivel)"
                    + "VALUES (?,?,?,?)");

            stmt.setString(1, itens.getNome());
            stmt.setDouble(2, itens.getPreco());
            stmt.setString(3, itens.getCategoria());
            stmt.setBoolean(4, itens.getDisponivel());
            
            stmt.executeUpdate();
            
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
        
    
    //Metodo DELETE
            public void deletar(int id) {
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM itens WHERE id = ?");
            stmt.setInt(1, id);
            stmt.executeUpdate();
            stmt.close();
            conn.close();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
