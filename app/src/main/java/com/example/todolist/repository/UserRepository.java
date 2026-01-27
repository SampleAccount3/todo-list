package com.example.todolist.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.example.todolist.dao.UserDao;
import com.example.todolist.database.AppDatabase;
import com.example.todolist.model.User;
import java.util.List;

public class UserRepository {

    private UserDao userDao;
    private LiveData<List<User>> allUsers;

    public UserRepository(Context context) {
        AppDatabase db = AppDatabase.getDatabase(context);

        userDao = db.userDao();
        allUsers = userDao.getAllUsers();
    }

    public void insert(User user) {
        new Thread(() -> userDao.insert(user)).start(); // Room does not allow DB on main thread
    }

    public LiveData<List<User>> getAllUsers() {
        return allUsers;
    }

    public void updateUser(int id, String updatedValue){
        new Thread(() -> userDao.updateUser(id, updatedValue)).start();
    }

    public void deleteUser(int id) {
        new Thread(() -> userDao.deleteUser(id)).start();
    }

}
