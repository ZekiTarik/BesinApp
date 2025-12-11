package com.example.besinprojesi.view

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.besinprojesi.adapter.BesinRecyclerAdapter
import com.example.besinprojesi.databinding.FragmentBesinListeBinding
import com.example.besinprojesi.model.Besin
import com.example.besinprojesi.service.BesinAPI
import com.example.besinprojesi.viewmodal.BesinListesiViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

class BesinListeFragment : Fragment() {

    //https://raw.githubusercontent.com/atilsamancioglu/BTK20-JSONVeriSeti/refs/heads/master/besinler.json

    private var _binding: FragmentBesinListeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel : BesinListesiViewModel
    private val besinRecyclerAdapter = BesinRecyclerAdapter(arrayListOf())



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?

        //1. inflater: LayoutInflater
        //
        //Bu, XML layout’unu View’a dönüştüren nesnedir.

        //2. container: ViewGroup?
        //
        //Bu, fragment’in yerleştirileceği ebeveyn (parent) layout'tur.
        //
        //Örnek:
        //
        //Activity içinde bir FrameLayout varsa ve fragment buraya ekleniyorsa, container o FrameLayout’tur.
        //
        //Inflater XML’den View oluştururken bu container’ı kullanarak:
        //
        //LayoutParams (genişlik, yükseklik, margin) ayarlarını bağlar
        //
        //Parent’a göre nasıl davranacağını belirler
        //
        //🟢 Kısaca:
        //
        //"Bu fragment’ın içine oturacağı kutu/çerçeve."

        //3. savedInstanceState: Bundle?
        //
        //Fragment’ın daha önceki durumunu saklayan bir kutudur.
        //
        //Eğer:
        //
        //Ekran döndüyse
        //
        //Fragment yeniden oluşturulduysa
        //
        //Process öldürülüp tekrar açıldıysa
        //
        //Bu kutuda eski değerler bulunur.
        //
        //Örn:
        //
        //Kullanıcı bir şey seçmişti
        //
        //Scroll pozisyonu vardı
        //
        //Bir form doldurmuştu
        //
        //Bu bilgiler burada olur.
        //
        //🟢 Kısaca:
        //
        //"Fragment’ın eski halini (state) geri getirmek için kullanılan veri paketi."
    ): View? {
        _binding = FragmentBesinListeBinding.inflate(inflater, container, false)
        val view = binding.root
        return view

        //📌 Inflater Nedir?
        //
        //Android’de XML ile yazdığın bir layout dosyasını gerçek bir View nesnesine çevirmek için kullanılan mekanizmadır.
        //Yani:
        //
        //➡️ XML dosyası = sadece bir tasarım tanımıdır
        //➡️ Inflater = bu tasarımı canlı bir View objesi haline getirir.

        //XML = Tasarımın yazıldığı dosyadır
        //View = Ekranda görünen gerçek nesnedir.
        //Android'in hafızada oluşturduğu, dokunabildiğin, tıklayabildiğin, programda erişebildiğin canlı nesne.

        //Nasıl oluşuyor?
        //
        //XML → Inflater → View
        //
        //LayoutInflater XML dosyasını okuyup gerçek View nesnelerini oluşturur.

        //📄 XML = Bir evin mimari çizimi
        //🧱 View = O çizime göre yapılmış gerçek ev

        //📌 Neden “Inflate” deniyor?
        //
        //Kelime anlamı:
        //
        //inflate = şişirmek (balon şişirmek gibi)
        //
        //XML dosyası “boş bir kalıp” gibi.
        //
        //inflater bu kalıbı doldurup gerçek bir nesne haline getiriyor.
        //
        //Bu yüzden “layoutu şişirmek (inflate etmek)” denir.
        //
        //📌 Çok kısa özet
        //
        //XML tasarımını alıp gerçek View objelerine çevirir.
        //
        //Fragment, Adapter, Dialog gibi yerlerde kullanılır.
        //
        //Android’in tasarım → görünür ekran dönüşüm mekanizmasıdır.



        //✅ ViewHolder Nedir? (En Basit Tanım)
        //
        //RecyclerView içinde her bir satır (row) için:
        //
        //XML ile bir tasarım oluşturursun
        //
        //Bu satırdaki elemanlara (TextView, ImageView, vb.) erişmen gerekir
        //
        //Eğer her tıklamada, her scroll’da tekrar findViewById yaparsan uygulama aşırı yavaşlar.
        //
        //👉 ViewHolder bu sorunu çözer.
        //Her satırdaki view'lar bir kere bulunur ve hafızada tutulur.
        //
        //🔍 Daha teknik bir tanım
        //
        //ViewHolder, RecyclerView’da tek bir satıra ait:
        //
        //XML’den oluşturulmuş View’ları tutan
        //
        //Bu View’lara erişimi kolaylaştıran
        //
        //Performansı artıran
        //
        //bir konteyner sınıftır.
        //
        //RecyclerView.Adapter içinde yer alır ve şöyle görünür:
        //
        //class PostHolder(val binding: RecyclerRowBinding) : RecyclerView.ViewHolder(binding.root)

        //🧠 Basit bir benzetme
        //📄 XML → satırın çizimi
        //🧱 View → satırın gerçek hali
        //📦 ViewHolder → satırın içindeki elemanları saklayan kutu
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[BesinListesiViewModel::class.java]
        viewModel.refreshData()

        binding.besinRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.besinRecyclerView.adapter = besinRecyclerAdapter

        binding.swipeRefreshLayout.setOnRefreshListener {
            binding.besinRecyclerView.visibility = View.GONE
            binding.besinRecyclerView.visibility = View.GONE
            binding.besinYukleniyor.visibility = View.VISIBLE
            viewModel.refreshDataFromInternet()
            binding.swipeRefreshLayout.isRefreshing = false
        }
        observeLiveData()
    }

    private fun observeLiveData(){
        viewModel.besinler.observe(viewLifecycleOwner){
            //adapter
            besinRecyclerAdapter.besinListesiniGuncelle(it)
            binding.besinRecyclerView.visibility = View.VISIBLE
        }

        viewModel.besinHataMesaji.observe(viewLifecycleOwner){
            if(it){
                binding.besinHataMesaji.visibility = View.VISIBLE
                binding.besinRecyclerView.visibility = View.GONE
            }
            else{
                binding.besinHataMesaji.visibility = View.GONE
            }
        }

        viewModel.besinYukleniyor.observe(viewLifecycleOwner){
            if(it){
                binding.besinHataMesaji.visibility = View.GONE
                binding.besinRecyclerView.visibility = View.GONE
                binding.besinYukleniyor.visibility = View.VISIBLE
            }
            else{
                binding.besinYukleniyor.visibility = View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}