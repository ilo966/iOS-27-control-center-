package com.icenter.universal;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    int ink=Color.rgb(30,42,65);
    GradientDrawable bg(int c,int r){ GradientDrawable d=new GradientDrawable(); d.setColor(c); d.setCornerRadius(r); return d; }
    TextView label(String s,int size){ TextView t=new TextView(this); t.setText(s); t.setTextColor(ink); t.setTextSize(size); t.setGravity(Gravity.CENTER); t.setPadding(12,14,12,14); return t; }
    Button tile(String s){ Button b=new Button(this); b.setText(s); b.setTextColor(ink); b.setAllCaps(false); b.setTextSize(16); b.setBackground(bg(Color.rgb(224,238,255),36)); b.setMinHeight(120); return b; }
    public void onCreate(Bundle b){
        super.onCreate(b);
        ScrollView sc=new ScrollView(this); sc.setBackgroundColor(Color.rgb(18,22,35));
        LinearLayout root=new LinearLayout(this); root.setPadding(18,24,18,24); root.setOrientation(LinearLayout.VERTICAL); root.setBackground(bg(Color.rgb(239,225,255),30)); sc.addView(root);
        TextView title=label("iCenter",32); title.setTypeface(Typeface.DEFAULT_BOLD); root.addView(title); root.addView(label("Control Center",16));
        LinearLayout r=new LinearLayout(this); r.setOrientation(LinearLayout.HORIZONTAL);
        r.addView(tile("◉\nWi-Fi & Bluetooth"),new LinearLayout.LayoutParams(0,190,1)); r.addView(tile("☾\nFocus"),new LinearLayout.LayoutParams(0,190,1)); root.addView(r);
        LinearLayout r2=new LinearLayout(this); r2.setOrientation(LinearLayout.HORIZONTAL);
        r2.addView(tile("✈\nAirplane"),new LinearLayout.LayoutParams(0,150,1)); r2.addView(tile("☼\nFlashlight"),new LinearLayout.LayoutParams(0,150,1)); root.addView(r2);
        root.addView(label("Brightness",18)); SeekBar br=new SeekBar(this); br.setProgress(70); root.addView(br);
        root.addView(label("Volume",18)); SeekBar vol=new SeekBar(this); vol.setProgress(55); root.addView(vol);
        root.addView(tile("♫   Music")); root.addView(tile("▣   Screen capture shortcut"));
        root.addView(label("UI prototype • controls are not connected to system settings",12)); setContentView(sc);
    }
}
