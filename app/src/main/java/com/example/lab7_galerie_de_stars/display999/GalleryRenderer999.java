package com.example.lab7_galerie_de_stars.display999;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.lab7_galerie_de_stars.R;
import com.example.lab7_galerie_de_stars.core999.CelebrityStore999;
import com.example.lab7_galerie_de_stars.entity999.Celebrity999;

import de.hdodenhof.circleimageview.CircleImageView;

import java.util.ArrayList;
import java.util.List;

public class GalleryRenderer999 extends RecyclerView.Adapter<GalleryRenderer999.CelebHolder999>
        implements Filterable {

    private final Context ctx999;
    private final List<Celebrity999> masterList999;
    private List<Celebrity999> visibleList999;
    private final StarFilter999 filter999;

    public GalleryRenderer999(Context ctx999, List<Celebrity999> list) {
        this.ctx999         = ctx999;
        this.masterList999  = list;
        this.visibleList999 = new ArrayList<>(list);
        this.filter999      = new StarFilter999(this);
    }

    @NonNull
    @Override
    public CelebHolder999 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx999).inflate(R.layout.card_celeb999, parent, false);
        return new CelebHolder999(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CelebHolder999 holder, int pos) {
        Celebrity999 c = visibleList999.get(pos);
        holder.nameLbl999.setText(c.getFullName999().toUpperCase());
        holder.scoreBar999.setRating(c.getScore999());
        holder.idLbl999.setText(String.valueOf(c.getCid999()));

        Glide.with(ctx999)
                .load(c.getPhotoUrl999())
                .apply(new RequestOptions()
                        .circleCrop()
                        .placeholder(R.drawable.ic_launcher_background))
                .into(holder.avatar999);

        holder.itemView.setOnClickListener(v -> openEditDialog999(pos));
    }

    private void openEditDialog999(int pos) {
        View popup = LayoutInflater.from(ctx999).inflate(R.layout.popup_score999, null, false);
        CircleImageView popImg = popup.findViewById(R.id.popImg999);
        RatingBar       popBar = popup.findViewById(R.id.popRatingBar999);
        TextView        popId  = popup.findViewById(R.id.popId999);

        Celebrity999 picked = visibleList999.get(pos);
        Glide.with(ctx999)
                .load(picked.getPhotoUrl999())
                .apply(new RequestOptions().circleCrop())
                .into(popImg);
        popBar.setRating(picked.getScore999());
        popId.setText(String.valueOf(picked.getCid999()));

        new AlertDialog.Builder(ctx999)
                .setTitle("Edit Score")
                .setMessage("Drag the bar to update the rating:")
                .setView(popup)
                .setPositiveButton("Save", (dialog, which) -> {
                    int id = Integer.parseInt(popId.getText().toString());
                    Celebrity999 target = CelebrityStore999.getStore999().lookupById999(id);
                    if (target != null) {
                        target.setScore999(popBar.getRating());
                        CelebrityStore999.getStore999().editEntry999(target);
                        notifyItemChanged(pos);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public int getItemCount() { return visibleList999.size(); }

    @Override
    public Filter getFilter() { return filter999; }

    public static class CelebHolder999 extends RecyclerView.ViewHolder {
        CircleImageView avatar999;
        TextView        nameLbl999;
        TextView        idLbl999;
        RatingBar       scoreBar999;

        public CelebHolder999(View v) {
            super(v);
            avatar999   = v.findViewById(R.id.avatar999);
            nameLbl999  = v.findViewById(R.id.nameLbl999);
            idLbl999    = v.findViewById(R.id.idLbl999);
            scoreBar999 = v.findViewById(R.id.scorebar999);
        }
    }

    public class StarFilter999 extends Filter {
        private final RecyclerView.Adapter<?> adapter999;

        public StarFilter999(RecyclerView.Adapter<?> a) { this.adapter999 = a; }

        @Override
        protected FilterResults performFiltering(CharSequence query) {
            List<Celebrity999> out = new ArrayList<>();
            if (query == null || query.length() == 0) {
                out.addAll(masterList999);
            } else {
                String pattern = query.toString().toLowerCase().trim();
                for (Celebrity999 c : masterList999)
                    if (c.getFullName999().toLowerCase().startsWith(pattern))
                        out.add(c);
            }
            FilterResults fr = new FilterResults();
            fr.values = out;
            fr.count  = out.size();
            return fr;
        }

        @Override
        @SuppressWarnings("unchecked")
        protected void publishResults(CharSequence q, FilterResults fr) {
            visibleList999 = (List<Celebrity999>) fr.values;
            adapter999.notifyDataSetChanged();
        }
    }
}
