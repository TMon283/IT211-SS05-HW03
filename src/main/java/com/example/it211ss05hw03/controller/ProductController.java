package com.example.it211ss05hw03.controller;

import com.example.it211ss05hw03.model.dto.response.ApiDataResponse;
import com.example.it211ss05hw03.model.entity.Product;
import com.example.it211ss05hw03.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Product>>> getAllProducts() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy danh sách sản phẩm thành công",
                productService.getProducts(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiDataResponse<Product>> getProductById(@PathVariable Long id) {
        if (productService.getProductById(id) == null) {
            return new ResponseEntity(new ApiDataResponse<>(
                    false,
                    "Lấy sản phẩm có id = "+id+" thất bại",
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lấy sản phẩm có id = "+id+" thành công",
                productService.getProductById(id),
                HttpStatus.OK
        ),HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Product>> addProduct(@RequestBody Product product) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm sản phẩm thành công",
                productService.addProduct(product),
                HttpStatus.CREATED
        ),HttpStatus.CREATED);
    }
}
