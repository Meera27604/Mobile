package com.Mobile.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.SizeNotFoundException;
import com.GlobalExceptionHandler.NameNotFoundException;
import com.Mobile.Entity.MobileEntity;
import com.Mobile.dao.MobileDao;

@Service

public class MobileService {
	@Autowired
	MobileDao md;
	public String postAll(List<MobileEntity> a)
		{
			return md.postAll(a);
		}
	
		public List<MobileEntity> getAll()
			{
				return md.getAll();
			}
		public MobileEntity getId( Integer a)
		{
			return md.getId(a);
		}
		public String putvalue(MobileEntity m,Integer a)
		{
			return md.putvalue(m,a);
		}
		public String patchvalue(MobileEntity m,Integer a)
		{
			return md.patchvalue(m,a);
		}
		public String deletevalue( Integer a)
		{
			return md.deletevalue(a);
		}
		public MobileEntity getMax() {
			List<MobileEntity> x = md.getAll();
			return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
		}
		public List<MobileEntity> getSorted() {
			List<MobileEntity> x = md.getAll();
			return x.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
			
			}
		public Integer getMain() {
			return md.getMain() ;
			}
		public List<MobileEntity> getExcept(String a) throws NameNotFoundException {
			List<MobileEntity> x = md.getExcept(a);
			if(x.isEmpty()) {
				throw  new NameNotFoundException("Not Found");
			}
			else
			{
				return md.getExcept(a);
			}
		}
		public List<MobileEntity> getValue(Integer a) throws NameNotFoundException {
			List<MobileEntity> x = md.getValue(a);
			if(x.isEmpty()) {
				throw new NameNotFoundException("Not Found");
			}
			else
			{
				return md.getValue(a);
			}
		}
		public List<MobileEntity> getPoint(String a) throws NameNotFoundException {
			List<MobileEntity> x = md.getPoint(a);
			if(x.isEmpty()) {
				throw new NameNotFoundException("Not Found");
			}
			else {
				return md.getPoint(a);
			}
		}
		public List<MobileEntity>  getSystem(Float a) throws SizeNotFoundException {
			List<MobileEntity> x= md.getSystem(a);
			if(x.isEmpty()) {
				throw new SizeNotFoundException("Not Found");
			}
			else
			{
				return md.getSystem(a);
			}
		}
}
		
			
			
			

		



		
		




		