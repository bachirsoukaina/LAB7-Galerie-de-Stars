package com.example.lab7_galerie_de_stars.screen999;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.SearchView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ShareCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab7_galerie_de_stars.R;
import com.example.lab7_galerie_de_stars.core999.CelebrityStore999;
import com.example.lab7_galerie_de_stars.display999.GalleryRenderer999;

public class GalleryScreen999 extends AppCompatActivity {

    private GalleryRenderer999 renderer999;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery999);

        RecyclerView rv999 = findViewById(R.id.rv999);
        rv999.setLayoutManager(new LinearLayoutManager(this));
        renderer999 = new GalleryRenderer999(this, CelebrityStore999.getStore999().listAll999());
        rv999.setAdapter(renderer999);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu999, menu);
        MenuItem searchItem = menu.findItem(R.id.action_search999);
        SearchView sv = (SearchView) searchItem.getActionView();

        sv.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override public boolean onQueryTextSubmit(String q) { return true; }
            @Override public boolean onQueryTextChange(String t) {
                if (renderer999 != null) renderer999.getFilter().filter(t);
                return true;
            }
        });
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_share999) {
            ShareCompat.IntentBuilder
                    .from(this)
                    .setType("text/plain")
                    .setChooserTitle("Share StarVault999")
                    .setText("Check out StarVault999 - the celebrity gallery app! *")
                    .startChooser();
        }
        return super.onOptionsItemSelected(item);
    }
}
