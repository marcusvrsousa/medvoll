package com.medvoll.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.medvoll.api.medico.DadosAtualizacaoMedico;
import com.medvoll.api.medico.DadosCadastroMedico;
import com.medvoll.api.medico.DadosListagemMedico;
import com.medvoll.api.medico.Medico;
import com.medvoll.api.medico.MedicoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired 
    MedicoRepository medicoRepository;

    @PostMapping 
    @Transactional 
    public void cadastrar(@RequestBody @Valid DadosCadastroMedico dados){
        medicoRepository.save(new Medico(dados));
    }

    @GetMapping 
    public Page<DadosListagemMedico> listar(@PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao){
        return medicoRepository.findAllByAtivoTrue(paginacao)
            .map(DadosListagemMedico::new);
    }

    @PutMapping 
    @Transactional  
    public void atualizar(@RequestBody @Valid DadosAtualizacaoMedico dadosMedico){
        Medico medico = medicoRepository.getReferenceById(dadosMedico.id());
        medico.atualizarInformacoes(dadosMedico);
    }

    
    @DeleteMapping("/{id}") 
    @Transactional  
    public void excluir(@PathVariable Long id){
        var medico = medicoRepository.getReferenceById(id);
        if(medico != null){
            medico.excluir(medico);
        }
    }

}
