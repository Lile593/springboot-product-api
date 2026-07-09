package com.lile.demo;


import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ProductMapper {

    @Select("select * from product where id = #{id}")
    Product findById(Long id);

    @Select("select * from product")
    List<Product> findAll();

    @Insert("insert into product (name,price) values (#{name},#{price})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Product product);

    @Delete("delete from product where id = #{id}")
    void delete(Long id);

    @Update("update product set name = #{name}, price = #{price} where id = #{id}")
    void update(Product product);
}
