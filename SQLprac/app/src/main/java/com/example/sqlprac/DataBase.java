package com.example.sqlprac;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;

public class DataBase extends SQLiteOpenHelper {

    public static final String COSTUMER_TABLE = "COSTUMER_TABLE";
    public static final String COLUMN_COSTUMER_NAME = "COSTUMER_NAME";
    public static final String COLUMN_COSTUMER_AGE = "COSTUMER_AGE";
    public static final String COLUMN_COSTUMER_SINGLE = "IS_SINGLE";
    public static final String COLUMN_ID_INTEGER = "ID";

    public DataBase(@Nullable Context context) {
        super(context, "customer.db", null, 1);
    }

    //this is called when the database was firstly created
    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String createTableStatement = "CREATE TABLE " + COSTUMER_TABLE +
                "(" + COLUMN_ID_INTEGER + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_COSTUMER_NAME + " TEXT, " +
                    COLUMN_COSTUMER_AGE + " INT, " +
                    COLUMN_COSTUMER_SINGLE + " BOOL)";

        sqLiteDatabase.execSQL(createTableStatement);
    }

    //this is called when the database is updated
    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }
    public boolean addOne (CustomerModel cm) {
                SQLiteDatabase db = this.getWritableDatabase();
                ContentValues cv = new ContentValues();

                cv.put(COLUMN_COSTUMER_NAME, cm.getName());
                cv.put(COLUMN_COSTUMER_AGE, cm.getAge());
                cv.put(COLUMN_COSTUMER_SINGLE, cm.isSingle());


                long insert = db.insert(COSTUMER_TABLE, null, cv);

                if (insert == -1) {
                    return false;
                }
                else {
                    return true;
        }
    }
    public boolean deleteOne (CustomerModel cm) {
        //find model in the database, if found delete it in the data base return true
        //if not return false

        String delQuery = " DELETE FROM " + COSTUMER_TABLE + " WHERE " + COLUMN_ID_INTEGER + " = " + cm.getId();

        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery(delQuery, null);

        if (cursor.moveToFirst()) return true;
        else return false;

    }
    public List<CustomerModel> searchVal (String name) {

        List<CustomerModel> listCustomer = new ArrayList<CustomerModel>();

        String queryString = " SELECT * FROM " + COSTUMER_TABLE +
                            " WHERE " + COLUMN_COSTUMER_NAME + " LIKE '% " + name + " %' ";

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(queryString, null);



      return listCustomer;
    }
    public List<CustomerModel> getTable () {
        List<CustomerModel> listCustomer = new ArrayList<CustomerModel>();

        //gets data from data base

        String queryString = " SELECT * FROM " + COSTUMER_TABLE;

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(queryString, null);

        if (cursor.moveToFirst()) {
            //do some loop through cursor (result set) and create new customer object. Put it to the list.
            do {
                int costumerId = cursor.getInt(0);
                String costumerName = cursor.getString(1);
                int costumerage = cursor.getInt(2);
                boolean costumerStatus = cursor.getInt(3) == 1 ? true : false;

                CustomerModel newModel = new CustomerModel(costumerId, costumerName, costumerage, costumerStatus);
                listCustomer.add(newModel);

            } while (cursor.moveToNext());
        }
        else {

        }
        cursor.close();
        db.close();
        return listCustomer;
    }
}
