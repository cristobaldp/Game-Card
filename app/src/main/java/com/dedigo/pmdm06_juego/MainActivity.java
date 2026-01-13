package com.dedigo.pmdm06_juego;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    //Enviamos los datos  a otra pantalla y recibimos los datos cuando esa pantalla termina
    ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult( // La variable declarada es capaz de abrir otra ventana
            // esperar una  respuesta y recibirla cuando vuelva
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult activityResult) {
                    // RESULTADO

                    int resultado = activityResult.getResultCode();

                    //DATA, Recojo los datos de el intent devuelto
                    Intent data = activityResult.getData();

                    // SI TODO ESTA BIEN, ACTUALIZAR RECORD Y TEXT RECORD

                    if (resultado == RESULT_OK && data != null) {
                        record = data.getIntExtra("record", 0);
                        txtRecord.setText("" + record);
                    }
                }
            }
    );
    // Hacemos la declaracion de las variables
    Button btJugar; // Tipo Button
    TextView txtRecord; // Tipo TextView
    Toast toast;

    int record;

    //ENLAZAMOS LA VISTA, los findViewID, incializamos txtRecord y creamos el setOnClickListener


    @Override

    protected void onCreate (Bundle savedInstanceSate){

        super.onCreate(savedInstanceSate);
        setContentView(R.layout.activity_main); // Indicamos el layout que vamos a utilizar

        //Enlazamos las vistas
        txtRecord = findViewById(R.id.txtRecord); // Conectamos el TxtView de el activitimainXML con nuestra variable java
        btJugar = findViewById(R.id.btnJugar);

        //Mostramos el record inicial

        txtRecord.setText("" + record); // Mostramos el valor de el record




        // Haremos la funcionalidad de el boton que reaccione al pulsarlo

        btJugar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { // Metodo que es ejecutadi cuando el boton es pulsado
                toast = Toast.makeText(getApplicationContext(), "A jugar!", // Creamos un mensaje que veremos reflejado en la pantalla
                        Toast.LENGTH_SHORT);
                toast.show(); //Muestra el mensaje
                jugar(); // Llamamos al metod jugar que sera el encargado de mostrar la segunda ventana

            }
        });
        }

        // Metodo jugar: En este metodo abriremos la segunda pantalla de el juego para poder jugar



    public void jugar(){
        Intent gameActivity = new Intent(this, GameActivity.class); // Creamos el intent para abrir la siguiente pantalla
        gameActivity.putExtra("record", record); // Enviamos el record actual al juego
        activityResultLauncher.launch(gameActivity); // Lanzamos la actividad esperando una respuesta



        // activityResultLauncher.launch(gameActivity);

        // Esta linea abre el GameActivity, espera a que termine el game activity
        // Cuando termina ejecuta onActivityResult automaticamente
        // Esto devuelve el record poddibilitando actualizarlo en la pantalla inicial


    }



    }




