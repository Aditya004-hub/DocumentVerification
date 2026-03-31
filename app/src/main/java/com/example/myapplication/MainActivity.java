package com.example.myapplication;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageButton uploadImageButton, verifyImageButton;
    Button uploadButton, verifyButton;

    Uri selectedFileUri = null;

    boolean isUploadMode = false;
    boolean isVerifyMode = false;

    ActivityResultLauncher<String> filePicker =
            registerForActivityResult(new ActivityResultContracts.GetContent(),
                    uri -> {
                        if (uri != null) {
                            selectedFileUri = uri;
                            Toast.makeText(this, "File Selected", Toast.LENGTH_SHORT).show();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        uploadImageButton = findViewById(R.id.uploadButton);
        verifyImageButton = findViewById(R.id.verifyImageButton);

        uploadButton = findViewById(R.id.uploadTextButton);
        verifyButton = findViewById(R.id.verifyButton);

        // SELECT FILE FOR UPLOAD
        uploadImageButton.setOnClickListener(v -> {
            isUploadMode = true;
            isVerifyMode = false;
            filePicker.launch("*/*");
        });

        // SELECT FILE FOR VERIFY
        verifyImageButton.setOnClickListener(v -> {
            isUploadMode = false;
            isVerifyMode = true;
            filePicker.launch("*/*");
        });

        // UPLOAD BUTTON
        uploadButton.setOnClickListener(v -> {

            if (selectedFileUri == null) {
                Toast.makeText(this, "Please select a file first", Toast.LENGTH_SHORT).show();
                return;
            }

            String fileHash = HashUtil.generateHash(selectedFileUri.toString());

            Block block = new Block(fileHash, BlockChain.getLastHash());
            BlockChain.addBlock(block);

            Toast.makeText(this,
                    "Certificate Uploaded to Blockchain",
                    Toast.LENGTH_LONG).show();
        });

        // VERIFY BUTTON
        verifyButton.setOnClickListener(v -> {

            if (selectedFileUri == null) {
                Toast.makeText(this, "Please select a file first", Toast.LENGTH_SHORT).show();
                return;
            }

            String fileHash = HashUtil.generateHash(selectedFileUri.toString());

            boolean result = BlockChain.verifyDocument(fileHash);

            if (result) {
                Toast.makeText(this,
                        "✅ Certificate Verified",
                        Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this,
                        "❌ Certificate Not Found",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
