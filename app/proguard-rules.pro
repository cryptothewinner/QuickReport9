# Hilt/Dagger genelde ekstra kurala ihtiyaç duymaz, ama güvenli birkaç kural:
-dontwarn javax.inject.**
-keep class dagger.hilt.** { *; }
-keep class dagger.internal.** { *; }
-keep class javax.inject.** { *; }

# Retrofit/Gson modelleri (örnek – gerekirse aç):
# -keep class com.quickreport.** { *; }
