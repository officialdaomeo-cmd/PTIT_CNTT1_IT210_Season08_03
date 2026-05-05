package com.ptithcm.dto;

import com.ptithcm.annotation.MultipleOfTenThousand;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class CustomerDto {  @NotNull(message = "Số tiền rút không được để trống")
@Min(value = 50000, message = "Số tiền rút phải >= 50.000 VNĐ")
@MultipleOfTenThousand
private Long withdrawAmount;
    public Long getWithdrawAmount() { return withdrawAmount; }
    public void setWithdrawAmount(Long withdrawAmount) { this.withdrawAmount = withdrawAmount; }
}
