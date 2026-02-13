package br.com.ati.service;


import br.com.ati.domain.SellerAccount;
import br.com.ati.dto.SellerAccountDto;
import br.com.ati.exception.BDException;
import br.com.ati.exception.NegocioException;
import br.com.ati.repository.SellerAccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class SellerAccountService {
    private final SellerAccountRepository sellerAccountRepository;

    private final ModelMapper modelMapper;

    public SellerAccountService(SellerAccountRepository sellerAccountRepository, ModelMapper modelMapper) {
        this.sellerAccountRepository = sellerAccountRepository;
        this.modelMapper = modelMapper;
    }

    public List<SellerAccountDto> findByName(String name, String message) throws NegocioException {
        try {
            List<SellerAccount> sellerAccount = sellerAccountRepository.findByName(name);

            // Transformar List<SellerAccount> em List<SellerAccountDto> e setar a mensagem
            return sellerAccount.stream()
                    .map(account -> {
                        SellerAccountDto dto = modelMapper.map(account, SellerAccountDto.class);
                        dto.setMessage(message); // Setar a mensagem em cada DTO
                        return dto;
                    })
                    .collect(Collectors.toList());

        } catch (Exception e) {
            throw new BDException(e.getMessage());
        }
    }


    public List<SellerAccountDto> findAll(String message){

        try {
            List<SellerAccount> sellerAccount = sellerAccountRepository.findAll();

            // Transformar List<SellerAccount> em List<SellerAccountDto> e setar a mensagem
            return sellerAccount.stream()
                    .map(account -> {
                        SellerAccountDto dto = modelMapper.map(account, SellerAccountDto.class);
                        dto.setMessage(message); // Setar a mensagem em cada DTO
                        return dto;
                    })
                    .collect(Collectors.toList());

        } catch (Exception e) {
            throw new BDException(e.getMessage());
        }

    }


}
