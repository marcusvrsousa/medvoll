package com.medvoll.api.medico;

import com.medvoll.api.endereco.Endereco;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name = "medicos")
@Entity(name = "Medico")
@Getter 
@NoArgsConstructor 
@AllArgsConstructor 
@EqualsAndHashCode(of = "id")
public class Medico {

    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String crm;
    
    @Enumerated (EnumType.STRING)
    private Especialidade especialidade;
    
    @Embedded 
    private Endereco endereco;

    private Boolean ativo;

    public Medico(DadosCadastroMedico dados) {
        this.ativo = true;
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.crm = dados.crm();
        this.especialidade = dados.especialidade();
        this.endereco = new Endereco(dados.endereco());
    }

    public void atualizarInformacoes(DadosAtualizacaoMedico dadosMedico) {
        if(dadosMedico.nome() != null){
            this.nome = dadosMedico.nome();
        }
        if(dadosMedico.telefone() != null){
            this.telefone = dadosMedico.telefone();
        }
        if(dadosMedico.endereco() != null){
            this.endereco.atualizarEndereco(dadosMedico.endereco());
        }

    }

    public void excluir(Medico medico) {
        this.ativo = false;
    }
}
