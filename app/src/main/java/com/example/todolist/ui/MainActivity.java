package com.example.todolist.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.todolist.R;
import com.example.todolist.model.User;
import com.example.todolist.ui.adapter.UserAdapter;
import com.example.todolist.viewmodel.UserViewModel;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        UserViewModel viewModel =
                new ViewModelProvider(this).get(UserViewModel.class);

        RecyclerView recyclerView = findViewById(R.id.rv_users);
        UserAdapter adapter = new UserAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        viewModel.insertUser("Melanio");
        viewModel.getAllUsers().observe(this, users -> {
            for (User user : users) {
                System.out.println(user.getName());
            }
            adapter.setUsers(users);
        });

        Button btnTheme = findViewById(R.id.btn_theme);
        btnTheme.setOnClickListener( v->{
            onClickTheme();
        });

    }

    private void onClickTheme() {
        int currentMode = AppCompatDelegate.getDefaultNightMode();

        String toastMessage = currentMode == 1 ?  "Dark" : "Light";

        Toast.makeText(this, toastMessage + " Mode", Toast.LENGTH_SHORT).show();

        if (currentMode == AppCompatDelegate.MODE_NIGHT_YES) {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
            );
        } else {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
            );
        }
    }
}