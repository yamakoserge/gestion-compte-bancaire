package net.yamako.gestioncomptebancaire.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class OperationDto {
    private long compteId;
    private double amount;

}
