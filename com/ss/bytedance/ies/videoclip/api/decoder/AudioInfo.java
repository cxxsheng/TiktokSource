package com.ss.bytedance.ies.videoclip.api.decoder;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class AudioInfo implements Cloneable {
    public int channelCount;
    public int pcmEncoding;
    public int sampleRate;

    public AudioInfo() {
        this.sampleRate = 44100;
        this.channelCount = 1;
        this.pcmEncoding = 2;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AudioInfo m1011clone() {
        return new AudioInfo(this.sampleRate, this.channelCount, this.pcmEncoding);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioInfo{sampleRate=");
        sb.append(this.sampleRate);
        sb.append(", channelCount=");
        sb.append(this.channelCount);
        sb.append(", pcmEncoding=");
        sb.append(this.pcmEncoding);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AudioInfo(int i, int i2, int i3) {
        this.sampleRate = i;
        this.channelCount = i2;
        this.pcmEncoding = i3;
    }
}
