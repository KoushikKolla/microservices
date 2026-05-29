package org.microservices.productservice.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PriceUpdateRequest {
    private double price;

    public PriceUpdateRequest() {
    }

}
