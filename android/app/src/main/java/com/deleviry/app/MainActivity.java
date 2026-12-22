package com.deleviry.app;
import android.app.Activity;import android.os.Bundle;import android.webkit.WebView;import android.view.Window;
public class MainActivity extends Activity{
 WebView w;
 @Override protected void onCreate(Bundle b){super.onCreate(b);
  w=new WebView(this);w.getSettings().setJavaScriptEnabled(true);w.setBackgroundColor(0xFF0F172A);
  w.loadUrl("file:///android_asset/index.html");setContentView(w);}
 @Override public void onBackPressed(){finish();}
}
