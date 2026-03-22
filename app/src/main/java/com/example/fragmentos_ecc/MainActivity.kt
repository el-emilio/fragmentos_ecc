package com.example.fragmentos_ecc

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

class MainActivity : AppCompatActivity() {

    private lateinit var fusedLocationClient:
            FusedLocationProviderClient

    private val locationPermissionRequest =
        registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->
            when {
                permissions.getOrDefault(
                    Manifest.permission.ACCESS_FINE_LOCATION, false) -> {
                // Precise location access granted.
                }
                permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false) -> {
                // Only approximate location access granted.
                }
                else -> {
                // No location access granted.
                }
            }
        }


    private val barcodeLauncher: ActivityResultLauncher<ScanOptions> =
        registerForActivityResult(
            ScanContract()
        ) { result ->
            if (result.contents == null) {
                Toast.makeText(this, "Cancelled", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(
                    this,
                    "Scanned: ${result.contents}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

/*
    private val barcodeLauncher: ActivityResultLauncher<ScanOptions?> =
        registerForActivityResult<ScanOptions?, Any?>(
            ScanContract(),
            ActivityResultCallback { result: Any? ->
                if (result.getContents() == null) {
                    Toast.makeText(this, "Cancelled", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(
                        this,
                        "Scanned: " + result.getContents(),
                        Toast.LENGTH_LONG
                    ).show()
                }
            })

 */

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        fusedLocationClient =
            LocationServices.getFusedLocationProviderClient(this
            )

        val calculadora = findViewById<Button>(R.id.calculadora)
        val inicio = findViewById<Button>(R.id.inicio)
        val imc = findViewById<Button>(R.id.imc)

        calculadora.setOnClickListener {
            replaceFragment(Calculadora())
        }

        inicio.setOnClickListener {
            replaceFragment(Inicio())
        }

        imc.setOnClickListener {
            replaceFragment(Imc())
        }

    }

    fun replaceFragment(fragmento: androidx.fragment.app.Fragment){ //Era Fragment, pero no jaló
        val manager = supportFragmentManager //permite que el objeto pueda gestionar una pila de fragmentos
        val transaccion = manager.beginTransaction()
        transaccion.replace(R.id.fragmentContainerView, fragmento).addToBackStack(null)
        transaccion.commit()
    }

    fun mensaje(){
        Toast.makeText(this, "Mensaje desde la actividad", Toast.LENGTH_LONG).show()
    }

    fun leerQR(){

        val options: ScanOptions = ScanOptions()
        options.setDesiredBarcodeFormats(ScanOptions.ONE_D_CODE_TYPES)
        options.setPrompt("Scan a barcode")
        options.setCameraId(0) // Use a specific camera of the device
        options.setBeepEnabled(false)
        options.setBarcodeImageEnabled(true)
        barcodeLauncher.launch(options)

        barcodeLauncher.launch(ScanOptions())
    }

    fun pedirPermiso() {
        locationPermissionRequest.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

    @RequiresPermission(anyOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    fun obtenerUbicacion(callback: (String) -> Unit) {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED &&
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            pedirPermiso()
            return
        }
        fusedLocationClient.lastLocation
            .addOnSuccessListener { location: Location?
                ->
                val ubicacion = location?.toString() ?: "Ubicación no disponible"
                callback(ubicacion) // Aquí devolvemos el valor
            }
    }

}






