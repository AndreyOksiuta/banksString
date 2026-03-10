package org.example.bankings.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.bankings.model.Currency;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RequestAccountForCustomer {
    private Currency currency;

}
