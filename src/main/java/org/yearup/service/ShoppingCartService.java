package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.CartItem;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import org.yearup.repository.UserRepository;

@Service
public class ShoppingCartService
{
    // a shopping cart is built from cart rows plus a product lookup for each row
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;
    private final UserRepository userRepository;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository, ProductService productService,
                               UserRepository userRepository)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
        this.userRepository = userRepository;
    }

    public ShoppingCart getByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();
        for (CartItem row : shoppingCartRepository.findByUserId(userId))
        {
            ShoppingCartItem item = new ShoppingCartItem();
            item.setProduct(productService.getById(row.getProductId()));
            item.setQuantity(row.getQuantity());
            cart.add(item);
        }
        return cart;
    }

    @Transactional
    public ShoppingCart addProduct(int userId, int productId)
    {
        userRepository.lockById(userId);
        if (productService.getById(productId) == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");

        CartItem item = shoppingCartRepository.findByUserIdAndProductId(userId, productId);
        if (item == null)
        {
            item = new CartItem();
            item.setUserId(userId);
            item.setProductId(productId);
        }
        else
        {
            item.setQuantity(item.getQuantity() + 1);
        }
        shoppingCartRepository.save(item);
        return getByUserId(userId);
    }

    @Transactional
    public ShoppingCart updateQuantity(int userId, int productId, int quantity)
    {
        if (quantity < 1)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity must be at least 1");

        userRepository.lockById(userId);
        CartItem item = shoppingCartRepository.findByUserIdAndProductId(userId, productId);
        if (item == null)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product is not in the cart");

        item.setQuantity(quantity);
        return getByUserId(userId);
    }

    @Transactional
    public ShoppingCart clear(int userId)
    {
        userRepository.lockById(userId);
        shoppingCartRepository.deleteByUserId(userId);
        return new ShoppingCart();
    }
}
