package br.guilherme.listatarefas.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.guilherme.listatarefas.R
import br.guilherme.listatarefas.model.Filme

class FilmeAdapter(private val filmes: List<Filme>) :
    RecyclerView.Adapter<FilmeAdapter.ViewHolder>() {
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txvNomeF: TextView = itemView.findViewById(R.id.txv_nome_filme)
        val txvNomeD: TextView = itemView.findViewById(R.id.txv_nome_diretor)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_filme, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val filme = filmes[position]
        holder.txvNomeF.text = filme.nomeFilme
        holder.txvNomeD.text = filme.diretorFilme
    }

    override fun getItemCount(): Int {
        return filmes.size
    }







}