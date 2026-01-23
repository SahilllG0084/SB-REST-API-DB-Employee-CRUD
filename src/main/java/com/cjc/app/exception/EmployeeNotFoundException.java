package com.cjc.app.exception;

public class EmployeeNotFoundException extends RuntimeException
{
	public EmployeeNotFoundException(String msg) 
	{
		super(msg);
	}
}
