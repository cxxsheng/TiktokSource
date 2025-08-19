package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class AudioEncodeConfig {
    public int channelNum;
    public int codecType;
    public int encBitrate;
    public int encMode;
    public int packetSize;
    public int sampleRate;
    public int useDtx;
    public int useInbandfec;

    public AudioEncodeConfig() {
        this.codecType = -1;
        this.encMode = -1;
        this.channelNum = -1;
        this.encBitrate = -1;
        this.useDtx = -1;
        this.useInbandfec = -1;
        this.sampleRate = -1;
        this.packetSize = -1;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioEncodeConfig{codecType='");
        sb.append(this.codecType);
        sb.append('\'');
        sb.append("encMode='");
        sb.append(this.encMode);
        sb.append('\'');
        sb.append(", channelNum='");
        sb.append(this.channelNum);
        sb.append('\'');
        sb.append(", encBitrate='");
        sb.append(this.encBitrate);
        sb.append('\'');
        sb.append(", useDtx='");
        sb.append(this.useDtx);
        sb.append('\'');
        sb.append(", useInbandfec='");
        sb.append(this.useInbandfec);
        sb.append('\'');
        sb.append(", sampleRate='");
        sb.append(this.sampleRate);
        sb.append('\'');
        sb.append(", packetSize='");
        sb.append(this.packetSize);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AudioEncodeConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.codecType = i;
        this.encMode = i2;
        this.channelNum = i3;
        this.encBitrate = i4;
        this.useDtx = i5;
        this.useInbandfec = i6;
        this.sampleRate = i7;
        this.packetSize = i8;
    }
}
