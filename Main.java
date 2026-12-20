package app.simplekurs.mobile;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import org.json.JSONObject;
import java.net.*;
import java.util.Scanner;

public class Main extends Activity {
 WebView page;
 String update;
 boolean ready;
 public void onCreate(Bundle state){
  super.onCreate(state);
  page=new WebView(this);
  page.setBackgroundColor(0xff101416);
  page.getSettings().setJavaScriptEnabled(true);
  page.getSettings().setDomStorageEnabled(true);
  page.setWebViewClient(new WebViewClient(){
   public void onPageFinished(WebView view,String url){ready=true; deliver();}
   public boolean shouldOverrideUrlLoading(WebView view,WebResourceRequest request){
    if("https://github.com/teriall/pocket-rates".equals(request.getUrl().toString()) || "https://www.exchangerate-api.com/".equals(request.getUrl().toString()))
     startActivity(new android.content.Intent(android.content.Intent.ACTION_VIEW,request.getUrl()));
    return true;
   }
  });
  setContentView(page);
  page.loadUrl("file:///android_asset/index.html");
  new Thread(()->{
   String result="null";
   try{
    URLConnection connection=new URL("https://open.er-api.com/v6/latest/USD").openConnection();
    connection.setConnectTimeout(8000); connection.setReadTimeout(8000);
    try(Scanner input=new Scanner(connection.getInputStream(),"UTF-8")){
     JSONObject data=new JSONObject(input.useDelimiter("\\A").next());
     if("success".equals(data.getString("result")) && data.getJSONObject("rates").getDouble("EUR")>0)result=data.toString();
    }
   }catch(Exception ignored){}
   final String response=result;
   runOnUiThread(()->{update=response; deliver();});
  }).start();
 }
 void deliver(){if(ready && update!=null && !isDestroyed())page.evaluateJavascript("receive("+update+")",null);}
 public void onBackPressed(){page.evaluateJavascript("closeSheet()",v->{if(!"true".equals(v))finish();});}
}
