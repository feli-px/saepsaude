package com.saepsaude.projeto.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "tb_atividade")


public class Atividade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String nomeUsuario;
    private String imagem;
    private String senha;
    private LocalDateTime creatdAt;
    private LocalDateTime updatedAt; 
@ManyToOne
@JoinColumn(name = "usuario_id")
private Usuario usuario;
}
