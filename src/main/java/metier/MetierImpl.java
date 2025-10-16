package metier;
import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component("metier") 
public class MetierImpl implements IMetier {

	 @Autowired
//	 @Qualifier("dao2")
	 private IDao dao;
	 
	@Override
	public double calcul() {
		// TODO Auto-generated method stub
		return dao.getValue() * 2;
	}
	
	public void setDao(IDao dao) {
		this.dao = dao;
	}
	
	@PostConstruct
	private void init() {
	  System.out.println("[TRACE] DAO injecté = " + dao.getClass().getSimpleName());
	}

}
