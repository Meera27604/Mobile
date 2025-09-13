package com.Mobile.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SizeNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.Mobile.Entity.MobileEntity;
import com.Mobile.Service.MobileService;

@RestController
@RequestMapping(value="/mob/api")

public class MobileController {
	@Autowired
	MobileService ms;
	@PostMapping(value="/postvalue")
	public String postAll(@RequestBody List<MobileEntity> a)
	{
		return ms.postAll(a);
	}


		@GetMapping(value="/getvalue")
		public List<MobileEntity> getAll()
		{
			return ms.getAll();
		}

		@GetMapping(value="/getname/{a}")
		public MobileEntity getId(@PathVariable Integer a)
		{
			return ms.getId(a);
		}
  
		@PutMapping(value ="/getId/{a}")
		public String putvalue(@RequestBody MobileEntity m , @PathVariable Integer a)
		{
			return ms.putvalue(m,a);
		}
		@PatchMapping(value ="/getwordk/{a}")
		public String patchvalue(@RequestBody MobileEntity m , @PathVariable Integer a)
		{
			return ms.patchvalue(m,a);
		}
		@DeleteMapping(value="getDelete/{a}")
		public String deletevalue( @PathVariable Integer a)
		{
			return ms.deletevalue(a);
		}
		@GetMapping (value="/getMax")
		public MobileEntity getMax() {
			return ms.getMax();
		}
		@GetMapping(value="/getSort")
		public List<MobileEntity> getSort() {
			return ms.getSorted();
		}
		@GetMapping(value = "/getMain")
		public Integer getMain() {
			return ms.getMain();
		}
		@GetMapping(value="/getName/{a}")
		public List<MobileEntity> getExcept(@PathVariable String a) throws  NameNotFoundException {
			return ms.getExcept(a);
		}
		@GetMapping(value = "getBook/{a}")
		public List<MobileEntity> getValue(@PathVariable Integer a) throws NameNotFoundException {
			return ms.getValue(a);
		}
		@GetMapping(value="getExtend/{a}")
		public List<MobileEntity> getPoint(@PathVariable String a ) throws NameNotFoundException {
			return ms.getPoint(a);
		}
		@GetMapping(value="getNote/{a}")
		public List<MobileEntity> getSystem(@PathVariable Float a) throws SizeNotFoundException {
			return ms.getSystem(a);
		}
}
		
 
		
		




			
	
			
		
			
			
		
			
	
			
		
		
		
		
		
		

		
		
		