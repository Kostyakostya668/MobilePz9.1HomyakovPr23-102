package com.example.pr911pop2homyakovpr23102;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapActivity extends AppCompatActivity implements OnMapReadyCallback {

    private MapView mapView;
    private GoogleMap googleMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        // Инициализируем MapView
        mapView = findViewById(R.id.mapView);
        if (mapView == null) {
            Toast.makeText(this, "Ошибка: mapView не найден в layout", Toast.LENGTH_LONG).show();
            return;
        }

        // Теперь безопасно инициализируем
        mapView.onCreate(savedInstanceState);
        mapView.getMapAsync(this);

        // Находим все 7 кнопок-карточек
        Button btn1 = findViewById(R.id.btnCard1);
        Button btn2 = findViewById(R.id.btnCard2);
        Button btn3 = findViewById(R.id.btnCard3);
        Button btn4 = findViewById(R.id.btnCard4);
        Button btn5 = findViewById(R.id.btnCard5);
        Button btn6 = findViewById(R.id.btnCard6);
        Button btn7 = findViewById(R.id.btnCard7);

        // Назначаем обработчики нажатия
        btn1.setOnClickListener(v -> showToast("Карточка 1 нажата"));
        btn2.setOnClickListener(v -> showToast("Карточка 2 нажата"));
        btn3.setOnClickListener(v -> showToast("Карточка 3 нажата"));
        btn4.setOnClickListener(v -> showToast("Карточка 4 нажата"));
        btn5.setOnClickListener(v -> showToast("Карточка 5 нажата"));
        btn6.setOnClickListener(v -> showToast("Карточка 6 нажата"));
        btn7.setOnClickListener(v -> showToast("Карточка 7 нажата"));
    }

    @Override
    public void onMapReady(GoogleMap map) {
        googleMap = map;

        // Устанавливаем камеру на Париж (можно заменить на любую точку)
        LatLng paris = new LatLng(55.044216, 82.916885);
        if (googleMap != null) {
            googleMap.addMarker(new MarkerOptions().position(paris).title("Париж"));
            googleMap.moveCamera(com.google.android.gms.maps.CameraUpdateFactory.newLatLngZoom(paris, 12));
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (mapView != null) mapView.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mapView != null) mapView.onResume();
    }

    @Override
    protected void onPause() {
        if (mapView != null) mapView.onPause();
        super.onPause();
    }

    @Override
    protected void onStop() {
        if (mapView != null) mapView.onStop();
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        if (mapView != null) mapView.onDestroy();
        super.onDestroy();
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        if (mapView != null) mapView.onLowMemory();
    }

    // Вспомогательный метод для показа Toast
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
