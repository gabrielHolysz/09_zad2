package com.example.tool2;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class SummaryActivity extends AppCompatActivity {

    public static final String EXTRA_CRUST = "extra_crust";
    public static final String EXTRA_SIZE = "extra_size";
    public static final String EXTRA_EXTRAS = "extra_extras";
    public static final String EXTRA_QUANTITY = "extra_quantity";
    public static final String EXTRA_ADDRESS = "extra_address";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView tvSummaryDetails = findViewById(R.id.tvSummaryDetails);
        Button btnShareSummary = findViewById(R.id.btnShareSummary);
        Button btnEdit = findViewById(R.id.btnEdit);
        Button btnConfirm = findViewById(R.id.btnConfirm);

        Intent intent = getIntent();
        String crust = intent.getStringExtra(EXTRA_CRUST);
        String size = intent.getStringExtra(EXTRA_SIZE);
        String extras = intent.getStringExtra(EXTRA_EXTRAS);
        int quantity = intent.getIntExtra(EXTRA_QUANTITY, 1);
        String address = intent.getStringExtra(EXTRA_ADDRESS);

        String titleSuffix = (crust != null && !crust.isEmpty()) ? crust : getString(R.string.header_summary);
        setTitle(getString(R.string.order_title_format, titleSuffix));

        String summaryText = getString(R.string.summary_format, crust, size, extras, quantity, address);
        tvSummaryDetails.setText(summaryText);

        btnShareSummary.setOnClickListener(v -> {
            try {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, summaryText);
                Intent chooser = Intent.createChooser(shareIntent, getString(R.string.share_via));
                startActivity(chooser);
            } catch (Exception e) {
                Toast.makeText(this, R.string.error_no_app, Toast.LENGTH_SHORT).show();
            }
        });

        btnConfirm.setOnClickListener(v -> {
            setResult(RESULT_OK);
            finish();
        });

        btnEdit.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            setResult(RESULT_CANCELED);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}