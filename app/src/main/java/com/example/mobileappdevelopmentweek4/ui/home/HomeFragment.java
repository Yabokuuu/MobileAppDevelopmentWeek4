package com.example.mobileappdevelopmentweek4.ui.home;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.mobileappdevelopmentweek4.R;

public class HomeFragment extends Fragment {

    // Declare UI components
    private EditText editTextName, editTextSurname;
    private Button btnSubmit;
    private TextView textViewResult;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_home, container, false);

        // Link components with layout IDs
        editTextName = root.findViewById(R.id.editTextName);
        editTextSurname = root.findViewById(R.id.editTextSurname);
        btnSubmit = root.findViewById(R.id.btnSubmit);
        textViewResult = root.findViewById(R.id.textViewResult);

        // Handle button click
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editTextName.getText().toString().trim();
                String surname = editTextSurname.getText().toString().trim();

                if (TextUtils.isEmpty(name) || TextUtils.isEmpty(surname)) {
                    Toast.makeText(getActivity(), "Please enter both name and surname", Toast.LENGTH_SHORT).show();
                } else {
                    String fullName = name + " " + surname;
                    textViewResult.setText(fullName);
                }
            }
        });

        return root;
    }
}
