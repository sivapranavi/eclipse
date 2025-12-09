package com.wipro.ofs.service;

import java.util.ArrayList;
import com.wipro.ofs.entity.*;
import com.wipro.ofs.util.*;


public class FoodOrderService {
	private ArrayList<User> users;
	private ArrayList<MenuItem> menu;
	private ArrayList<Order> orders;
	public FoodOrderService(ArrayList<User> users, ArrayList<MenuItem> menu, ArrayList<Order> orders) {
		super();
		this.users = users;
		this.menu = menu;
		this.orders = orders;
	}
	public boolean validateUser(String userId) throws InvalidUserException
	{
		for(User u:users)
		{
			if(u.getUserId().equals(userId))
			{
				 return true;
			}
		}
		throw new InvalidUserException();
		
	}
	public MenuItem findMenuItem(String itemId) throws ItemNotFoundException
	{
		for(MenuItem m:menu)
		{
			if(m.getItemId().equals(itemId))
			{
				 return m;
			}
		}
		throw new ItemNotFoundException();
	}
	public void checkStock(String itemId, int quantity) throws OutOfStockException,ItemNotFoundException
	{
		MenuItem item = findMenuItem(itemId);  
		if(quantity>item.getStock()) {
			throw new OutOfStockException();		}
	}
	public Order placeOrder(String userId, ArrayList<CartItem> cart)
	        throws OrderOperationException, InvalidUserException,
	               ItemNotFoundException, OutOfStockException {
	    if (cart == null || cart.size() == 0) {
	        throw new OrderOperationException();
	    }

	    validateUser(userId);
	    for (CartItem c : cart) {
	        if (c.getQuantity() <= 0) {
	            throw new OrderOperationException();
	        }
	        checkStock(c.getItemId(), c.getQuantity());
	    }

	    double totalAmount = calculateTotal(cart);
	    String orderId = "ORD" + (orders.size() + 1);
	    Order order = new Order(orderId, userId, cart, totalAmount);
	    orders.add(order);
	    return order;
	}
	private double calculateTotal(ArrayList<CartItem> cart) throws ItemNotFoundException {
 double total = 0;
 for (CartItem c : cart) {
	 MenuItem item = findMenuItem(c.getItemId());

		   total = total + (item.getPrice() * c.getQuantity());
		    }

		    return total;
		}

	
	public void cancelOrder(String orderId) throws OrderNotFoundException,ItemNotFoundException
	{
		Order order = null;
	
		for (Order o : orders) {
            if (o.getOrderId().equals(orderId)) {
                order = o;
                break;
            }
        }
		if(order== null)
		{
			throw new OrderNotFoundException();
		}
		 for (CartItem c : order.getItems()) {
		        MenuItem item = findMenuItem(c.getItemId());
		        item.setStock(item.getStock() + c.getQuantity());
		    }

		 orders.remove(order);

	}
	public void printUserOrders(String userId)
	{
		for (Order o : orders) {
            if (o.getUserId().equals(userId)) {
                System.out.println("Order ID: " + o.getOrderId());
                System.out.println("Total Amount: " + o.getTotalAmount());
            }
        }
	}

	
	
	
}