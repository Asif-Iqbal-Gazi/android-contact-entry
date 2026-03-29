package com.example.contactentry;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_NAME = "entered_name";
    private static final String KEY_BUTTON_ENABLED = "add_button_enabled";
    private static final String KEY_NAME_VALID = "name_is_valid";

    private Button btnEnterName;
    private Button btnAddToContacts;
    private TextView tvNameDisplay;

    private String enteredName;
    private boolean nameIsValid = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnEnterName = findViewById(R.id.buttonOne);
        btnAddToContacts = findViewById(R.id.buttonTwo);
        tvNameDisplay = findViewById(R.id.tvNameDisplay);

        if (savedInstanceState != null) {
            enteredName = savedInstanceState.getString(KEY_NAME);
            btnAddToContacts.setEnabled(savedInstanceState.getBoolean(KEY_BUTTON_ENABLED));
            nameIsValid = savedInstanceState.getBoolean(KEY_NAME_VALID);
            updateNameDisplay();
        } else {
            btnAddToContacts.setEnabled(false);
        }

        btnEnterName.setOnClickListener(v ->
                inputLauncher.launch(new Intent(this, InputActivity.class))
        );

        btnAddToContacts.setOnClickListener(v -> {
            if (nameIsValid) {
                launchAddContact(enteredName);
            } else {
                Toast.makeText(this,
                        getString(R.string.error_invalid_name), Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_NAME, enteredName);
        outState.putBoolean(KEY_BUTTON_ENABLED, btnAddToContacts.isEnabled());
        outState.putBoolean(KEY_NAME_VALID, nameIsValid);
    }

    private final ActivityResultLauncher<Intent> inputLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                Intent data = result.getData();
                if (data != null) {
                    enteredName = data.getStringExtra(InputActivity.EXTRA_NAME);
                }
                nameIsValid = result.getResultCode() == Activity.RESULT_OK;
                btnAddToContacts.setEnabled(true);
                updateNameDisplay();
            });

    private void updateNameDisplay() {
        if (enteredName != null && !enteredName.isEmpty()) {
            tvNameDisplay.setText(enteredName);
        } else {
            tvNameDisplay.setText(R.string.name_placeholder);
        }
    }

    private void launchAddContact(String name) {
        Intent intent = new Intent(ContactsContract.Intents.Insert.ACTION);
        intent.setType(ContactsContract.RawContacts.CONTENT_TYPE);
        intent.putExtra(ContactsContract.Intents.Insert.NAME, name);
        startActivity(intent);
    }
}
