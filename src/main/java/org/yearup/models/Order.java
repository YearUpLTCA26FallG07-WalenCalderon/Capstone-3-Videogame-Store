package org.yearup.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity(name = "StoreOrder")
@Table(name = "orders")
public class Order
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private int orderId;

    @Column(name = "user_id")
    private int userId;

    @Column(name = "date")
    private LocalDateTime date;

    @Column(name = "address")
    private String address;

    @Column(name = "city")
    private String city;

    @Column(name = "state")
    private String state;

    @Column(name = "zip")
    private String zip;

    @Column(name = "shipping_amount")
    private BigDecimal shippingAmount = BigDecimal.ZERO;

    @OneToMany(mappedBy = "order", cascade = CascadeType.PERSIST)
    private List<OrderLineItem> lineItems = new ArrayList<>();

    protected Order() {}

    public Order(Profile profile)
    {
        userId = profile.getUserId();
        date = LocalDateTime.now();
        address = profile.getAddress();
        city = profile.getCity();
        state = profile.getState();
        zip = profile.getZip();
    }

    public void addLineItem(ShoppingCartItem item)
    {
        lineItems.add(new OrderLineItem(this, item));
    }

    public List<OrderLineItem> getLineItems()
    {
        return lineItems;
    }

    public int getOrderId()
    {
        return orderId;
    }

    public int getUserId()
    {
        return userId;
    }

    public LocalDateTime getDate()
    {
        return date;
    }

    public String getAddress()
    {
        return address;
    }

    public String getCity()
    {
        return city;
    }

    public String getState()
    {
        return state;
    }

    public String getZip()
    {
        return zip;
    }

    public BigDecimal getShippingAmount()
    {
        return shippingAmount;
    }
}
