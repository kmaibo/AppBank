package org.ted.appbank.controller.bankOperation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.ted.appbank.service.bankOperation.WithdrawService;


import java.math.BigDecimal;

@RestController
@RequestMapping("/withdraw")
public class WithdrawController {

    private final WithdrawService withdrawService;

    public WithdrawController(WithdrawService withdrawService) {
        this.withdrawService = withdrawService;
    }

    @PatchMapping("/{id}")
    public ResponseEntity withdraw(@PathVariable long id, @RequestParam BigDecimal amount) {
        withdrawService.withdraw(id, amount);
        return ResponseEntity.ok().build();
    }
}
