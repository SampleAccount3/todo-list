package com.example.todolist.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.todolist.R;
import com.example.todolist.model.User;
import com.example.todolist.ui.adapter.UserAdapter;
import com.example.todolist.viewmodel.UserViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.rv_users);
        FloatingActionButton btnAddUser = findViewById(R.id.btn_add_user);

        UserViewModel viewModel = new ViewModelProvider(this).get(UserViewModel.class);

        UserAdapter adapter = new UserAdapter(
                deleteUser -> {
                    initSnackbar(deleteUser, viewModel);
                },
                editUser -> {
                    showUserDialog(editUser, viewModel);
                }
        );

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        viewModel.getAllUsers().observe(this, users -> {
            for (User user : users) {
                System.out.println(user.getName());
            }
            adapter.setUsers(users);
        });

        btnAddUser.setOnClickListener(v -> {
            viewModel.insertUser("New User");
        });
    }

    private void initSnackbar(User user, UserViewModel viewModel) {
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

    private void showUserDialog(User user, UserViewModel viewModel) {
        // 1. Create the builder
        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(this);

        // 2. Inflate the custom layout
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_box_primary, null);

        // 3. Set the custom layout to the builder
        builder.setView(dialogView);
        builder.setCancelable(false);

        // 4. Create the dialog
        AlertDialog dialog = builder.create();

        // 5. Access header and body includes
        LinearLayout headerInclude = dialogView.findViewById(R.id.layout_dialog_box_header_primary);
        ImageView icClose = headerInclude.findViewById(R.id.iv_close);

        LinearLayout bodyInclude = dialogView.findViewById(R.id.layout_box_body_primary);

        EditText etEditParagraph = bodyInclude.findViewById(R.id.et_paragraph);
        Button btnSave = bodyInclude.findViewById(R.id.dialog_btn_save);
        Button btnCancel = bodyInclude.findViewById(R.id.dialog_btn_cancel);

        // 6. Attach button functionality
        icClose.setOnClickListener(v -> dialog.dismiss());

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        btnSave.setOnClickListener(v -> {
            // Example: call your ViewModel to save or update the user
            viewModel.updateUser(user.getId(), etEditParagraph.getText().toString()); // or insertUser, deleteUser, etc.

            // Close the dialog
            dialog.dismiss();
        });

        // 7. Show the dialog
        dialog.show();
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