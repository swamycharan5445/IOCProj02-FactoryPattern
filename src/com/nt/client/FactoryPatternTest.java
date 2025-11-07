package com.nt.client;

import com.nt.bike.Bike;
import com.nt.factory.BikeFactory;

public class FactoryPatternTest 
{
	public static void main(String[] args) 
	{
		Bike bike1=BikeFactory.getBike("standard");
		bike1.start();
		bike1.drive();
		bike1.stop();
		bike1.park();
		System.out.println("_________________________");
		Bike bike2=BikeFactory.getBike("sports");
		bike2.start();
		bike2.drive();
		bike2.stop();
		bike2.park();
		System.out.println("___________________________");
		Bike bike3=BikeFactory.getBike("electric");
		bike3.start();
		bike3.drive();
		bike3.stop();
		bike3.park();
	}
}
