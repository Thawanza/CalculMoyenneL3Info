package com.example.calcul3info;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MoyenneS1Activity extends Activity implements OnClickListener {
	EditText e1 , e2, e3 , e4 , e5 , e6 , e7 , e8 , e9 , e10 , e11 , e12 , e13 , e14 , e15 , e16 ,e17 , e18 ;
	TextView r ;
	Button cal;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_moyenne_s1);
		// recuperer les veleur :
		e1 = (EditText) findViewById(R.id.edtpcp);
		e2 = (EditText) findViewById(R.id.edtdcp);
		e3 = (EditText) findViewById(R.id.edemdcp);
		e4 = (EditText) findViewById(R.id.edtpgl);
		e5 = (EditText) findViewById(R.id.edtdgl);
		e6 = (EditText) findViewById(R.id.edemdgl);
		e7 = (EditText) findViewById(R.id.edtpse);
		e8 = (EditText) findViewById(R.id.edtdse);
		e9 = (EditText) findViewById(R.id.edemdse);
		e10 = (EditText) findViewById(R.id.edtpihm);
		e11 = (EditText) findViewById(R.id.edtdihm);
		e12 = (EditText) findViewById(R.id.edemdihm);
		e13 = (EditText) findViewById(R.id.edtdpl);
		e14 = (EditText) findViewById(R.id.edemdpl);
		e15 = (EditText) findViewById(R.id.edtdproba);
		e16 = (EditText) findViewById(R.id.edemdproba);
		e17 = (EditText) findViewById(R.id.edtdenvs);
		e18 = (EditText) findViewById(R.id.edemdenvs);

		r = (TextView) findViewById(R.id.ResultatTv);

		cal = (Button) findViewById(R.id.buttonS1M);
		cal.setOnClickListener(this);

	}

	

	@Override
	public void onClick(View v) {
		Float tpcp = Float.parseFloat(e1.getText().toString());
		Float tdcp = Float.parseFloat(e2.getText().toString());
		Float emdcp = Float.parseFloat(e3.getText().toString());
		Float tpgl = Float.parseFloat(e4.getText().toString());
		Float tdgl = Float.parseFloat(e5.getText().toString());
		Float emdgl = Float.parseFloat(e6.getText().toString());
		Float tpse = Float.parseFloat(e7.getText().toString());
		Float tdse = Float.parseFloat(e8.getText().toString());
		Float emdse = Float.parseFloat(e9.getText().toString());
		Float tpihm = Float.parseFloat(e10.getText().toString());
		Float tdihm = Float.parseFloat(e11.getText().toString());
		Float emdihm = Float.parseFloat(e12.getText().toString());
		Float tdpl = Float.parseFloat(e13.getText().toString());
		Float emdpl = Float.parseFloat(e14.getText().toString());
		Float tdproba = Float.parseFloat(e15.getText().toString());
		Float emdproba = Float.parseFloat(e16.getText().toString());
		Float tdenvs = Float.parseFloat(e17.getText().toString());
		Float emdenvs = Float.parseFloat(e18.getText().toString());
		if(v == cal){
			
			
			float resltt=(float) ((((tpcp*0.2+tdcp*0.2+emdcp*0.6)*3)+
					((tpgl*0.2+tdgl*0.2+emdgl*0.6)*3)+
					((tpse*0.2+tdse*0.2+emdse*0.6)*3)+
					((tpihm*0.2+tdihm*0.2+emdihm*0.6)*3)+
					((tdpl*0.4+emdpl*0.6)*2)+
					((tdproba*0.4+emdproba*0.6)*2)+
					(tdenvs*0.4+emdenvs*0.6))/17);
			String l=String.format("%.2f", resltt);
		   
			}
		
		
		
		
	}

}
