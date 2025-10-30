package com.muscidot.senai.services;

import com.muscidot.senai.dtos.*;
import com.muscidot.senai.models.*;
import com.muscidot.senai.repository.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private List<UsuarioModel> listaUsuario = new ArrayList<UsuarioModel>();
    private Long ultimoId = 0L;

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    //--adicionar usuário
    public RespostaDTO cadastrar(RequisicaoDTO usuarioDto){

        //--Cria objeto usuarioModel
        UsuarioModel usuarioModel = new UsuarioModel();
        usuarioModel.setNome(usuarioDto.getNome());
        usuarioModel.setLogin(usuarioDto.getLogin());
        usuarioModel.setSenha(usuarioDto.getSenha());

        repository.save(usuarioModel);

        //--Retornar resposta positiva!
        RespostaDTO resposta = new  RespostaDTO();
        resposta.setMensagem("sucesso");
        return resposta ;

    }

    //--excluir usuário
    public RespostaDTO excluir(Long id){

        Optional<UsuarioModel> usuarioOP = repository.findById(id);

        if (usuarioOP.isPresent()){
            //--Significa que encontro o usuário pelo ID
            repository.delete(usuarioOP.get());
            RespostaDTO resposta = new  RespostaDTO();
            resposta.setMensagem("sucesso");
            return resposta;
        }

        RespostaDTO resposta = new  RespostaDTO();
        resposta.setMensagem("Não foi possível remover o usuário id = " + id);
        return resposta ;

    }

    //--atualizar usuário
    public RespostaDTO atualizar(Long id, RequisicaoDTO usuarioDto){

        Optional<UsuarioModel> usuarioOP = repository.findById(id);

        if (usuarioOP.isPresent()){
            //--obter o objeto UsuarioModel de dentro do Opcional
            UsuarioModel usuario = usuarioOP.get();
            usuario.setNome(usuarioDto.getNome());
            usuario.setLogin(usuarioDto.getLogin());
            usuario.setSenha(usuarioDto.getSenha());
            repository.save(usuario);
            RespostaDTO resposta = new  RespostaDTO();
            resposta.setMensagem("sucesso");
            return resposta ;
        }

        RespostaDTO resposta = new  RespostaDTO();
        resposta.setMensagem("Não foi possível atualizar o usuário id = " + id);
        return resposta ;

    }

    //--atualizar usuário
    public RespostaDTO atualizar(Long id, UsuarioDTO usuarioDto){

        Optional<UsuarioModel> usuarioOP = repository.findById(id);

        if (usuarioOP.isPresent()){
            //--obter o objeto UsuarioModel de dentro do Opcional
            UsuarioModel usuario = usuarioOP.get();
            usuario.setNome(usuarioDto.getNome());
            usuario.setLogin(usuarioDto.getLogin());
            usuario.setSenha(usuarioDto.getSenha());
            repository.save(usuario);
            RespostaDTO resposta = new  RespostaDTO();
            resposta.setMensagem("sucesso");
            return resposta ;
        }

        RespostaDTO resposta = new  RespostaDTO();
        resposta.setMensagem("Não foi possível atualizar o usuário id = " + id);
        return resposta ;

    }

    //--obter um unico usuário
    public UsuarioDTO obterUsuario(Long id){

        UsuarioDTO usuarioDto = new UsuarioDTO();
        Optional<UsuarioModel> usuarioOP = repository.findById(id);

        if (usuarioOP.isPresent()){
            usuarioDto.setId(usuarioOP.get().getId());
            usuarioDto.setNome(usuarioOP.get().getNome());
            usuarioDto.setLogin(usuarioOP.get().getLogin());
            usuarioDto.setSenha(usuarioOP.get().getSenha());
            return usuarioDto;
        }
        return usuarioDto;
    }

    //--obter todos os usuários
    public List<UsuarioDTO> obterUsuarios(){

        //--Criar a lista de usuarioDTO
        List<UsuarioDTO> listaUsuarioDto = new ArrayList<>();

        List<UsuarioModel> listaUsuarioModel = repository.findAll();

        //--percorrer a lista de usuarioModel
        for (UsuarioModel usuario : listaUsuarioModel){
            //--Criar um objeto usuarioDTO novo
            UsuarioDTO usuarioDto = new UsuarioDTO();
            //--Converter os dados do usuarioModel para usuarioDto
            usuarioDto.setId(usuario.getId());
            usuarioDto.setNome(usuario.getNome());
            usuarioDto.setLogin(usuario.getLogin());
            usuarioDto.setSenha(usuario.getSenha());
            //--adicionar o usuarioDTO na lista de usuarioDTO
            listaUsuarioDto.add(usuarioDto);
        }
        //--retornar a lista de usuarioDTO
        return listaUsuarioDto;
    }

    public boolean validarLogin(LoginDTO loginDto){
        //--buscar do banco de dados o usuário atraves do e-mail/login
        Optional<UsuarioModel> usuarioOP = repository.findByLoginAndSenha(loginDto.getLogin(),loginDto.getSenha());
        //--validar se encontrou o usuário e se a senha é igual
        if (usuarioOP.isPresent() ){
                return true;
        }
        return false;
    }

   }
