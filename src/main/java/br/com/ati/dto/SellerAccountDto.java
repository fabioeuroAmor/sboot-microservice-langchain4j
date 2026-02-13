package br.com.ati.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SellerAccountDto {


    private Integer id;

    private String name;

    private String owner;

    private Boolean isTest;

    private String type;

    private Integer status;

    //menssage recebida no assistant na Controller
    private String message;

    private Double sales;



}
