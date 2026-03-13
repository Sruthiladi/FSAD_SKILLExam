package com.klef.fsad.exam;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/app")
public class RestaurantController {
	@Autowired
	RestaurantService service;
	
	@PostMapping("/restaurant")
	public Restaurant addRestaurant(@RequestBody Restaurant r) {
		return service.addRestaurant(r);
	}
	
	@GetMapping("/restaurant")
	public List<Restaurant> getRestaurant(){
		return service.getRestaurant();
	}
	

}
