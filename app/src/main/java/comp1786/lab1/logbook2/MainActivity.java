package comp1786.lab1.logbook2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ImageView imageViewDisplay;
    private Button btnBack;
    private Button btnForward;
    private List<Integer> imageList;
    private int currentImageIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageViewDisplay = findViewById(R.id.imageViewDisplay);
        btnBack = findViewById(R.id.btnBack);
        btnForward = findViewById(R.id.btnForward);

        initializeImageList();
        updateImage();

        btnForward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentImageIndex++;
                if (currentImageIndex >= imageList.size()) {
                    currentImageIndex = 0;
                }
                updateImage();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentImageIndex--;
                if (currentImageIndex < 0) {
                    currentImageIndex = imageList.size() - 1;
                }
                updateImage();
            }
        });
    }

    private void initializeImageList() {
        imageList = new ArrayList<>();
        imageList.add(R.drawable.image1);
        imageList.add(R.drawable.image2);
        imageList.add(R.drawable.image3);

    }

    private void updateImage() {
        if (!imageList.isEmpty()) {
            imageViewDisplay.setImageResource(imageList.get(currentImageIndex));
        }
    }
}
