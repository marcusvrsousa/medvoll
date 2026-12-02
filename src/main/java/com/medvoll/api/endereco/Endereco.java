package com.medvoll.api.endereco;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Endereco
 */
@Embeddable 
@Getter 
@NoArgsConstructor 
@AllArgsConstructor 
public class Endereco {

    
    private String logradouro;
    private String bairro;
    private String cidade;
    private String cep;
    private String uf;
    private String numero;
    private String complemento;
    
    public Endereco(DadosEndereco endereco) {
        this.logradouro = endereco.logradouro();
        this.bairro = endereco.bairro();
        this.cidade = endereco.cidade();
        this.cep = endereco.cep();
        this.uf = endereco.uf();
        this.numero = endereco.numero();
        this.complemento = endereco.complemento();
    }

    public void atualizarEndereco(DadosEndereco dadosEndereco) {
        if(dadosEndereco.logradouro() != null){
            this.logradouro = dadosEndereco.logradouro();
        }
        if(dadosEndereco.bairro() != null){
            this.bairro = dadosEndereco.bairro();
        }
        if(dadosEndereco.cidade() != null){
            this.cidade = dadosEndereco.cidade();
        }
        if(dadosEndereco.cep() != null){
            this.cep = dadosEndereco.cep();
        }
        if(dadosEndereco.uf() != null){
            this.uf = dadosEndereco.uf();
        }
        if(dadosEndereco.numero() != null){
            this.numero = dadosEndereco.numero();
        }
        if(dadosEndereco.complemento() != null){
            this.complemento = dadosEndereco.complemento();
        }
    }
}
