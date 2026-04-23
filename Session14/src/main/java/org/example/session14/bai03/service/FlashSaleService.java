package org.example.session14.bai03.service;


import jakarta.persistence.OptimisticLockException;
import org.example.session14.bai03.model.Order;
import org.example.session14.bai03.model.Product;
import org.example.session14.bai03.repository.OrderRepository;
import org.example.session14.bai03.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FlashSaleService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public FlashSaleService(ProductRepository productRepository,
                            OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public String buyNow(Long productId) {

        try {
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

            if (product.getStock() <= 0) {
                throw new RuntimeException("Hết hàng");
            }

            // Giảm kho
            product.setStock(product.getStock() - 1);

            // Tạo order
            Order order = new Order();
            order.setProductId(productId);
            order.setQuantity(1);

            // Save
            productRepository.save(product);
            orderRepository.save(order);

            return "Đặt hàng thành công";

        } catch (OptimisticLockException e) {
            throw new RuntimeException("Hệ thống đang bận, vui lòng thử lại sau");
        }
    }
}