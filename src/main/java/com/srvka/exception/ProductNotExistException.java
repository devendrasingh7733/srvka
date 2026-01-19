package com.srvka.exception;

/**
 * Custom created class for using the product list is blank or not product exist by any given id
 */
public class ProductNotExistException extends Exception {

	public ProductNotExistException(String message) {
		super(message);
	}

}
