package com.codegnan.dao;

import java.util.ArrayList;
import java.util.List;

import com.codegnan.exception.RestaurantNotFoundException;
import com.codegnan.model.Restaurant;

public class RestaurantDaoImpl implements RestaurantDao {
	List<Restaurant>Restaurantlist=new ArrayList<>();

	@Override
	public void save(Restaurant restaurant) {
		Restaurantlist.add(restaurant); 
		System.out.println(Restaurantlist);
	}

	@Override
	public List<Restaurant> findAll() {
		return Restaurantlist;
	}

	@Override
	public Restaurant findById(String id) throws RestaurantNotFoundException {
		for(Restaurant e:Restaurantlist) {
			if(e.getReservationId()==id) {
				return e;
			}
		}
		throw new RestaurantNotFoundException("Restaurant with Id : "+id + "Not Found");
		
	}	

	@Override
	public Restaurant update(Restaurant restaurant) throws RestaurantNotFoundException {
		for(int i=0;i<Restaurantlist.size();i++) {
			try {
				if(Restaurantlist.get(i).getReservationId()==restaurant.getReservationId()) {
					Restaurantlist.set(i, restaurant);
					return  restaurant ;
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		throw new RestaurantNotFoundException("Restaurant with Id: " +restaurant.getReservationId()+
		"Not Found cannot update");
	}

	@Override
	public void deleteById(String id) throws RestaurantNotFoundException {
		boolean found = false;
		for (int i = 0; i < Restaurantlist.size(); i++) {
			if (Restaurantlist.get(i).getReservationId() == id) {
				Restaurantlist.remove(i);
				found = true;
				break;
			}
		}
		if (!found) {
			throw new RestaurantNotFoundException("Restaurant with id"
					+id+ "not found cannot update");
		}
		

	}



}
