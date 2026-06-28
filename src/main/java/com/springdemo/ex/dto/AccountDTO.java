package com.springdemo.ex.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AccountDTO {

    @NotBlank(message = "El campo 'accountNumber' es obligatorio.")
    private String accountNumber;

    @NotBlank(message = "El campo 'customerName' es obligatorio.")
    private String customerName;

    @NotNull(message = "El campo 'balance' es obligatorio.")
    @Min(value = 0, message = "El balance debe ser mayor o igual a 0.")
    private Double balance;
}
