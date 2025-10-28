package com.example.calcul3info;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;

public class ModulesetcoeffecientsActivity extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_modulesetcoeffecients);
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.modulesetcoeffecients, menu);
		return true;
	}

}
