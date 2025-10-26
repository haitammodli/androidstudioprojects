  package com.example.quiz_app_haitam2;

  import android.content.Intent;
  import android.os.Bundle;
  import android.text.TextUtils;
  import android.view.View;
  import android.widget.Button;
  import android.widget.EditText;
  import android.widget.Toast;

  import androidx.appcompat.app.AppCompatActivity;

  import com.google.firebase.auth.FirebaseAuth;
  import com.google.firebase.auth.FirebaseUser;

  public class Register extends AppCompatActivity {
      EditText etMail, etPassword, etPassword1;
      Button bRegister;

      // Firebase Auth
      private FirebaseAuth mAuth;

      @Override
      protected void onCreate(Bundle savedInstanceState) {
          super.onCreate(savedInstanceState);
          setContentView(R.layout.activity_register);

          // Initialize Firebase Auth
          mAuth = FirebaseAuth.getInstance();

          etMail = findViewById(R.id.etMail);
          etPassword = findViewById(R.id.etPassword);
          etPassword1 = findViewById(R.id.etPassword1);
          bRegister = findViewById(R.id.bRegister);

          bRegister.setOnClickListener(new View.OnClickListener() {
              @Override
              public void onClick(View v) {
                  String mail = etMail.getText().toString();
                  String password = etPassword.getText().toString();
                  String password1 = etPassword1.getText().toString();

                  if (TextUtils.isEmpty(mail)) {
                      Toast.makeText(getApplicationContext(), "Please fill in the required fields", Toast.LENGTH_SHORT).show();
                      return;
                  }
                  if (TextUtils.isEmpty(password)) {
                      Toast.makeText(getApplicationContext(), "Please fill in the required fields", Toast.LENGTH_SHORT).show();
                      return;
                  }
                  if (TextUtils.isEmpty(password1)) {
                      Toast.makeText(getApplicationContext(), "Please confirm your password", Toast.LENGTH_SHORT).show();
                      return;
                  }
                  if (password.length() < 6) {
                      Toast.makeText(getApplicationContext(), "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                      return;
                  }
                  if (!password.equals(password1)) {
                      Toast.makeText(getApplicationContext(), "Please enter correct password", Toast.LENGTH_SHORT).show();
                      return;
                  }

                  // Register user with Firebase
                  mAuth.createUserWithEmailAndPassword(mail, password)
                          .addOnCompleteListener(Register.this, task -> {
                              if (task.isSuccessful()) {
                                  FirebaseUser user = mAuth.getCurrentUser();
                                  Toast.makeText(getApplicationContext(), "Registration Successful! inscription réussi! التسجيل ناجح! 註冊成功", Toast.LENGTH_LONG).show();
                                  startActivity(new Intent(Register.this, MainActivity.class));
                                  finish();
                              } else {
                                  Toast.makeText(getApplicationContext(), "Registration failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                              }
                          });
              }
          });
      }
  }
