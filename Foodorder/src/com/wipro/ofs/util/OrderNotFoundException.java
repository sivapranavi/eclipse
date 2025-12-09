package com.wipro.ofs.util;

public class OrderNotFoundException extends Exception{
	public String toString() {
		return "OrderId that does not exist";
	}

}
