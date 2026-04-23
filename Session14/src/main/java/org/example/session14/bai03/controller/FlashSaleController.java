package org.example.session14.bai03.controller;



import org.example.session14.bai03.service.FlashSaleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flash-sale")
public class FlashSaleController {

    private final FlashSaleService service;

    public FlashSaleController(FlashSaleService service) {
        this.service = service;
    }

    @PostMapping("/buy/{productId}")
    public String buy(@PathVariable Long productId) {
        return service.buyNow(productId);
    }
}