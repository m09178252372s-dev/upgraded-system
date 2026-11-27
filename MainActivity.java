package com.example.shahredanesh;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.view.View;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b) { super.onCreate(b);
  getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN);
  WebView w=new WebView(this); WebSettings s=w.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
  w.setOverScrollMode(View.OVER_SCROLL_NEVER); setContentView(w); w.loadUrl("file:///android_asset/index.html");
 }
 @Override public void onBackPressed(){ setResult(RESULT_CANCELED); super.onBackPressed(); }
}