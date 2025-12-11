plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)

    id("com.google.gms.google-services")
    //Bu plugin, projenin Firebase hizmetleriyle düzgün şekilde iletişim kurmasını sağlar.


    //id ("kotlin-kapt")
    //kapt = Kotlin Annotation Processing Tool
    //Java dünyasındaki annotationProcessor’un Kotlin karşılığıdır.
    //
    //📌 Ne sağlıyor?
    //
    //Bazı kütüphaneler, çalışması için annotation processing kullanır.
    //Örneğin:
    //
    //Room
    //
    //Dagger / Hilt
    //
    //Glide
    //
    //Moshi
    //
    //DataBinding
    //
    //Retrofit’in bazı adapterleri
    //
    //Bu kütüphaneler, compile aşamasında ekstra sınıflar üretir.
    //Kotlin, bunları işlemek için kapt plugin’ine ihtiyaç duyar.


    id ("androidx.navigation.safeargs.kotlin")
    //Jetpack Navigation bileşenindeki Safe Args özelliğini aktif eder.
    //📌 Sağladığı faydalar:

    //Fragmentler veya Activity’ler arası geçiş yaparken:

    //❌ Kötü yöntem (yanlış yazılabilir)

    //val bundle = Bundle()
    //bundle.putString("username", "tarik")

    //✔️ Safe Args ile:
    //Navigation Graph’a yazarsın, o sana otomatik class oluşturur:

    //val action = HomeFragmentDirections.actionHomeToDetail("tarik")
    //findNavController().navigate(action)

    //📌 Avantajlar:
    //
    //Type-safe → yanlış tür yazma hatası ortadan kalkar.
    //
    //IDE autocomplete sağlar.
    //
    //Navigation grafikten otomatik sınıf üretir.
    //
    //📌 Nerede kullanılır?
    //
    //Navigation kullanılan modülde (genelde app) etkinleştirilir.

    id("com.google.devtools.ksp") version "2.0.21-1.0.25"

}

android {
    namespace = "com.example.besinprojesi"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.besinprojesi"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures{
        viewBinding = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.swiperefreshlayout)
    implementation(libs.androidx.fragment)
    implementation(libs.androidx.preference.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    val nav_version = "2.7.7"
    // Navigation
    implementation("androidx.navigation:navigation-fragment-ktx:$nav_version")
    implementation("androidx.navigation:navigation-ui-ktx:$nav_version")

    //Yerel veritabanına kayıt için yaptığımız bağımlılıklar
    val room_version = "2.6.1"

    implementation("androidx.room:room-runtime:$room_version")
    annotationProcessor ("androidx.room:room-compiler:$room_version")
    ksp("androidx.room:room-compiler:$room_version")


    //Rxjava ya benzer ama daha modern. Threading işlemleri için kullanıcaz
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.3.9")
    implementation ("androidx.room:room-ktx:$room_version")

    //MVVM mimarisi için kullanacağımız bağımlılıklar
    val lifecycle_version = "2.7.0"

    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycle_version")
    implementation("androidx.lifecycle:lifecycle-common-java8:$lifecycle_version")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:$lifecycle_version")

    //İnternete bir istek atmak ve gelen cevapları ele alabilmek için retrofit kullanıcaz
    val retrofitVersion = "2.8.1"
    implementation ("com.squareup.retrofit2:retrofit:$retrofitVersion")
    implementation ("com.squareup.retrofit2:converter-gson:$retrofitVersion")

    //picasso'nun bir benzeridir. Görselleri almak için kullanırız
    //Picasso ve Glide, Android uygulamalarında internetten veya cihazdan görsel
    // yüklemek için kullanılan iki popüler image loading (görsel yükleme) kütüphanesidir.
    //büyük projeler için glide daha iyidir
    val glideVersion = "4.11.0"
    implementation ("com.github.bumptech.glide:glide:$glideVersion")
}