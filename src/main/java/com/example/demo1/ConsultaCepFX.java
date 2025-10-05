package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ConsultaCepFX {

    @FXML private TextField txtCep;
    @FXML private Label lblLogradouro, lblBairro, lblCidade, lblEstado, lblDDD;

    @FXML
    protected void buscarCep() {
        try {
            String cep = txtCep.getText().trim();
            if (cep.isEmpty()) {
                showAlert("Digite um CEP antes de buscar!");
                return;
            }

            String url = "https://viacep.com.br/ws/" + cep + "/json/";
            HttpURLConnection conexao = (HttpURLConnection) new URL(url).openConnection();
            conexao.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conexao.getInputStream(), "UTF-8"));
            StringBuilder resposta = new StringBuilder();
            String linha;
            while ((linha = reader.readLine()) != null) resposta.append(linha);
            reader.close();

            JSONObject json = new JSONObject(resposta.toString());

            if (json.has("erro")) {
                showAlert("CEP não encontrado!");
                return;
            }

            lblLogradouro.setText(json.optString("logradouro", "-"));
            lblBairro.setText(json.optString("bairro", "-"));
            lblCidade.setText(json.optString("localidade", "-"));
            lblEstado.setText(json.optString("uf", "-"));
            lblDDD.setText(json.optString("ddd", "-"));
        } catch (Exception e) {
            showAlert("Erro ao buscar o CEP: " + e.getMessage());
        }
    }

    @FXML
    protected void limparCampos() {
        txtCep.clear();
        lblLogradouro.setText("-");
        lblBairro.setText("-");
        lblCidade.setText("-");
        lblEstado.setText("-");
        lblDDD.setText("-");
    }

    private void showAlert(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
