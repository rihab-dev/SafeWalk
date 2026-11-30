package tn.isetr.safewalk.data


import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class LocationRepository(context: Context) {
    // (1) Connexion au service de localisation du téléphone
    private val client = LocationServices.getFusedLocationProviderClient(context) //API de Google Play Services qui combine GPS + Wi-Fi + antennes

    @SuppressLint("MissingPermission") // la permission est vérifiée côté UI
    suspend fun getCurrentLocation(): Location? = //demande une position unique, fraîche
        suspendCancellableCoroutine { cont ->
            val cts = CancellationTokenSource()
            // (2) ICI : demande au capteur GPS de lire la position
            client.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, cts.token) //PRIORITY_HIGH_ACCURACY : précision maximale (GPS)
                .addOnSuccessListener { cont.resume(it) }
                .addOnFailureListener { cont.resume(null) }
            cont.invokeOnCancellation { cts.cancel() }
        }
}