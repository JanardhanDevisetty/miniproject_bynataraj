package com.nt.service;

import java.util.List;

import com.nt.entity.Traveller;

public interface ItravellerMgmtService {
	public String registerTraveller(Traveller traveller);
	public List<Traveller> showAllTravellers();
	public Traveller fetchTravellerById(int id);
	public String updateTraveller(Traveller traveller);
	public List<Traveller> showTravellersByAge(int minAge);
	public String updateTravellerAddress(int tid,String newAddress);

}
