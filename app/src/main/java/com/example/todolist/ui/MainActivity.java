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
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        UserViewModel viewModel =
                new ViewModelProvider(this).get(UserViewModel.class);

//        AppCompatDelegate.setDefaultNightMode(
//                AppCompatDelegate.MODE_NIGHT_YES
//        );

        RecyclerView recyclerView = findViewById(R.id.rv_users);
        UserAdapter adapter = new UserAdapter(
                user -> {
                    viewModel.deleteUser(user.getId());

                    Snackbar snackbar = Snackbar.make(
                            findViewById(android.R.id.content),
                            "User deleted",
                            Snackbar.LENGTH_LONG
                    );

                    snackbar.setAction("UNDO", v -> viewModel.insertUser(user.getName()));
                    snackbar.setActionTextColor(getColor(R.color.primary));
                    snackbar.setBackgroundTint(getColor(R.color.secondary));
                    snackbar.setTextColor(getColor(R.color.background));

                    snackbar.show();
                }
        );

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

//        viewModel.insertUser("Melanio");
        viewModel.getAllUsers().observe(this, users -> {
            for (User user : users) {
                System.out.println(user.getName());
            }
            adapter.setUsers(users);
        });

//        Button btnTheme = findViewById(R.id.btn_theme);
        FloatingActionButton btnAddUser = findViewById(R.id.btn_add_user);

        int currentMode = AppCompatDelegate.getDefaultNightMode();

        MaterialSwitch switchTheme = findViewById(R.id.switch_theme);

        switchTheme.setChecked(currentMode == AppCompatDelegate.MODE_NIGHT_YES);

        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES
                );
                Toast.makeText(this, "Dark Mode", Toast.LENGTH_SHORT).show();
            } else {
                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO
                );
                Toast.makeText(this, "Light Mode", Toast.LENGTH_SHORT).show();
            }
        });


//        btnTheme.setOnClickListener(v -> {
//            onClickTheme();
//        });
        btnAddUser.setOnClickListener(v -> {
            viewModel.insertUser("New User");
        });
    }

    private void onClickTheme() {
        int currentMode = AppCompatDelegate.getDefaultNightMode();

        String toastMessage = currentMode == 1 ? "Dark" : "Light";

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