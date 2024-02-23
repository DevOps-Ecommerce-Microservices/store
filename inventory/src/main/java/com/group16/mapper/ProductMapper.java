package com.group16.mapper;

import com.group16.model.Product;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductMapper {
    @Select("SELECT * FROM product")
    List<Product> findAll();


    @Insert("INSERT INTO product (name, quantity) VALUES (#{name}, #{quantity})")
    void insertProduct(Product product);

    void updateProduct(Product product);

    void deleteProduct(Long id);

    List<Product> searchProducts(@Param("name") String name, @Param("minQuantity") Integer minQuantity);
}
