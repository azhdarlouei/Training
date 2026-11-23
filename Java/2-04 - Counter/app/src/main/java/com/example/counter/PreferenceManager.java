package com.example.counter;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceManager {
    private static SharedPreferences getPreferences(Context context){
        return context.getSharedPreferences("counter", context.MODE_PRIVATE);
    }
    public static void saveCounter(Context context, int number){
        SharedPreferences preferences = getPreferences(context);
        SharedPreferences.Editor editor = preferences.edit();

        editor.putInt("Counter", number);
        editor.apply();
    }
    public static int getCounter(Context context){
        SharedPreferences preferences = getPreferences(context);
        return preferences.getInt("Counter", 0);
    }
    public static void resetCounter(Context context){
        SharedPreferences preferences = getPreferences(context);
        SharedPreferences.Editor editor = preferences.edit();

        editor.putInt("Counter", 0);
        editor.apply();
    }
}
