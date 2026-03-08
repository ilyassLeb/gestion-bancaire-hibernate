package isga.ma.demoHibG2.dao;

import java.util.List;

public interface IDao<T> {
    
    // Create
    boolean create(T obj);
    
    // Read
    T findById(int id);
    List<T> findAll();
    
    // Update
    boolean update(T obj);
    
    // Delete
    boolean delete(T obj);
    boolean deleteById(int id);
    
}
