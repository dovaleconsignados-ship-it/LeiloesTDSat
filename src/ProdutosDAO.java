/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    // Retorna true se o produto foi gravado no banco e false se houve erro
    public boolean cadastrarProduto (ProdutosDTO produto){
        
        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return false;
        }
        
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
        
        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            prep.executeUpdate();
            return true;
            
        } catch (SQLException erro) {
            System.out.println("Erro ao cadastrar produto: " + erro.getMessage());
            return false;
        } finally {
            fecharConexao();
        }
    }

    
    // Busca todos os produtos cadastrados no banco de dados
    public ArrayList<ProdutosDTO> listarProdutos(){
        
        listagem.clear();
        
        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return listagem;
        }
        
        String sql = "SELECT id, nome, valor, status FROM produtos";
        
        try {
            prep = conn.prepareStatement(sql);
            resultset = prep.executeQuery();
            
            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                listagem.add(produto);
            }
            
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos: " + erro.getMessage());
        } finally {
            fecharConexao();
        }
        
        return listagem;
    }

    
    // Busca no banco apenas os produtos com status "Vendido"
    public ArrayList<ProdutosDTO> listarProdutosVendidos(){
        
        ArrayList<ProdutosDTO> vendidos = new ArrayList<>();
        
        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return vendidos;
        }
        
        String sql = "SELECT id, nome, valor, status FROM produtos WHERE status = ?";
        
        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, "Vendido");
            resultset = prep.executeQuery();
            
            while (resultset.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultset.getInt("id"));
                produto.setNome(resultset.getString("nome"));
                produto.setValor(resultset.getInt("valor"));
                produto.setStatus(resultset.getString("status"));
                vendidos.add(produto);
            }
            
        } catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos vendidos: " + erro.getMessage());
        } finally {
            fecharConexao();
        }
        
        return vendidos;                                                                                                                                     
        
    }
    
    // Atualiza o status do produto para "Vendido"

    // Retorna true se algum produto foi atualizado e false se o ID nao existe ou houve erro
    public boolean venderProduto(int id){
        
        conn = new conectaDAO().connectDB();
        if (conn == null) {
            return false;
        }
        
        String sql = "UPDATE produtos SET status = ? WHERE id = ?";
        
        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, "Vendido");
            prep.setInt(2, id);
            int linhasAtualizadas = prep.executeUpdate();
            return linhasAtualizadas > 0;
            
        } catch (SQLException erro) {
            System.out.println("Erro ao vender produto: " + erro.getMessage());
            return false;
        } finally {
            fecharConexao();
        }
    }
    
    private void fecharConexao(){

        try {
            if (resultset != null) resultset.close();
            if (prep != null) prep.close();
            if (conn != null) conn.close();
        } catch (SQLException erro) {
            System.out.println("Erro ao fechar a conexão: " + erro.getMessage());
        }
    }
        
}
