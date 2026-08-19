package springbootapplication.service;

import springbootapplication.dao.UserDAO;
import springbootapplication.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional
public class UserServiceImpl implements UserService {


    private final UserDAO userDAO;


    @Autowired
    public UserServiceImpl(UserDAO userDAO){
        this.userDAO = userDAO;
    }


    public List<User> findAll(){
        return userDAO.findAll();
    }


    public void save(User user){
        userDAO.save(user);
    }


    public User findById(Long id){
        return userDAO.findById(id);
    }


    public void update(User user){
        userDAO.update(user);
    }


    public void delete(Long id){
        userDAO.delete(id);
    }
}