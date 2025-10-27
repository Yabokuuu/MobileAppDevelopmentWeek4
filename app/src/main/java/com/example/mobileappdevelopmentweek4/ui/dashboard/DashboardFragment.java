package com.example.mobileappdevelopmentweek4.ui.dashboard;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.mobileappdevelopmentweek4.R;

public class DashboardFragment extends Fragment implements View.OnClickListener {

    Button[] buttons;
    int[] colors = {
            Color.parseColor("#FF6F61"),
            Color.parseColor("#6B5B95"),
            Color.parseColor("#88B04B"),
            Color.parseColor("#F7CAC9"),
            Color.parseColor("#92A8D1"),
            Color.parseColor("#955251")
    };
    TextView textViewClicked;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_dashboard, container, false);

        // Link buttons
        buttons = new Button[]{
                root.findViewById(R.id.btn1),
                root.findViewById(R.id.btn2),
                root.findViewById(R.id.btn3),
                root.findViewById(R.id.btn4),
                root.findViewById(R.id.btn5),
                root.findViewById(R.id.btn6)
        };

        // Link TextView
        textViewClicked = root.findViewById(R.id.textViewClicked);

        // Set click listeners
        for (Button b : buttons) {
            b.setOnClickListener(this);
        }

        return root;
    }

    @Override
    public void onClick(View v) {
        Button clickedButton = (Button) v;
        String number = clickedButton.getText().toString();

        // Find which button was clicked
        int index = -1;
        for (int i = 0; i < buttons.length; i++) {
            if (v.getId() == buttons[i].getId()) {
                index = i;
                break;
            }
        }

        // Default color fallback
        int color = (index >= 0) ? colors[index] : Color.DKGRAY;

        // Update TextView at bottom
        textViewClicked.setText("Button " + number + " clicked");
        textViewClicked.setBackgroundColor(color);

        // Optional: also show a toast
        Toast toast = Toast.makeText(getActivity(), "Button " + number + " clicked", Toast.LENGTH_SHORT);
        View toastView = toast.getView();
        if (toastView != null) {
            toastView.setBackgroundColor(color);
        }
        toast.show();
    }
}
