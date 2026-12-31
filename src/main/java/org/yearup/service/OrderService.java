package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Order;
import org.yearup.models.ShoppingCart;
import org.yearup.repository.OrderRepository;
import org.yearup.repository.UserRepository;

@Service
public class OrderService
{
    private final OrderRepository orderRepository;
    private final ShoppingCartService shoppingCartService;
    private final ProfileService profileService;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, ShoppingCartService shoppingCartService,
                        ProfileService profileService, UserRepository userRepository)
    {
        this.orderRepository = orderRepository;
        this.shoppingCartService = shoppingCartService;
        this.profileService = profileService;
        this.userRepository = userRepository;
    }

    @Transactional
    public Order checkout(int userId)
    {
        userRepository.lockById(userId);
        ShoppingCart cart = shoppingCartService.getByUserId(userId);
        if (cart.getItems().isEmpty())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cart is empty");

        Order order = new Order(profileService.getByUserId(userId));
        cart.getItems().values().forEach(order::addLineItem);
        Order saved = orderRepository.save(order);
        shoppingCartService.clear(userId);
        return saved;
    }
}
