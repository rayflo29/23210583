package com.intan.uts_232102583;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private Spinner _spinner1, _spinner2, _spinner3;
    private boolean isFirstTime = true;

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

        initSpinner1();
        initSpinner2();
        initSpinner3();
    }

    private void initSpinner1() {
        _spinner1 =findViewById(R.id.spinner1);
        List<String> primaList = new ArrayList<>();
        for (int i = 2; i <= 1000; i++) {
            if (isPrima(i)) {
                primaList.add("Bilangan (prima) ke-" + i);
            }
        }

        ArrayAdapter<String> arrayAdapter5 = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, primaList);
        _spinner1.setAdapter(arrayAdapter5);
    }


    private void initSpinner2() {
        _spinner2 = findViewById(R.id.spinner2);

        List<String> genapList = new ArrayList<>();

        for (int i = 2; i <=1000; i += 2) {
            genapList.add("Bilangan ke-" + i);
        }

        ArrayAdapter<String> arrayAdapter4 = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, genapList);
        _spinner2.setAdapter(arrayAdapter4);
    }


    private void initSpinner3() {
        _spinner3 = findViewById(R.id.spinner3);

        PackageManager pm = getPackageManager();
        Intent intent = new Intent(Intent.ACTION_MAIN,null);
        intent.addCategory(Intent.CATEGORY_LAUNCHER);

        List<ResolveInfo> untranslatedAppList = pm.queryIntentActivities(intent, 0);
        List<String> appNames = new ArrayList<>();

        for(ResolveInfo ri : untranslatedAppList){
            String appName = ri.loadLabel(pm).toString();
            appNames.add(appName);
        }

        java.util.Collections.sort(appNames);

        ArrayAdapter<String> adapterApp = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                appNames
        );
        _spinner3.setAdapter(adapterApp);
        _spinner3.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
                if (isFirstTime) {
                    isFirstTime = false;
                    return;
                }
                String selectedAppName = adapterView.getItemAtPosition(position).toString();
                for (ResolveInfo ri : untranslatedAppList) {
                    if (ri.loadLabel(pm).toString().equals(selectedAppName)) {
                        Intent launchIntent = pm.getLaunchIntentForPackage(ri.activityInfo.packageName);
                        if (launchIntent != null) {
                            startActivity(launchIntent);
                        }
                        break;
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
    }

    private boolean isPrima(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}