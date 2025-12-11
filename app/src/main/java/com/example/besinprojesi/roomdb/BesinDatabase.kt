package com.example.besinprojesi.roomdb

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.besinprojesi.model.Besin

@Database(entities = [Besin::class],version = 1)
abstract class BesinDatabase : RoomDatabase() {
    abstract fun besinDao() : BesinDAO

    //Data Race
    //Aşağıdaki Bu yapı Room Database’i tek bir instance olarak oluşturmak için kullanılan Singleton Pattern’dır.
    // Android projelerinde aynı anda iki farklı database oluşturmaya çalışılmasını engellemek için yazılır.

    //singıltın oluşturuyoeuz
    companion object{//Bu blok, sınıfa ait statik (nesne oluşturmadan erişilen) üyeleri içerir.
        //Yani BesinDatabase() sınıfından nesne üretmeden BesinDatabase(context) şeklinde erişilebilmesini sağlar.


        @Volatile
        //@Volatile:
        //
        //Çoklu thread ortamında (multi-thread) bu değişkenin diğer thread’ler tarafından yaptığı değişiklikleri görebilmesini sağlar.
        //
        //Eğer volatile olmazsa, bir thread değişikliği görmeyebilir → data race oluşur.
        //
        //👉 Amaç:
        //Birden fazla thread aynı anda database oluşturmaya çalışmasın.
        private var instance : BesinDatabase? = null
        //instance:
        //
        //Database'in tek örneğini (singleton instance) tutacak değişken.

        private val lock = Any()
        //Bu obje, synchronized içinde kilitlemek için kullanılır.
        //
        //Aynı anda sadece bir thread database oluşturabilsin diye.



        //Aşağıdaki fonksiyon Bu, sınıfı şu şekilde çağırabilmeni sağlar:
        //
        //val db = BesinDatabase(context)
        //
        //Bu kod Singleton oluşturma mekanizmasıdır ➝ Double-checked locking
        //Açıklayalım:
        //Açıklayalım:
        //
        //instance ?:
        //Eğer instance zaten varsa → direkt onu döner.
        //
        //synchronized(lock)
        //Eğer instance yoksa → kilitlenir, aynı anda sadece tek thread içeri girebilir.
        //
        //instance ?: databaseOlustur(context)
        //Kilit içinde tekrar kontrol edilir (double-check).
        //
        //Eğer yine yoksa → database oluşturulur.
        //
        //.also{}
        //Oluşturulan instance içeri set edilir.

        //Peki bu nasıl işliyor?
        //📌 1. instance ?: ... → “instance boş mu dolu mu?”
        //
        //Bu ifade:
        //
        //instance ?: ...
        //
        //
        //Şu demek:
        //
        //Eğer instance null değilse, direkt instance'ı döndür.
        //
        //Eğer instance null ise, : sağ tarafındaki kodu çalıştır.
        //
        //Yani burası:
        //
        //➡️ database daha önce oluşturulmuş mu?
        //— Evet → aynısını döndür
        //— Hayır → oluştur
        //
        //📌 2. synchronized(lock) { ... }
        //
        //Eğer instance boşsa, buraya girer.
        //
        //Ama burada amaç:
        //
        //Aynı anda iki thread database oluşturmaya kalkmasın!
        operator fun invoke(context : Context) = instance ?: synchronized(lock){
            instance ?: databaseOlustur(context).also{

            }
        }
        private fun databaseOlustur(context : Context) = Room.databaseBuilder(
            context.applicationContext,
            BesinDatabase::class.java,
            "BesinDatabase"
        ).build()
    }

}

//🧠 Kısaca Data Race nedir?
//
//Aynı veriye iki thread aynı anda erişip değiştiriyorsa, bu bir data race’tir.
//
//Bu kodda:
//
//Eğer aynı anda iki farklı thread database oluşturmaya çalışsaydı → uygulama çökebilirdi.
//
//Bu yüzden:
//
//@Volatile → değişikliği görünür yapar
//
//synchronized(lock) → tek thread'e izin verir
//
//instance ?: kontrolleri → gereksiz yere tekrar oluşturmayı engeller

//2️⃣ Singleton Pattern Nedir?
//
//Singleton, bir sınıfın uygulama boyunca sadece 1 tane instance oluşturulmasını sağlayan tasarım desenidir.
//
//Yani:
//
//"Bu sınıftan bir tane nesne olsun, herkes onu kullansın."
//
//Yeni nesne oluşturmak istenirse:
//
//❌ izin verilmez
//✔️ var olan tek nesne döndürülür
//
//❗ Neden Singleton Kullanılır?
//🎯 1. Tek bir global kaynak olması gereken durumlarda
//
//Örneğin:
//
//Room Database
//
//Retrofit client
//
//SharedPreferences helper
//
//Logging sistemi
//
//Cache yönetimi
//
//Bu bileşenlerin birden fazla kez oluşturulması:
//
//❌ Bellek şişmesi
//❌ Çakışmalar
//❌ Performans kayıpları
//❌ Veri tutarsızlığı
//
//gibi sorunlara yol açar.
//
//Bu yüzden tek bir instance yeterlidir → Singleton!
//
//✔️ Room Database Neden Singleton Olmalı?
//
//Room database’i tekrar tekrar oluşturmak çok maliyetlidir.
//
//Örneğin şöyle 3 farklı fragmentden database çağırırsan:
//
//BesinDatabase(context)
//BesinDatabase(context)
//BesinDatabase(context)
//
//
//Her seferinde yeni database oluşursa:
//
//❌ Çok fazla RAM kullanır
//❌ Disk erişimi artar
//❌ İşlemler çakışabilir
//❌ Performans düşer
//
//Bu yüzden:
//
//👉 Tüm uygulama boyunca tek bir database nesnesi (instance) olmalı.
//👉 İşte bunu sağlayan şey Singleton Pattern’dır.
//
//🧱 Singleton nasıl çalışır?
//
//Kısaca:
//
//object DatabaseProvider {
//    val db: MyDatabase by lazy {
//        MyDatabase()
//    }
//}
//
//
//Bu kod:
//
//MyDatabase()’i yalnızca 1 kere oluşturur.
//
//Sonraki tüm çağrılar aynı nesneyi döndürür.
//
//🔥 Kullanım Mantığı
//Uygulamadan bir yer database'i çağırıyor:
//val db = BesinDatabase(context)
//
//Kod bakıyor:
//
//Eğer instance var → onu döndür.
//
//Eğer instance yok → oluştur ve kaydet.
//
//Böylece uygulamanın neresinden çağırırsan çağır:
//
//👉 Hep tek database instance çalışır.
//
//🧠 Özet
//Kavram	Anlam	Ne İşe Yarar
//Instance	Bir sınıftan oluşturulmuş gerçek nesne	Programda kullanılan somut object
//Singleton Pattern	Bir sınıftan yalnızca 1 instance oluşturulmasını sağlayan tasarım deseni	Aynı nesnenin birden fazla oluşturulmasını engeller, kaynak tasarrufu sağlar
//✨ Kısa ve Net Özet (Akılda Kalsın)
//
//Instance = Nesne
//
//Singleton = O nesneden sadece 1 tane olacak!