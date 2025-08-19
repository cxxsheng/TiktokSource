package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class AudioFormat {
    public AudioChannel channel;
    public AudioSampleRate sampleRate;
    public int samplesPerCall;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFormat{sampleRate='");
        sb.append(this.sampleRate);
        sb.append('\'');
        sb.append(", channel='");
        sb.append(this.channel);
        sb.append('\'');
        sb.append(", samplesPerCall=");
        sb.append(this.samplesPerCall);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AudioFormat(AudioSampleRate audioSampleRate, AudioChannel audioChannel) {
        this.sampleRate = audioSampleRate;
        this.channel = audioChannel;
    }

    public AudioFormat(AudioSampleRate audioSampleRate, AudioChannel audioChannel, int i) {
        this.sampleRate = audioSampleRate;
        this.channel = audioChannel;
        this.samplesPerCall = i;
    }
}
