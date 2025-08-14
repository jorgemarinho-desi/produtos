package com.example.meuaplicativo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Locale;

public class ProdutoAdapter extends ArrayAdapter<Produto> {

    // Construtor Corrigido
    public ProdutoAdapter(@NonNull Context context, @NonNull List<Produto> produtos) {
        super(context, 0, produtos);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_produto, parent, false);
        }


        Produto produtoAtual = getItem(position);


        TextView txtNome = convertView.findViewById(R.id.txtNomeProduto);
        TextView txtPreco = convertView.findViewById(R.id.txtPrecoProduto);
        TextView txtQuantidade = convertView.findViewById(R.id.txtQuantidadeProduto);



        if (produtoAtual != null) {
            txtNome.setText(produtoAtual.getNome());

            String precoFormatado = String.format(new Locale("pt", "BR"), "R$ %.2f", produtoAtual.getPreco());
            txtPreco.setText(precoFormatado);

            String quantidadeFormatada = "Qtd: " + produtoAtual.getQuantidade();
            txtQuantidade.setText(quantidadeFormatada);
        }


        return convertView;
    }
}