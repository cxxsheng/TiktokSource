package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalAudioVolumeInfo;

/* loaded from: classes8.dex */
public class AudioVolumeInfo {
    public int linearVolume;
    public int nonlinearVolume;
    public String uid;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioVolumeInfo{ user_id= '");
        sb.append(this.uid);
        sb.append('\'');
        sb.append(" linear_volume= '");
        sb.append(this.linearVolume);
        sb.append('\'');
        sb.append(" nonlinear_volume= '");
        sb.append(this.nonlinearVolume);
        sb.append('\'');
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public AudioVolumeInfo(InternalAudioVolumeInfo internalAudioVolumeInfo) {
        this.uid = internalAudioVolumeInfo.uid;
        this.nonlinearVolume = internalAudioVolumeInfo.nonlinearVolume;
        this.linearVolume = internalAudioVolumeInfo.linearVolume;
    }

    public AudioVolumeInfo(String str, int i, int i2) {
        this.uid = str;
        this.nonlinearVolume = i;
        this.linearVolume = i2;
    }
}
