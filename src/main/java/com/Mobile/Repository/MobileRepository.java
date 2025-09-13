package com.Mobile.Repository;

import java.util.List;
 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Mobile.Entity.MobileEntity;

public interface MobileRepository extends JpaRepository<MobileEntity,Integer> {
	@Query(value = "select max(price)from mobiletable",nativeQuery = true)
	public Integer getMain();
	
	@Query (value = "select e from MobileEntity e Where e.brand=?1")
	public List<MobileEntity> getExcept(String a);
	
	@Query(value = "select e from MobileEntity e Where e.price = ?1")
	public List<MobileEntity> getValue(Integer a);
	
	@Query(value = "select e from MobileEntity e Where e.color =?1 ")
	public List<MobileEntity> getPoint(String a);
	
	@Query(value ="select e from MobileEntity e Where e.size =?1")
	public List<MobileEntity> getSystem(Float a);
	
}


	



