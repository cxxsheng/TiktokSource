package com.ss.android.ttve.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes5.dex */
public class VEAudioWavePointInfo {
    public int channels;
    public long endPoint;
    public boolean isFinished;
    public long startPoint;
    public int status;
    public float[] waveDataL;
    public float[] waveDataR;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioWavePointInfo{isFinished=");
        sb.append(this.isFinished);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", startPoint=");
        sb.append(this.startPoint);
        sb.append(", endPoint=");
        sb.append(this.endPoint);
        sb.append(", channels=");
        sb.append(this.channels);
        sb.append(", waveDataL=");
        sb.append(Arrays.toString(this.waveDataL));
        sb.append(", waveDataR=");
        sb.append(Arrays.toString(this.waveDataR));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
