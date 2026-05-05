package com.ptithcm.controller;

import com.ptithcm.dto.CustomerDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(@Valid @RequestBody CustomerDto requestDto) {
        return ResponseEntity.ok("Rút tiền thành công: " + requestDto.getWithdrawAmount());
    }
}