package com.example.todolist.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.todolist.model.User;
import com.example.todolist.repository.UserRepository;
import java.util.List;
import io.reactivex.rxjava3.annotations.NonNull;

public class UserViewModel extends AndroidViewModel {
    private final UserRepository repository;
    private LiveData<List<User>> allUsers;

    public UserViewModel(@NonNull Application application) {
        super(application);
        repository = new UserRepository(application);
        allUsers = repository.getAllUsers();
    }

    public void insertUser(String name) {
        repository.insert(new User(name));
    }

    public LiveData<List<User>> getAllUsers() {
        return allUsers;
    }

    public void deleteUser(int id) {
        repository.deleteUser(id);
    }

//    public LiveData<User> getUser() {
//        return repository.getUser();
//    }
//
    public void updateUser(int id, String name) {
        repository.updateUser(id,name);
    }
}
