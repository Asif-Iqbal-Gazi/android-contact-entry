package com.example.contactentry;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;

import java.util.regex.Pattern;

public class InputActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "extra_name";

    // Requires at least two words separated by whitespace (first + last name)
    private static final Pattern NAME_PATTERN =
            Pattern.compile("^\\s*([a-zA-Z]+\\s+){2,}");

    private EditText nameInputText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        nameInputText = findViewById(R.id.editTextPersonName);
        nameInputText.setOnEditorActionListener((view, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE || actionId == KeyEvent.KEYCODE_ENTER) {
                submitName();
                return true;
            }
            return false;
        });
    }

    private void submitName() {
        String name = nameInputText.getText().toString();
        Intent result = new Intent();
        result.putExtra(EXTRA_NAME, name);
        boolean valid = NAME_PATTERN.matcher(name + ' ').matches();
        setResult(valid ? RESULT_OK : RESULT_CANCELED, result);
        finish();
    }
}
