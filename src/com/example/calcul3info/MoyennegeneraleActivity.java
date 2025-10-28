package com.example.calcul3info;


import java.util.EmptyStackException;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MoyennegeneraleActivity extends Activity implements OnClickListener{
	EditText etSemestre1;
	EditText etSemestre2;
	Button buttoncalculerMG;
	TextView Rslt;
	TextView rmrq;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_moyennegenerale);
		etSemestre1 = (EditText) findViewById(R.id.etmyS1);
		etSemestre2 = (EditText) findViewById(R.id.etmyS2);
		buttoncalculerMG = (Button) findViewById(R.id.btcalculS1);
		buttoncalculerMG.setOnClickListener(this);
		Rslt = (TextView) findViewById(R.id.resultat);
		rmrq=(TextView) findViewById(R.id.Remarque);
	}

	@Override
	public void onClick(View v) {
		
		float s1 = Float.parseFloat(etSemestre1.getText().toString());
		float s2 = Float.parseFloat(etSemestre2.getText().toString());
		if (v == buttoncalculerMG) {
			float resltS1=(((s1 + s2)/2));

			Rslt.setText (resltS1+ "/20 ");
			
		}
		
		
		
		float mg = Float.parseFloat(Rslt.getText().toString());
		if (mg>=10) {
			rmrq.setText("Admin");
			
		}else {
			rmrq.setText("Ajourné");
		}
		
	}

	

}
