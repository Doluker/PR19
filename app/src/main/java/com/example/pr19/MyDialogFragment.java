package com.example.pr19;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class MyDialogFragment extends DialogFragment {
    public static MyDialogFragment newInstance(String message) {
        MyDialogFragment fragment = new MyDialogFragment();
        Bundle args = new Bundle();
        args.putString("msg", message);
        fragment.setArguments(args);
        return fragment;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        String message = getArguments() != null ? getArguments().getString("msg") : "Нет данных";

        AlertDialog.Builder builder = new AlertDialog.Builder(requireActivity());
        builder.setTitle("Задание 3")
                .setMessage("Получено: " + message + "\nВернуть ответ в Activity?")
                .setPositiveButton("Да", (dialog, id) -> {
                    ((MainActivity) requireActivity()).onDialogResult("Пользователь нажал ДА");
                })
                .setNegativeButton("Отмена", null);

        return builder.create();
    }
}