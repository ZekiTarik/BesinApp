// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    //com.android.application plugin'ini (Android uygulama plugin'i) projeye tanıtıyor,
    // ama root seviyede aktif etmiyor.
    //Sürüm numarası ve plugin kimliğini merkezi tutmak için. Böylece sürümü tek
    // yerde güncellersiniz, bütün modüller otomatik olarak aynı versiyonu kullanır.

    //apply false ne demek?
    //
    //Bu satır plugin'i root proje için kaydeder ama root' da uygulamaz.
    // Alt modüller (app module gibi) istediklerinde bu alias'ı kullanarak
    // plugin'i plugins { alias(libs.plugins.android.application) } şeklinde uygulayabilirler.



    alias(libs.plugins.kotlin.android) apply false
    //Kotlin Android plugin'ini merkezi olarak tanımlar; modüllerde kullanılmak üzere hazırlar.



    id("com.google.gms.google-services") version "4.4.4" apply false
    //Firebase/Google hizmetleri için gereken Gradle plugin'ini proje genelinde tanımlar,
    // ama yalnızca ihtiyaç duyulan modülde uygulanmasını sağlar.
    //apply false
    //
    //Root'ta aktif etmez. Normalde bu plugin modül (çoğunlukla :app) içinde apply plugin:
    // "com.google.gms.google-services" (Groovy) veya Kotlin DSL ile plugins { id("com.google.gms.google-services") }
    // şeklinde uygulanır — ancak birçok proje bu plugin'i sadece :app modülünde en sona ekler (build tamamlandıktan sonra çalışması gerektiği için).



    id("androidx.navigation.safeargs.kotlin") version "2.7.7" apply false
    //Navigation için type-safe argüman jeneratörünü projeye tanımlar, modülde gerektiğinde kullanılır.

}