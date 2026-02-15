## 🚀 Kullanılan Temel Kavramlar

### 🔹 Coroutines 
Thread'leri bloklamadan arka plan işlemlerini yönetmemizi sağlar.

### 🔹 Suspend Functions
Fonksiyonu thread'i kilitlemeden askıya alır. İşlem bittiğinde coroutine kaldığı yerden devam eder.

### 🔹 Launch vs Async
- **Launch:** Bir sonuç döndürmez. UI güncelleme gibi yap ve geç işleri içindir.
- **Async:** Bir sonuç döndürür. `await()` ile sonuç beklenir. Paralel veri çekme işlemleri için idealdir.

### 🔹 ViewModelScope & Structured Concurrency
Android yaşam döngüsüne (Lifecycle) tam uyumludur. ViewModel temizlendiğinde (`onCleared`), içerideki tüm işler otomatik iptal edilir; böylece **Memory Leak** oluşumu engellenir.
