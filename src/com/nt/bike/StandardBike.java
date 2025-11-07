package com.nt.bike;

public class StandardBike implements Bike
{

	@Override
	public void start() 
	{
		System.out.println("StandardBike(Honda-Shine)::Bike Started");
	}

	@Override
	public void drive() 
	{
		System.out.println("StandardBike(Honda-Shine)::Bike is driving");
	}

	@Override
	public void stop() 
	{
		System.out.println("StandardBike(Honda-Shine)::Bike is Stoped");
	}

	@Override
	public void park() 
	{	
		System.out.println("StandardBike(Honda-Shine)::Bike is Parked");
	}
}
