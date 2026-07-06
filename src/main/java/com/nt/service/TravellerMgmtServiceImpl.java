package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.Traveller;
import com.nt.repository.ItravellerRepository;
@Service
public class TravellerMgmtServiceImpl implements ItravellerMgmtService {
	@Autowired
	private ItravellerRepository travellerRepo;

	@Override
	public String registerTraveller(Traveller traveller) {
		// TODO Auto-generated method stub
		int idval = travellerRepo.save(traveller).getTid();
		
		return "Traveller is saved with the id value::"+idval;
	}

	@Override
	public List<Traveller> showAllTravellers() {
		// TODO Auto-generated method stub
		return travellerRepo.findAll().stream().sorted((t1,t2)->t1.getTid().compareTo(t2.getTid())).toList();
	}

	@Override
	public Traveller fetchTravellerById(int id) {
		// TODO Auto-generated method stub
		
		return travellerRepo.findById(id).orElseThrow(()->new IllegalArgumentException("invalid ID"));
	}

	@Override
	public String updateTraveller(Traveller traveller) {
		// TODO Auto-generated method stub
		Optional<Traveller> opt = travellerRepo.findById(traveller.getTid());
		if(opt.isPresent()) {
			travellerRepo.save(traveller);
			return traveller.getTid()+"Traveller is update";
		}
		return traveller.getTid()+"Traveller is not found";
	}

	@Override
	public List<Traveller> showTravellersByAge(int minAge) {
		// TODO Auto-generated method stub
		List<Traveller> list = travellerRepo.fetchTravellersByAge(20);
		return list;
	}

	@Override
	public String updateTravellerAddress(int tid, String newAddress) {
		// TODO Auto-generated method stub
		Optional<Traveller> opt = travellerRepo.findById(tid);
		if(opt.isPresent()) {
			Traveller traveller = opt.get();
			traveller.setTaddrs(newAddress);
			travellerRepo.save(traveller);
			return traveller.getTid()+"Traveller is update";
		}
		
		return tid+"traveller is not found";
	}

}
