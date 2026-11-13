package com.br.revestu.produto;

import jakarta.validation.constraints.NotBlank;

public record ProdutoRequest (@NotBlank
                              String idPRoduto) {
}
