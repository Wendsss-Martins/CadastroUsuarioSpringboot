package com.javanauta.cadastro_usuario.business;

import com.javanauta.cadastro_usuario.infraestructure.entitys.Usuario;
import com.javanauta.cadastro_usuario.infraestructure.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void salvarUsuario(Usuario usuario) {
        repository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
    return repository.findByEmail(email).orElseThrow(
            () -> new RuntimeException("Email não encontrado")
    );
    }

  public void deletarUsuarioPorEmail(String email) {
        repository.deleteByEmail(email);
  }

  public void atualizarUsuarioPorId(Integer Id, Usuario usuario) {
        Usuario usuarioEntity = repository.findById(Id).orElseThrow(() -> new RuntimeException("Usuario não encontrado"));
        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuarioEntity.getEmail() != null ? usuario.getEmail() : usuarioEntity.getEmail())
                .nome(usuarioEntity.getNome() != null ? usuario.getNome() : usuarioEntity.getNome())
                .id(usuarioEntity.getId())
                .build();
        repository.saveAndFlush(usuarioAtualizado);
  }
}
