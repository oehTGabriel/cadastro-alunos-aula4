package com.theo.cadastro_alunos.service;

import com.theo.cadastro_alunos.model.Aluno;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AlunoService {

    private List<Aluno> alunos = new ArrayList<>();
    private Long contador = 1L;

    public List<Aluno> listar() {
        return alunos;
    }

    public void salvar(Aluno aluno) {
        aluno.setId(contador++);
        alunos.add(aluno);
    }

    public Aluno buscarPorId(Long id) {
        for (Aluno a : alunos) {
            if (a.getId().equals(id)) {
                return a;
            }
        }
        return null;
    }

    public void atualizar(Aluno aluno) {
        Aluno existente = buscarPorId(aluno.getId());
        existente.setNome(aluno.getNome());
        existente.setEmail(aluno.getEmail());
        existente.setCurso(aluno.getCurso());
    }

    public void deletar(Long id) {
        alunos.removeIf(a -> a.getId().equals(id));
    }
}