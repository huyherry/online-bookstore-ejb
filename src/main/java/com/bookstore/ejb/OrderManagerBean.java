package com.bookstore.ejb;

import com.bookstore.entity.Book;
import com.bookstore.entity.Order;
import com.bookstore.entity.OrderItem;
import com.bookstore.entity.User;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;

@Stateless
public class OrderManagerBean {

    @PersistenceContext(unitName = "BookstorePU")
    private EntityManager em;

    public Order createOrder(User user, Map<Long, Integer> cartItems) {
        if (cartItems.isEmpty()) {
            throw new IllegalArgumentException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(new Date());
        order.setStatus("CREATED");
        order.setItems(new ArrayList<>());

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (Map.Entry<Long, Integer> entry : cartItems.entrySet()) {
            Book book = em.find(Book.class, entry.getKey());
            if (book != null && book.getStockQuantity() >= entry.getValue()) {
                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setBook(book);
                orderItem.setQuantity(entry.getValue());
                orderItem.setPrice(book.getPrice());

                order.getItems().add(orderItem);

                // Deduct stock
                book.setStockQuantity(book.getStockQuantity() - entry.getValue());
                em.merge(book);

                totalAmount = totalAmount.add(book.getPrice().multiply(BigDecimal.valueOf(entry.getValue())));
            } else {
                throw new IllegalStateException("Not enough stock for book: " + (book != null ? book.getTitle() : entry.getKey()));
            }
        }

        order.setTotalAmount(totalAmount);
        em.persist(order);

        return order;
    }
    
    public Order getOrder(Long orderId) {
        return em.find(Order.class, orderId);
    }
}
