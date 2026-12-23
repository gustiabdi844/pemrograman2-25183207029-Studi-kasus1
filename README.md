# pemrograman2-25183207029-Studi-kasus1
**Nama:** muhammad abdi    
**NPM:** 25183207029 
**Program Studi:** pendidikan teknologi informasi 3A  

Cara Menjalankan Program
1. Buka folder project menggunakan VS Code.
2. Buka Terminal.
3. Compile program dengan perintah:
   javac *.java
4. Jalankan program:
   java Main
5. Hasil program akan ditampilkan pada Terminal.

Screenshot Output
<img width="752" height="412" alt="Screenshot 2026-12-23 065400" src="https://github.com/user-attachments/assets/c8935d18-3187-418c-bad9-469ee6ca4a71" />

1. Mengapa class Kendaraan dibuat abstract? Apa yang terjadi jika Anda menulis new Kendaraan(...)?
2. Apa keuntungan menyimpan Mobil dan Motor dalam satu list bertipe Kendaraan?
  Jawaban
Class Kendaraan dibuat sebagai abstract class karena berfungsi sebagai class induk yang menjadi dasar bagi class Mobil dan Motor. Class ini menyediakan atribut dan method umum yang dimiliki oleh setiap kendaraan, seperti plat nomor, merek, tarif per hari, dan method tampilkanInfo().

Selain itu, abstract class memungkinkan adanya abstract method hitungBiayaSewa(int hari) yang wajib diimplementasikan oleh setiap subclass sesuai dengan aturan perhitungan biaya sewanya.

Jika kita menuliskan new Kendaraan(...), program akan mengalami compilation error karena abstract class tidak dapat dibuat menjadi objek secara langsung. Objek hanya dapat dibuat dari class turunan yang telah mengimplementasikan abstract method tersebut.
2.Keuntungan menyimpan objek Mobil dan Motor dalam satu list bertipe Kendaraan adalah program menjadi lebih sederhana, fleksibel, dan mudah dikembangkan.

Dengan menggunakan konsep polymorphism, objek dari class Mobil dan Motor dapat disimpan dalam satu list yang sama karena keduanya merupakan turunan dari class Kendaraan.

Program juga dapat menggunakan perulangan untuk memanggil method hitungBiayaSewa() pada setiap objek tanpa harus membedakan jenis kendaraannya secara manual. Java akan menjalankan implementasi method sesuai dengan objek yang digunakan.

Dengan demikian, pengelolaan data kendaraan dan perhitungan total biaya sewa menjadi lebih efisien serta memudahkan penambahan jenis kendaraan baru di kemudian hari.
