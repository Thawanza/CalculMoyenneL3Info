package com.example.calcul3info;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MoyenneS2Activity extends Activity implements OnClickListener {
	EditText etdsc, etemdsc, etpdss, etemddss, etpapp, etemdapp, etpia,
			etemdia, etemdminp, etdrs, etemdrs, etemdsup;
	TextView RS;
	Button calS2;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_moyenne_s2);
		etdsc = (EditText) findViewById(R.id.tdsc);
		etemdsc = (EditText) findViewById(R.id.emdsc);
		etpdss = (EditText) findViewById(R.id.tpdss);
		etemddss = (EditText) findViewById(R.id.emddss);
		etpapp = (EditText) findViewById(R.id.tpapp);
		etemdapp = (EditText) findViewById(R.id.emdapp);
		etpia = (EditText) findViewById(R.id.tpia);
		etemdia = (EditText) findViewById(R.id.emdia);
		etemdminp = (EditText) findViewById(R.id.emdmp);
		etdrs = (EditText) findViewById(R.id.tdrs);
		etemdrs = (EditText) findViewById(R.id.emdrs);
		etemdsup = (EditText) findViewById(R.id.emdsu);

		RS = (TextView) findViewById(R.id.ResultatS2);

		calS2 = (Button) findViewById(R.id.ButtonS2);
		calS2.setOnClickListener(this);

	}

	@Override
	public void onClick(View v) {
		Float ftdsc = Float.parseFloat(etdsc.getText().toString());
		Float femdsc = Float.parseFloat(etemdsc.getText().toString());

		Float ftpdss = Float.parseFloat(etpdss.getText().toString());
		Float femddss = Float.parseFloat(etemddss.getText().toString());

		Float ftpapp = Float.parseFloat(etpapp.getText().toString());

		Float femdapp = Float.parseFloat(etemdapp.getText().toString());

		Float ftpia = Float.parseFloat(etpia.getText().toString());
		Float femdia = Float.parseFloat(etemdia.getText().toString());
		Float femdmp = Float.parseFloat(etemdminp.getText().toString());

		Float ftdrs = Float.parseFloat(etdrs.getText().toString());
		Float femdrs = Float.parseFloat(etemdrs.getText().toString());

		Float femdsu = Float.parseFloat(etemdsup.getText().toString());
		if(v == calS2){
			float resultat =(float) ((((ftdsc*0.4+femdsc*0.6)*3)+((ftpdss*0.4+femddss*0.6)*3)+
					((ftpapp*0.4+femdapp*0.6)*3)+
					((ftpia*0.4+femdia*0.6)*3)+((femdmp)*3)+
					(ftdrs*0.4+femdrs*0.6)+(femdsu))/17);
			String t=String.format("%.2f", resultat);
			RS.setText(t+"/20");
			
			}
		

	}

}
