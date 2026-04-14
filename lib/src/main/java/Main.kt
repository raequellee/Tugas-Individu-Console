import java.util.Scanner

class Kategori(namaAwal: String) {
    var nama: String = namaAwal
        get() = field.uppercase()
        set(value) {
            field = if (value.isNotBlank()) value else "UMUM"
        }
}

data class Barang(
    val id: String,
    var nama: String,
    var kategori: Kategori,
    var harga: Int? = null
)

fun main() {
    val scanner = Scanner(System.`in`)

    val daftarBarang = ArrayList<Barang>()

    val menu = listOf(
        "Tambah Data",
        "List Data",
        "Edit Data",
        "Hapus Data",
        "Show Data Detail (Key, Value)",
        "Keluar"
    )

    var isRunning = true

    while (isRunning) {
        println("\n=== SISTEM INVENTARIS CONSOLE ===")
        for (i in menu.indices) {
            println("${i + 1}. ${menu[i]}")
        }
        print("Pilih menu (1-6): ")

        val pilihan: String? = readlnOrNull()

        when (pilihan) {
            "1" -> {
                print("Masukkan ID Barang: ")
                val id = readlnOrNull() ?: ""
                print("Masukkan Nama Barang: ")
                val nama = readlnOrNull() ?: ""
                print("Masukkan Kategori: ")
                val kategoriInput = readlnOrNull() ?: ""

                print("Masukkan Harga (Kosongkan/Enter jika tidak ada): ")
                val hargaInput = readlnOrNull()
                val harga: Int? = hargaInput?.toIntOrNull()

                val kategoriBaru = Kategori(kategoriInput)
                daftarBarang.add(Barang(id, nama, kategoriBaru, harga))
                println(">>> Data berhasil ditambahkan!")
            }

            "2" -> {
                println("\n--- DAFTAR BARANG ---")
                if (daftarBarang.isEmpty()) {
                    println("Data masih kosong.")
                } else {
                    daftarBarang.forEach {
                        println("[${it.id}] ${it.nama} - Kategori: ${it.kategori.nama}")
                    }
                }
            }

            "3" -> {
                print("Masukkan ID Barang yang mau diedit: ")
                val idCari = readlnOrNull()

                val barangDitemukan: Barang? = daftarBarang.find { it.id == idCari }

                if (barangDitemukan != null) {
                    println("Nama Baru (Sebelumnya: ${barangDitemukan.nama}): ")
                    val namaBaru = readlnOrNull()
                    if (!namaBaru.isNullOrBlank()) barangDitemukan.nama = namaBaru

                    println("Kategori Baru (Sebelumnya: ${barangDitemukan.kategori.nama}): ")
                    val katBaru = readlnOrNull()
                    if (!katBaru.isNullOrBlank()) barangDitemukan.kategori.nama = katBaru

                    println("Harga Baru (Sebelumnya: ${barangDitemukan.harga ?: "Kosong"}): ")
                    val hargaBaru = readlnOrNull()
                    if (!hargaBaru.isNullOrBlank()) barangDitemukan.harga = hargaBaru.toIntOrNull()

                    println(">>> Data berhasil diupdate!")
                } else {
                    println(">>> Error: Barang dengan ID $idCari tidak ditemukan.")
                }
            }

            "4" -> {
                print("Masukkan ID Barang yang mau dihapus: ")
                val idHapus = readlnOrNull()
                val isRemoved = daftarBarang.removeIf { it.id == idHapus }

                if (isRemoved) println(">>> Data berhasil dihapus!")
                else println(">>> Error: Data tidak ditemukan.")
            }

            "5" -> {
                print("Masukkan ID Barang untuk melihat detail: ")
                val idDetail = readlnOrNull()
                val barangDetail = daftarBarang.find { it.id == idDetail }

                barangDetail?.let {
                    println("\n--- DETAIL DATA ---")
                    println(String.format("%-15s : %s", "Key ID", it.id))
                    println(String.format("%-15s : %s", "Key Nama", it.nama))
                    println(String.format("%-15s : %s", "Key Kategori", it.kategori.nama))
                    println(String.format("%-15s : %s", "Key Harga", it.harga ?: "Tidak memiliki harga (Null)"))
                } ?: run {
                    println(">>> Error: Barang tidak ditemukan.")
                }
            }

            "6" -> {
                isRunning = false
                println("Keluar dari program. Terima kasih!")
            }

            else -> println(">>> Pilihan tidak valid, silakan coba lagi.")
        }
    }
}