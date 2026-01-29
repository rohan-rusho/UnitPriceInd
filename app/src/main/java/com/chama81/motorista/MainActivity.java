package com.chama81.motorista;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTotalPrice, editTextQuantity;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textUnitPriceIndResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTotalPrice = findViewById(R.id.editTextTotalPrice);
        editTextQuantity = findViewById(R.id.editTextQuantity);
        btnCalculate = findViewById(R.id.btnCalculateUnitPriceInd);
        btnCopy = findViewById(R.id.btnCopyUnitPriceInd);
        btnShare = findViewById(R.id.btnShareUnitPriceInd);
        btnReset = findViewById(R.id.btnResetUnitPriceInd);
        resultCard = findViewById(R.id.resultCardUnitPriceInd);
        textUnitPriceIndResult = findViewById(R.id.textUnitPriceIndResult);

        resultCard.setVisibility(View.VISIBLE);
        textUnitPriceIndResult.setText("Per unit cost will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateUnitPrice();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateUnitPrice() {
        String totalPriceStr = editTextTotalPrice.getText().toString().trim();
        String quantityStr = editTextQuantity.getText().toString().trim();

        if (totalPriceStr.isEmpty() || quantityStr.isEmpty()) {
            Toast.makeText(this, "Enter total price and quantity.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double totalPrice = Double.parseDouble(totalPriceStr);
            double quantity = Double.parseDouble(quantityStr);

            if (totalPrice < 0 || quantity <= 0) {
                resultText = "Price must be non-negative and quantity must be positive.";
            } else {
                double perUnit = totalPrice / quantity;
                resultText = "Per unit cost: " + String.format("%.2f", perUnit) +
                        "\nTotal price: " + String.format("%.2f", totalPrice) +
                        "\nQuantity: " + String.format("%.2f", quantity);
            }
            textUnitPriceIndResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("UnitPriceInd Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextTotalPrice.setText("");
        editTextQuantity.setText("");
        resultText = "";
        textUnitPriceIndResult.setText("Per unit cost will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}