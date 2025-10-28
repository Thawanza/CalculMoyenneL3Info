package com.example.calcul3info;



import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;

public class MainActivity extends Activity implements OnClickListener {
	Button bS1,bS2,bMG,bCM;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bS1=(Button) findViewById(R.id.btcalculS1);
        bS1.setOnClickListener(this);
        bS2=(Button) findViewById(R.id.btcalculS2);
        bS2.setOnClickListener(this);
        bMG=(Button) findViewById(R.id.btcalculmg);
        bMG.setOnClickListener(this);
        bCM=(Button) findViewById(R.id.btmoduleC);
        bCM.setOnClickListener(this);
      
    }

	@Override
	public void onClick(View v) {
		if (v==bMG) {
			Intent i1 = new Intent(this,MoyennegeneraleActivity.class);
			startActivity(i1);
		}
		if(v==bS1){
			Intent is= new Intent(this,MoyenneS1Activity.class);
			startActivity(is);
		}
		if(v==bS2){
			Intent ir= new Intent(this,MoyenneS2Activity.class);
			startActivity(ir);
		}
		if(v==bCM){
			Intent ir= new Intent(this,ModulesetcoeffecientsActivity.class);
			startActivity(ir);
		}
		
		
		
		}
		
	}


    
    

