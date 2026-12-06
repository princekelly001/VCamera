package check.env;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.ScrollView;
import android.view.Gravity;

import androidx.appcompat.app.AppCompatActivity;

import check.env.databinding.ActivityMainBinding;

import java.io.File;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            // Initialize View Binding
            binding = ActivityMainBinding.inflate(
                    getLayoutInflater()
            );

            setContentView(binding.getRoot());

            // Get the TextView
            TextView tv = binding.sampleText;

            // Check internal application storage
            File filesDir = getFilesDir();

            String path = filesDir.getAbsolutePath();

            // Perform directory checks
            boolean javaExists = filesDir.exists();
            boolean javaIsDirectory = filesDir.isDirectory();
            boolean javaReadable = filesDir.canRead();
            boolean javaWritable = filesDir.canWrite();

            // Build results
            StringBuilder result = new StringBuilder();

            result.append("===== CHECK RESULT =====\n\n");

            result.append("Application: ")
                    .append(getApplicationInfo().packageName)
                    .append("\n\n");

            result.append("Files Directory:\n")
                    .append(path)
                    .append("\n\n");

            result.append("Directory Exists: ")
                    .append(javaExists)
                    .append("\n");

            result.append("Is Directory: ")
                    .append(javaIsDirectory)
                    .append("\n");

            result.append("Readable: ")
                    .append(javaReadable)
                    .append("\n");

            result.append("Writable: ")
                    .append(javaWritable)
                    .append("\n\n");

            result.append("===== FINAL STATUS =====\n");

            if (javaExists && javaIsDirectory) {
                result.append("SUCCESS: Storage directory is available.");
            } else {
                result.append("WARNING: Storage directory check failed.");
            }

            // Display results
            tv.setText(result.toString());

            tv.setTextIsSelectable(true);

            tv.setGravity(Gravity.START);

            tv.setTextSize(15);

        } catch (Exception e) {

            // Display application errors instead of silently failing
            if (binding != null && binding.sampleText != null) {
                binding.sampleText.setText(
                        "APPLICATION ERROR:\n" +
                        e.getClass().getSimpleName() +
                        "\n" +
                        e.getMessage()
                );
            }
        }
    }

    @Override
    protected void onDestroy() {
        binding = null;
        super.onDestroy();
    }
}
