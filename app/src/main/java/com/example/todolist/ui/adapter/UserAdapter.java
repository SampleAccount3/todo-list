package com.example.todolist.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.todolist.R;
import com.example.todolist.listener.OnUserActionClickListener;
import com.example.todolist.listener.OnUserDeleteClickListener;
import com.example.todolist.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private List<User> users = new ArrayList<>();
    private OnUserDeleteClickListener deleteClickListener;
    private OnUserActionClickListener actionClickListener;

    public UserAdapter(OnUserDeleteClickListener deleteClickListener, OnUserActionClickListener actionClickListener) {
        this.deleteClickListener = deleteClickListener;
        this.actionClickListener = actionClickListener;
    }

    public void setUsers(List<User> userList) {
        this.users = userList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.user_recycler_view, parent, false);
        return new UserViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = users.get(position);
        holder.tvUserName.setText((position + 1) + ". " + user.getName());

        holder.btnDeleteUser.setOnClickListener(v -> {
            deleteClickListener.onDeleteClick(user);
        });
        holder.btnEditUser.setOnClickListener(v -> {
            actionClickListener.onShowLayout(user);
        });
    }

    @Override
    public int getItemCount() {
        return users.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {

        TextView tvUserName;
        Button btnDeleteUser;
        Button btnEditUser;

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvUserName = itemView.findViewById(R.id.tv_user_name);
            btnDeleteUser = itemView.findViewById(R.id.btn_delete_user);
            btnEditUser = itemView.findViewById(R.id.btn_edit_user);
        }
    }
}
