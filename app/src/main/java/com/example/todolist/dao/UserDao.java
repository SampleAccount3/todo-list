package com.example.todolist.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.todolist.model.User;

import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insert(User user);

    @Query("SELECT * FROM users")
    LiveData<List<User>> getAllUsers();

    @Query("DELETE FROM users")
    void deleteAll();

    @Query("DELETE FROM users WHERE id = :userId")
    void deleteUser(int userId);

    @Query("UPDATE users SET name = :name WHERE id = :userId")
    void updateUser(int userId, String name);
}
