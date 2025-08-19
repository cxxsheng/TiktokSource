package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class AudioPropertiesInfo {
    public int linearVolume;
    public int nonlinearVolume;
    public float[] spectrum;
    public int vad;
    public double voicePitch;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioPropertiesInfo{linearVolume='");
        sb.append(this.linearVolume);
        sb.append('\'');
        sb.append("nonlinearVolume='");
        sb.append(this.nonlinearVolume);
        sb.append('\'');
        sb.append("voicePitch='");
        sb.append(this.voicePitch);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AudioPropertiesInfo(int i, int i2, float[] fArr, int i3) {
        float[] fArr2 = new float[257];
        this.spectrum = fArr2;
        this.linearVolume = i;
        this.nonlinearVolume = i2;
        System.arraycopy(fArr, 0, fArr2, 0, 257);
        this.vad = i3;
    }
}
