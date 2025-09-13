package com.Mobile.dao;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import com.Mobile.Entity.MobileEntity;
import com.Mobile.Repository.MobileRepository;

@Repository

public class MobileDao {
	@Autowired
	MobileRepository mr;
	public String postAll(List<MobileEntity> a) {
		mr.saveAll(a);
		return "Saved SuceessFully";
	}

		public List<MobileEntity> getAll() {
			return mr.findAll();
			
		}
		public MobileEntity getId(@PathVariable Integer a)
		{
			return mr.findById(a).orElse(null);
		}
		public String putvalue(MobileEntity m, Integer a) {

		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		x.setPrice(m.getPrice());
		x.setSize(m.getSize());
		x.setColor(m.getColor());
		mr.save(x);
		return "Updated Sucessfully";
		}
		public String patchvalue(MobileEntity m, Integer a) {
		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		mr.save(x);
		return"Patched Successfully";
		}
		public String deletevalue(Integer a) {
		MobileEntity x = mr.findById(a).get();

		mr.deleteById(a);
		return"Deleted successfully";
		}
		public Integer getMain() {
			return mr.getMain();
		}
		public List<MobileEntity> getExcept(String a) {
			return mr.getExcept(a);
		}
		public List<MobileEntity> getValue(Integer a) {
			return mr.getValue(a);
		}
		public List<MobileEntity> getPoint(String a) {
			return mr.getPoint(a);
		}
		public List<MobileEntity> getSystem(Float a)
		{
			return mr.getSystem(a);
		}
}