package in.akhitech.Repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import in.akhitech.entity.UserInfo;

public interface UserRepository extends CrudRepository<UserInfo, Integer>{
	
	public List<UserInfo> findByName(String name);

}
