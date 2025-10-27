package com.example.mobileappdevelopmentweek4.ui.Exercise3;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.mobileappdevelopmentweek4.R;

public class Exercise3 extends Fragment implements View.OnClickListener {

    Button btnRed, btnBlue, btnGreen, btnYellow, btnPurple, btnOrange;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_exercise3, container, false);

        // Link buttons
        btnRed = root.findViewById(R.id.btnRed);
        btnBlue = root.findViewById(R.id.btnBlue);
        btnGreen = root.findViewById(R.id.btnGreen);
        btnYellow = root.findViewById(R.id.btnYellow);
        btnPurple = root.findViewById(R.id.btnPurple);
        btnOrange = root.findViewById(R.id.btnOrange);

        // Set click listeners
        btnRed.setOnClickListener(this);
        btnBlue.setOnClickListener(this);
        btnGreen.setOnClickListener(this);
        btnYellow.setOnClickListener(this);
        btnPurple.setOnClickListener(this);
        btnOrange.setOnClickListener(this);

        return root;
    }

    @Override
    public void onClick(View v) {
        Button clicked = (Button) v;
        String colorName = clicked.getText().toString();

        // Determine button color
        int color = Color.GRAY; // fallback
        switch (colorName.toLowerCase()) {
            case "red": color = Color.RED; break;
            case "blue": color = Color.BLUE; break;
            case "green": color = Color.GREEN; break;
            case "yellow": color = Color.YELLOW; break;
            case "purple": color = Color.parseColor("#800080"); break;
            case "orange": color = Color.parseColor("#FFA500"); break;
        }

        // Show toast with button color
        Toast toast = Toast.makeText(getActivity(), colorName + " button clicked", Toast.LENGTH_SHORT);
        View toastView = toast.getView();
        if (toastView != null) {
            toastView.setBackgroundColor(color);
        }
        toast.show();
    }
}
