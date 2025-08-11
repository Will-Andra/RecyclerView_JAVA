package com.example.recyclerview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MsgAdapter extends RecyclerView.Adapter<MsgAdapter.MsgAdapterViewHolder> {

    private final List<Mensagem> listaRecebida;

    public MsgAdapter(List<Mensagem> lista){
        this.listaRecebida = lista;
    };



    public class MsgAdapterViewHolder extends RecyclerView.ViewHolder {

        public TextView nomeText;
        public TextView mensagemText;
        public TextView horarioText;

        public MsgAdapterViewHolder(@NonNull View itemView) {
            super(itemView);

            nomeText = itemView.findViewById(R.id.text_nome);
            mensagemText = itemView.findViewById(R.id.text_msg);
            horarioText = itemView.findViewById(R.id.text_horario);
        }
    }


    @NonNull
    @Override
    public MsgAdapterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_view,parent,false);
        return new MsgAdapterViewHolder( view ) ;
    }

    @Override
    public void onBindViewHolder(@NonNull MsgAdapterViewHolder holder, int position) {

        Mensagem listaMsg = listaRecebida.get(position);
        holder.nomeText.setText(listaMsg.getNome());
        holder.mensagemText.setText(listaMsg.getMensagem());
        holder.horarioText.setText(listaMsg.getHorario());
    }

    @Override
    public int getItemCount() {
        return listaRecebida.size();
    }


}
