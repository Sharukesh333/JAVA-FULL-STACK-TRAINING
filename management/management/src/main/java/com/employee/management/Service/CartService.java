package com.employee.management.Service;

import com.employee.management.Model.CartItem;
import com.employee.management.Model.Product;
import com.employee.management.Model.Student;
import com.employee.management.Repository.CartRepository;
import com.employee.management.Repository.ProductRepository;
import com.employee.management.Repository.StudentRepository;
import com.employee.management.dto.CartRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {
    private final ProductRepository productRepository;
    private final StudentRepository studentRepository;
    private final CartRepository cartRepository;

    public Boolean addCart(String studentId, CartRequest request) {
        Optional<Product> productopt = productRepository.findById(request.getProductId());
        if (productopt.isEmpty()) {
            return false;
        }
        Product product = productopt.get();
        if (product.getStockQuantity() < request.getStockQuantity()) {
            return false;
        }
        Optional<Student> studentopt = studentRepository.findById(Long.valueOf(studentId));
        if (studentopt.isEmpty()) {
            return false;
        }
        Student student = studentopt.get();
        CartItem existingCartItem = cartRepository.findByStudentAndProduct(student, product);
        if (existingCartItem != null) {
            //Update cart item
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getStockQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartRepository.save(existingCartItem);

        } else {
            //Create new cart item
            CartItem cartItem = new CartItem();
            cartItem.setStudent(student);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getStockQuantity());
            cartItem.setPrice(product.getPrice());
            cartRepository.save(cartItem);
        }
        return true;
    }

    @Transactional
    public boolean deleteItemFromCart(String studentId, Long productId) {
        Optional<Product> productOpt=productRepository.findById(productId);
        Optional<Student> studentOpt=studentRepository.findById(Long.valueOf(studentId));
        if(productOpt.isPresent() && studentOpt.isPresent()){
            cartRepository.deleteByStudentAndProduct(studentOpt.get(),productOpt.get());
            return true;
        }
        return false;
    }
    public List<CartItem> getAllCartItems(String studentId) {
        return studentRepository.findById(Long.valueOf(studentId))
                .map(cartRepository::findByStudent).orElseGet(List::of);
    }
}
