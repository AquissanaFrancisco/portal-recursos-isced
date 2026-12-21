package com.escola.api.model

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlack;
import lombok.*;

@Entity
@Table(name = "estudante")
@Data
@NoArgsConstructor
@AllArgsConstructor

Public class Estudante{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do estudante é obrigatório")
    @Column (nullable = false)
    private String nome;

    @NotBlank(message = "O número da matrícula é obrigatório")
    @Column (nullable = false)
    private String matricula;

    @Email(message = "Formate de e-mail inválida")
    @NotBlank(message = "O e-mail é obrigatório")
    @Column (nullable = false, unique = true)
    private String e-mail;

    @NotBlank(message = "A especilidade é obrigatória")
    @Column(nullable = false)
    private String especilidade;
    
}