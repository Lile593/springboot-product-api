package com.lile.demo;

import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/product")
public class ProductController {
    @PostConstruct
    public void init(){
        add(new Product(null,"手机",5999.0));
        add(new Product(null,"耳机",299.0));
        add(new Product(null,"键盘",899.0));
    }

    //private final Map<Long, Product> store = new ConcurrentHashMap<>();
    //private final AtomicLong idGen = new AtomicLong(1);
    private final ProductMapper productMapper;

    public ProductController(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        //return store.get(id);
        return productMapper.findById(id);
    }

    @PostMapping
    public Product add(@Valid @RequestBody Product product) {
        //product.setId(idGen.getAndIncrement());
        //store.put(product.getId(), product);
        productMapper.insert(product);
        return product;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        //store.remove(id);
        productMapper.delete(id);
        return "删除成功";
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,@Valid @RequestBody Product product) {
        //store.put(id, product);
        productMapper.insert(product);
        product.setId(id);
        return product;
    }
}
