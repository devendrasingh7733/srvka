package com.srvka.dto;

import org.springframework.http.HttpStatus;

public class ResponseWrapper<T> {

	private HttpStatus status;
	private String message;
	private T obj;
	
	public ResponseWrapper(HttpStatus status, String message, T obj) {
		super();
		this.status = status;
		this.message = message;
		this.obj = obj;
	}

	public HttpStatus getStatus() {
		return status;
	}

	public void setStatus(HttpStatus status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}

	
	@Override
	public String toString() {
		return "ResponseWrapper [status=" + status + ", message=" + message + ", obj=" + obj + "]";
	}

}
