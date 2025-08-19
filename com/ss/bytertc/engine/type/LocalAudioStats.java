package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalLocalAudioStats;

/* loaded from: classes50.dex */
public class LocalAudioStats {
    public int audioDeviceLoopDelay;
    public float audioLossRate;
    public double encodeFrameRate;
    public int jitter;
    public int numChannels;
    public int recordSampleRate;
    public int rtt;
    public float sendKBitrate;
    public int sentSampleRate;
    public int statsInterval;

    public LocalAudioStats() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalAudioStats{audioLossRate='");
        sb.append(this.audioLossRate);
        sb.append('\'');
        sb.append(", sendKBitrate='");
        sb.append(this.sendKBitrate);
        sb.append('\'');
        sb.append(", recordSampleRate='");
        sb.append(this.recordSampleRate);
        sb.append('\'');
        sb.append(", statsInterval='");
        sb.append(this.statsInterval);
        sb.append('\'');
        sb.append(", rtt='");
        sb.append(this.rtt);
        sb.append('\'');
        sb.append(", numChannels='");
        sb.append(this.numChannels);
        sb.append('\'');
        sb.append(", sentSampleRate='");
        sb.append(this.sentSampleRate);
        sb.append('\'');
        sb.append(", jitter='");
        sb.append(this.jitter);
        sb.append('\'');
        sb.append(", audioDeviceLoopDelay='");
        sb.append(this.audioDeviceLoopDelay);
        sb.append('\'');
        sb.append(", encodeFrameRate='");
        sb.append(this.encodeFrameRate);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LocalAudioStats(InternalLocalAudioStats internalLocalAudioStats) {
        this.audioLossRate = internalLocalAudioStats.audioLossRate;
        this.sendKBitrate = internalLocalAudioStats.sendKBitrate;
        this.recordSampleRate = internalLocalAudioStats.recordSampleRate;
        this.statsInterval = internalLocalAudioStats.statsInterval;
        this.rtt = internalLocalAudioStats.rtt;
        this.numChannels = internalLocalAudioStats.numChannels;
        this.sentSampleRate = internalLocalAudioStats.sentSampleRate;
        this.jitter = internalLocalAudioStats.jitter;
        this.audioDeviceLoopDelay = internalLocalAudioStats.audioDeviceLoopDelay;
        this.encodeFrameRate = internalLocalAudioStats.encodeFrameRate;
    }
}
