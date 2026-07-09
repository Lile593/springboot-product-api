package com.lile.demo;

import org.springframework.data.redis.core.RedisTemplate;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/product")
public class ProductController {
    //@PostConstruct
    /*public void init(){
        add(new Product(null,"手机",5999.0));
        add(new Product(null,"耳机",299.0));
        add(new Product(null,"键盘",899.0));
    }*/

    //private final Map<Long, Product> store = new ConcurrentHashMap<>();
    //private final AtomicLong idGen = new AtomicLong(1);
    private final ProductMapper productMapper;
    private final RedisTemplate<String,Object> redisTemplate;

    public ProductController(ProductMapper productMapper,RedisTemplate<String,Object> redisTemplate) {
        this.productMapper = productMapper;
        this.redisTemplate = redisTemplate;
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        //return store.get(id);
        String key = "product:"+id;
        Product product = (Product) redisTemplate.opsForValue().get(key);
        if(product != null){
            return product;
        }
        product = productMapper.findById(id);
        if(product != null){
            redisTemplate.opsForValue().set(key,product);// 缓存过期时间10秒
        }
        //return productMapper.findById(id);
        return product;
    }

    @GetMapping
    public java.util.List<Product> getAll(){
        return productMapper.findAll();
    }

    @PostMapping
    public Product add(@Valid @RequestBody Product product) {
        //product.setId(idGen.getAndIncrement());
        //store.put(product.getId(), product);
        productMapper.insert(product);
        String key = "product:"+product.getId();
        redisTemplate.opsForValue().set(key,product);
        return product;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        //store.remove(id);
        productMapper.delete(id);
        String key = "product:"+id;
        redisTemplate.delete(key);
        return "删除成功";
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,@Valid @RequestBody Product product) {
        //store.put(id, product);
        //productMapper.insert(product);
        product.setId(id);
        productMapper.update(product);
        String key = "product:"+id;
        redisTemplate.delete(key);
        redisTemplate.opsForValue().set(key,product);
        return product;
    }
}
