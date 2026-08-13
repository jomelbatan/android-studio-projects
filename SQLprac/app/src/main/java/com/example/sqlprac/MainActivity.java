package com.example.sqlprac;

import androidx.appcompat.app.AppCompatActivity;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.Toast;

import java.util.List;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    EditText nameET, ageET;
    Button addBTN, viewBTN, searchBTN;
    ListView listView;
    Switch status;
    ArrayAdapter costumerArrayAdapter;
    DataBase dab;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        nameET = findViewById(R.id.name);
        ageET = findViewById(R.id.age);
        addBTN = findViewById(R.id.addButton);
        viewBTN = findViewById(R.id.viewButton);
        listView = findViewById(R.id.list);
        status = findViewById(R.id.status);
        searchBTN = findViewById(R.id.search_button);

        searchBTN.setOnClickListener(this);
        addBTN.setOnClickListener(this);
        viewBTN.setOnClickListener(this);

        dab = new DataBase(MainActivity.this);
        showDataToList(dab);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                CustomerModel del = (CustomerModel) adapterView.getItemAtPosition(i);

                dab.deleteOne(del);
                showDataToList(dab);
                Toast.makeText(MainActivity.this, del.toString() + " Deleted ", Toast.LENGTH_SHORT).show();

            }
        });

    }

    @Override
    public void onClick(View view) {
        CustomerModel cb;
        switch (view.getId()) {
            case R.id.addButton:
                try {
                    cb = new CustomerModel(-1,nameET.getText().toString(), Integer.parseInt(ageET.getText().toString()),status.isChecked());
                    Toast.makeText(MainActivity.this, cb.toString(), Toast.LENGTH_SHORT).show();
                }
                catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Data Given was mismatch to what expected", Toast.LENGTH_LONG).show();
                    cb = new CustomerModel(-1, "error", 0, false);
                }

                boolean b = dab.addOne(cb);

                Toast.makeText(MainActivity.this, "Succes = " + b, Toast.LENGTH_SHORT).show();
                showDataToList(dab);

                break;
            case R.id.viewButton:
                dab.getTable();
                showDataToList(dab);
                break;
            case R.id.search_button:


                costumerArrayAdapter = new ArrayAdapter<CustomerModel>(MainActivity.this, android.R.layout.simple_list_item_1, dab.searchVal(nameET.getText().toString()));

                listView.setAdapter(costumerArrayAdapter);

                Toast.makeText(MainActivity.this, "dabJ", Toast.LENGTH_SHORT).show();
                break;
        }
    }

    private void showDataToList(DataBase dab) {
        costumerArrayAdapter = new ArrayAdapter<CustomerModel>(MainActivity.this, android.R.layout.simple_list_item_1, dab.getTable());

        listView.setAdapter(costumerArrayAdapter);
    }
}