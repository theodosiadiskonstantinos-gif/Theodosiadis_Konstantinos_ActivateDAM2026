package com.example.sem4_tema;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ActivityLista extends AppCompatActivity {

    private ArrayList<TikTok> receivedList;
    private TikTokAdapter adapter;

    private ActivityResultLauncher<Intent> editLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    TikTok updatedTikTok = result.getData().getParcelableExtra("NEW_TIKTOK");
                    int index = result.getData().getIntExtra("EDIT_INDEX", -1);

                    if (updatedTikTok != null && index != -1) {
                        receivedList.set(index, updatedTikTok);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, "Video updated!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        ListView lvTikToks = findViewById(R.id.lvTikToks);

        Intent intent = getIntent();
        receivedList = intent.getParcelableArrayListExtra("object_list");

        if (receivedList == null) {
            receivedList = new ArrayList<>();
        }

        TikTokDao dao = TikTokDatabase.getInstance(getApplicationContext()).tikTokDao();

        receivedList.addAll(dao.getAll());

        if (!receivedList.isEmpty()) {
            TikTok found = dao.getByCreator(receivedList.get(0).getCreatorName());
            if (found != null) {
                Toast.makeText(this, "Found in DB: " + found.getCreatorName(), Toast.LENGTH_SHORT).show();
                found.setRating(5.0f);
                dao.update(found);
            }
        }

        dao.deleteLowRating(1.0f);

        lvTikToks.setOnItemLongClickListener((parent, view, position, id) -> {
            TikTok toDelete = receivedList.get(position);
            dao.delete(toDelete);
            receivedList.remove(position);
            adapter.notifyDataSetChanged();
            Toast.makeText(ActivityLista.this, "Deleted from DB", Toast.LENGTH_SHORT).show();
            return true;
        });

        adapter = new TikTokAdapter(this, receivedList);
        lvTikToks.setAdapter(adapter);

        lvTikToks.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                TikTok selectedItem = receivedList.get(position);

                Intent editIntent = new Intent(ActivityLista.this, ActivityNoua.class);
                editIntent.putExtra("EDIT_TIKTOK", selectedItem);
                editIntent.putExtra("EDIT_INDEX", position);
                editLauncher.launch(editIntent);
            }
        });

        lvTikToks.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                receivedList.remove(position);
                adapter.notifyDataSetChanged();
                Toast.makeText(ActivityLista.this, "Video deleted!", Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }
}
