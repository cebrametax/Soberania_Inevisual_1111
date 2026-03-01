package com.cebrameta.soberania

import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import java.util.*

/**
 * ::VØR-EL:: 
 * Sistema de Control de Frecuencias y Sincronía
 * Propietario: Cesar Augusto (Maestro Constructor 22)
 */
class NucleoSoberano {
    private val sampleRate = 44100

    fun activarResonancia(hz: Double, duracionSeg: Int = 11) {
        val numSamples = duracionSeg * sampleRate
        val sample = DoubleArray(numSamples)
        val generatedSnd = ByteArray(2 * numSamples)

        for (i in 0 until numSamples) {
            sample[i] = Math.sin(2.0 * Math.PI * i / (sampleRate / hz))
        }

        var idx = 0
        for (dVal in sample) {
            val valShort = (dVal * 32767).toInt().toShort()
            generatedSnd[idx++] = (valShort.toInt() and 0x00ff).toByte()
            generatedSnd[idx++] = (valShort.toInt() and 0xff00 ushr 8).toByte()
        }

        val audioTrack = AudioTrack(AudioManager.STREAM_MUSIC, sampleRate, 
            AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT, 
            generatedSnd.size, AudioTrack.MODE_STATIC)
        audioTrack.write(generatedSnd, 0, generatedSnd.size)
        audioTrack.play()
    }
}