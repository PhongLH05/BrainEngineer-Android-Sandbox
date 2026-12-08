package dev.brain.sandbox;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        TextView label = new TextView(this);
        label.setText("Brain sandbox: " + RoutePolicy.route(true, true, false, false));
        setContentView(label);
    }
}
