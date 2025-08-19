package com.ss.byteaudiokit.type;

/* loaded from: classes49.dex */
public class BAudioKitAudioPropertiesInfo {
    public int linearVolume;
    public int nonlinearVolume;
    public float[] spectrum = new float[52];
    public double voicePitch;

    public static BAudioKitAudioPropertiesInfo create() {
        return new BAudioKitAudioPropertiesInfo();
    }

    private void setLinearVolume(int i) {
        this.linearVolume = i;
    }

    private void setNonlinearVolume(int i) {
        this.nonlinearVolume = i;
    }

    public void setSpectrum(float[] fArr) {
        this.spectrum = fArr;
    }

    public void setVoicePitch(double d) {
        this.voicePitch = d;
    }
}
