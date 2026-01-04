package com.example.projectjavaexamen;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ModulesActivity extends AppCompatActivity {

    private java.util.ArrayList<String> modules = new java.util.ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modules);

        ListView listModules = findViewById(R.id.listModules);
        modules.add("Programmation Java");
        modules.add("Android");
        modules.add("Réseaux");
        modules.add("Bases de Données");
        modules.add("Systèmes d'Information");
        modules.add("Gestion de Projet");
        modules.add("Anglais Technique");
        modules.add("Architecture des Ordinateurs");

        ModuleAdapter adapter = new ModuleAdapter(this, modules.toArray(new String[0]));
        listModules.setAdapter(adapter);

        listModules.setOnItemClickListener((parent, view, position, id) -> {
            String selectedModule = modules.get(position);
            Toast.makeText(this, String.format(getString(R.string.toast_module_selected), selectedModule), Toast.LENGTH_SHORT).show();
            showModuleDetails(selectedModule);
        });
    }

    private void showModuleDetails(String moduleName) {
        new AlertDialog.Builder(this)
                .setTitle(moduleName)
                .setMessage(String.format(getString(R.string.module_available_msg), moduleName))
                .setPositiveButton(getString(R.string.dialog_close), (dialog, which) -> dialog.dismiss())
                .setIcon(R.drawable.ic_module)
                .show();
    }

    private class ModuleAdapter extends ArrayAdapter<String> {
        public ModuleAdapter(ModulesActivity context, String[] modules) {
            super(context, 0, modules);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_module, parent, false);
            }

            String moduleName = getItem(position);
            TextView tvModuleName = convertView.findViewById(R.id.tvModuleName);
            tvModuleName.setText(moduleName);

            return convertView;
        }
    }
}
