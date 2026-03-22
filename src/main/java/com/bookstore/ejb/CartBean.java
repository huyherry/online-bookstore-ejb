package com.bookstore.ejb;

import com.bookstore.entity.Book;

import javax.ejb.Stateful;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Stateful
@SessionScoped
public class CartBean implements Serializable {

    private Map<Long, Integer> items = new HashMap<>();

    public void addBook(Book book, int quantity) {
        Long bookId = book.getId();
        items.put(bookId, items.getOrDefault(bookId, 0) + quantity);
    }

    public void removeBook(Book book) {
        items.remove(book.getId());
    }

    public void updateQuantity(Book book, int quantity) {
        if (quantity <= 0) {
            removeBook(book);
        } else {
            items.put(book.getId(), quantity);
        }
    }

    public Map<Long, Integer> getItems() {
        return items;
    }

    public void clearCart() {
        items.clear();
    }
}
