package com.example.nom_prenom_mesure_glycemie;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {

    private EditText etValeur;
    private SeekBar sbAge;
    private RadioButton rbtOui;
    private RadioButton rbtNon;
    private TextView tvAge;
    private TextView tvReponse;
    private Button btnConsulter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();

        // Listener explicite sur le SeekBar (Étape 3)
        sbAge.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                Log.i("Information", "onProgressChanged " + progress);
                tvAge.setText("Votre âge : " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        // Listener explicite sur le bouton CONSULTER remplaçant android:onClick (Étape 5)
        btnConsulter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i("Information", "button clicked");
                calculer(v);
            }
        });
    }


    private void init() {
        etValeur = findViewById(R.id.etValeur);
        sbAge = findViewById(R.id.sbAge);
        rbtOui = findViewById(R.id.rbtOui);
        rbtNon = findViewById(R.id.rbtNon);
        tvAge = findViewById(R.id.tvAge);
        tvReponse = findViewById(R.id.tvReponse);
        btnConsulter = findViewById(R.id.btnConsulter);
    }


    public void calculer(View view) {
        int age = sbAge.getProgress();
        String valeurText = etValeur.getText().toString().trim();

        boolean verifAge = age != 0;
        boolean verifValeur = !valeurText.isEmpty();

        if (!verifAge) {
            Toast.makeText(MainActivity.this, "Veuillez vérifier votre âge !", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!verifValeur) {
            Toast.makeText(MainActivity.this, "Veuillez vérifier votre valeur mesurée !", Toast.LENGTH_LONG).show();
            return;
        }

        float valeurMesuree;
        try {
            valeurMesuree = Float.parseFloat(valeurText);
        } catch (NumberFormatException e) {
            Toast.makeText(MainActivity.this, "Valeur saisie invalide !", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean estAJeun = rbtOui.isChecked();
        tvReponse.setText(evaluerGlycemie(age, estAJeun, valeurMesuree));
    }

    private String evaluerGlycemie(int age, boolean estAJeun, float valeurMesuree) {
        if (estAJeun) {
            if (age >= 13) {
                if (valeurMesuree < 5.0f) {
                    return "niveau de glycémie est trop bas";
                } else if (valeurMesuree <= 7.2f) {
                    return "niveau de glycémie est normale";
                } else {
                    return "niveau de glycémie est trop élevée";
                }
            } else if (age >= 6) {
                if (valeurMesuree < 5.0f) {
                    return "niveau de glycémie est trop bas";
                } else if (valeurMesuree <= 10.0f) {
                    return "niveau de glycémie est normale";
                } else {
                    return "niveau de glycémie est trop élevée";
                }
            } else {
                if (valeurMesuree < 5.5f) {
                    return "niveau de glycémie est trop bas";
                } else if (valeurMesuree <= 10.0f) {
                    return "niveau de glycémie est normale";
                } else {
                    return "niveau de glycémie est trop élevée";
                }
            }
        } else {
            if (valeurMesuree < 10.5f) {
                return "niveau de glycémie est normale";
            } else {
                return "niveau de glycémie est trop élevée";
            }
        }
    }
}
