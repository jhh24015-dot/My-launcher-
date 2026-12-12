package com.ollie.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.GridView;
import android.widget.ArrayAdapter;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.PackageManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import java.util.ArrayList;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        GridView grid = new GridView(this);
        grid.setNumColumns(4);
        grid.setBackgroundColor(Color.parseColor("#0b141a")); 
        
        PackageManager pm = getPackageManager();
        Intent mainIntent = new Intent(Intent.ACTION_MAIN, null);
        mainIntent.addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> apps = pm.queryIntentActivities(mainIntent, 0);

        final ArrayList<String> names = new ArrayList<>();
        final ArrayList<String> packages = new ArrayList<>();
        final ArrayList<String> classes = new ArrayList<>();

        for (ResolveInfo app : apps) {
            names.add(app.loadLabel(pm).toString());
            packages.add(app.activityInfo.packageName);
            classes.add(app.activityInfo.name);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, names) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView text = (TextView) super.getView(position, convertView, parent);
                text.setTextColor(Color.parseColor("#00a884")); 
                text.setTextSize(16);
                text.setPadding(20, 20, 20, 20);
                return text;
            }
        };

        grid.setAdapter(adapter);
        grid.setOnItemClickListener((parent, view, position, id) -> {
            Intent launchIntent = new Intent(Intent.ACTION_MAIN);
            launchIntent.addCategory(Intent.CATEGORY_LAUNCHER);
            launchIntent.setClassName(packages.get(position), classes.get(position));
            startActivity(launchIntent);
        });

        setContentView(grid);
    }
}
