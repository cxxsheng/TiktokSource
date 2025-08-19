package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class LocalAudioPropertiesInfo {
    public AudioPropertiesInfo audioPropertiesInfo;
    public StreamIndex streamIndex;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalAudioPropertiesInfo{streamIndex='");
        sb.append(this.streamIndex);
        sb.append('\'');
        sb.append("audioPropertiesInfo='");
        sb.append(this.audioPropertiesInfo.toString());
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LocalAudioPropertiesInfo(StreamIndex streamIndex, AudioPropertiesInfo audioPropertiesInfo) {
        this.streamIndex = streamIndex;
        this.audioPropertiesInfo = audioPropertiesInfo;
    }

    public static LocalAudioPropertiesInfo create(int i, int i2, int i3, float[] fArr, int i4, double d) {
        AudioPropertiesInfo audioPropertiesInfo = new AudioPropertiesInfo(i2, i3, fArr, i4);
        audioPropertiesInfo.voicePitch = d;
        return new LocalAudioPropertiesInfo(StreamIndex.fromId(i), audioPropertiesInfo);
    }
}
