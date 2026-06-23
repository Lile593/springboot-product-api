package com.lile.demo;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/product")
public class ProductController {
    private final Map<Long, Product> store = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return store.get(id);
    }

    @PostMapping
    public Product add(@RequestBody Product product) {
        product.setId(idGen.getAndIncrement());
        store.put(product.getId(), product);
        return product;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        store.remove(id);
        return "删除成功";
    }
}
