package org.yearup.models;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_line_items")
public class OrderLineItem
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_line_item_id")
    private int orderLineItemId;

    @Column(name = "product_id")
    private int productId;

    @Column(name = "sales_price")
    private BigDecimal salesPrice;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "discount")
    private BigDecimal discount;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id")
    private Order order;

    protected OrderLineItem() {}

    public OrderLineItem(Order order, ShoppingCartItem item)
    {
        this.order = order;
        productId = item.getProductId();
        salesPrice = item.getProduct().getPrice();
        quantity = item.getQuantity();
        discount = item.getDiscountPercent();
    }

    public int getOrderId()
    {
        return order.getOrderId();
    }

    public int getOrderLineItemId()
    {
        return orderLineItemId;
    }

    public int getProductId()
    {
        return productId;
    }

    public BigDecimal getSalesPrice()
    {
        return salesPrice;
    }

    public int getQuantity()
    {
        return quantity;
    }

    public BigDecimal getDiscount()
    {
        return discount;
    }
}
