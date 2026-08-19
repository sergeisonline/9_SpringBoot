package springbootapplication.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import springbootapplication.model.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDAOImpl implements UserDAO {


    @PersistenceContext
    private EntityManager entityManager;



    @Override
    public List<User> findAll(){

        return entityManager
                .createQuery(
                        "from User",
                        User.class
                )
                .getResultList();
    }



    @Override
    public void save(User user){

        entityManager.persist(user);
    }



    @Override
    public User findById(Long id){

        return entityManager.find(User.class,id);
    }



    @Override
    public void update(User user){

        entityManager.merge(user);
    }



    @Override
    public void delete(Long id){

        User user = findById(id);

        entityManager.remove(user);
    }
}