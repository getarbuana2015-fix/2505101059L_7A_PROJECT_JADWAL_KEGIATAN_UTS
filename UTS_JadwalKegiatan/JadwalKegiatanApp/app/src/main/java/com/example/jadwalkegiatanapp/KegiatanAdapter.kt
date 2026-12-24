package com.example.jadwalkegiatanapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.jadwalkegiatanapp.databinding.ItemKegiatanBinding
import java.util.Locale

class KegiatanAdapter(
    private var listKegiatan: List<Kegiatan>,
    private val onEdit: (Kegiatan) -> Unit,
    private val onHapus: (Kegiatan) -> Unit
) : RecyclerView.Adapter<KegiatanAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemKegiatanBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemKegiatanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val k = listKegiatan[position]
        val waktuStr = String.format(
            Locale.getDefault(),
            "%02d/%02d/%d\n%02d:%02d",
            k.tanggal, k.bulan + 1, k.tahun, k.jam, k.menit
        )

        holder.binding.tvWaktu.text = waktuStr
        holder.binding.tvJudul.text = k.judul
        holder.binding.tvCatatan.text = k.catatan.ifEmpty { "Tidak ada catatan tambahan" }
        holder.binding.btnEdit.setOnClickListener { onEdit(k) }
        holder.binding.btnHapus.setOnClickListener { onHapus(k) }
    }

    override fun getItemCount(): Int = listKegiatan.size

    fun updateData(newList: List<Kegiatan>) {
        listKegiatan = newList
        notifyDataSetChanged()
    }
}