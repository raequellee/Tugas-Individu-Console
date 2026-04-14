import java.util.Scanner

// 3. CLASS BIASA (Dengan Custom Setter dan Getter)
class Kategori(namaAwal: String) {
    var nama: String = namaAwal
        get() = field.uppercase() // Custom Getter: Selalu mengembalikan huruf besar
        set(value) {
            // Custom Setter: Jika kosong, otomatis diisi "UMUM"
            field = if (value.isNotBlank()) value else "UMUM"
        }
}

// 3. DATA CLASS
data class Barang(
    // 1. IMMUTABLE (val): ID tidak boleh berubah setelah dibuat
    val id: String,
    // 1. MUTABLE (var): Nama dan kategori bisa diubah (Edit)
    var nama: String,
    var kategori: Kategori,
    // 2. NULLABLE TYPE (Int?): Harga bisa null jika barang belum dinilai
    var harga: Int? = null
)

fun main() {
    val scanner = Scanner(System.`in`)

    // ARRAYLIST (Data tidak persistence, sesuai syarat dosen)
    val daftarBarang = ArrayList<Barang>()

    // IMMUTABLE LIST (val): Untuk daftar menu agar tidak bisa diubah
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
        // Menampilkan menu
        for (i in menu.indices) {
            println("${i + 1}. ${menu[i]}")
        }
        print("Pilih menu (1-6): ")

        // 2. NULL SAFETY: Menangani input null dari user
        val pilihan: String? = readlnOrNull()

        when (pilihan) {
            "1" -> { // TAMBAH DATA
                print("Masukkan ID Barang: ")
                val id = readlnOrNull() ?: ""
                print("Masukkan Nama Barang: ")
                val nama = readlnOrNull() ?: ""
                print("Masukkan Kategori: ")
                val kategoriInput = readlnOrNull() ?: ""

                print("Masukkan Harga (Kosongkan/Enter jika tidak ada): ")
                val hargaInput = readlnOrNull()
                // 2. NULL SAFETY: Coba convert ke Int, jika gagal jadikan null
                val harga: Int? = hargaInput?.toIntOrNull()

                val kategoriBaru = Kategori(kategoriInput)
                daftarBarang.add(Barang(id, nama, kategoriBaru, harga))
                println(">>> Data berhasil ditambahkan!")
            }

            "2" -> { // LIST DATA
                println("\n--- DAFTAR BARANG ---")
                if (daftarBarang.isEmpty()) {
                    println("Data masih kosong.")
                } else {
                    daftarBarang.forEach {
                        println("[${it.id}] ${it.nama} - Kategori: ${it.kategori.nama}")
                    }
                }
            }

            "3" -> { // EDIT DATA
                print("Masukkan ID Barang yang mau diedit: ")
                val idCari = readlnOrNull()

                // 2. NULL SAFETY: Mencari barang, bisa mengembalikan null jika tidak ketemu
                val barangDitemukan: Barang? = daftarBarang.find { it.id == idCari }

                if (barangDitemukan != null) {
                    print("Nama Baru (Sebelumnya: ${barangDitemukan.nama}): ")
                    val namaBaru = readlnOrNull()
                    if (!namaBaru.isNullOrBlank()) barangDitemukan.nama = namaBaru

                    print("Kategori Baru (Sebelumnya: ${barangDitemukan.kategori.nama}): ")
                    val katBaru = readlnOrNull()
                    if (!katBaru.isNullOrBlank()) barangDitemukan.kategori.nama = katBaru

                    print("Harga Baru (Sebelumnya: ${barangDitemukan.harga ?: "Kosong"}): ")
                    val hargaBaru = readlnOrNull()
                    if (!hargaBaru.isNullOrBlank()) barangDitemukan.harga = hargaBaru.toIntOrNull()

                    println(">>> Data berhasil diupdate!")
                } else {
                    println(">>> Error: Barang dengan ID $idCari tidak ditemukan.")
                }
            }

            "4" -> { // HAPUS DATA
                print("Masukkan ID Barang yang mau dihapus: ")
                val idHapus = readlnOrNull()
                val isRemoved = daftarBarang.removeIf { it.id == idHapus }

                if (isRemoved) println(">>> Data berhasil dihapus!")
                else println(">>> Error: Data tidak ditemukan.")
            }

            "5" -> { // SHOW DATA (KEY, VALUE)
                print("Masukkan ID Barang untuk melihat detail: ")
                val idDetail = readlnOrNull()
                val barangDetail = daftarBarang.find { it.id == idDetail }

                // 2. NULL SAFETY: Menggunakan scope function let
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

            "6" -> { // KELUAR
                isRunning = false
                println("Keluar dari program. Terima kasih!")
            }

            else -> println(">>> Pilihan tidak valid, silakan coba lagi.")
        }
    }
}