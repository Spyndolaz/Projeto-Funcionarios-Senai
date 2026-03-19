package com.example.funcionario.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Setter
@Getter
@Table (name = "TBFUNCIONARIO")
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Preencha o nome do funcionário")
    private String nome;


    @NotNull(message = "Preencha o salário do funcionário")
    @Positive(message = "Preencha um valor positivo")
    @Min(value = 0)
    private Double salario;

    @NotBlank(message = "Preencha o cargo do funcionário!")
    private String cargo;

    @NotBlank(message = "Preencha o email!")
    @Email(message = "Email precisa ser igual ao registrado")

    private String email;

    private Funcionario() {}
}
