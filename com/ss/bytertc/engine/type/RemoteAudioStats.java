package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalRemoteAudioStats;

/* loaded from: classes50.dex */
public class RemoteAudioStats {
    public float audioLossRate;
    public int concealedSamples;
    public int concealmentEvent;
    public int decDuration;
    public int decSampleRate;
    public double decodeFrameRate;
    public long e2eDelay;
    public int frozenRate;
    public int jitter;
    public int jitterBufferDelay;
    public int numChannels;
    public int playoutSampleRate;
    public int quality;
    public float receivedKBitrate;
    public int receivedSampleRate;
    public int rtt;
    public int stallCount;
    public int stallDuration;
    public int statsInterval;
    public int totalRtt;

    public RemoteAudioStats() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteAudioStats{audioLossRate='");
        sb.append(this.audioLossRate);
        sb.append('\'');
        sb.append(", receivedKBitrate='");
        sb.append(this.receivedKBitrate);
        sb.append('\'');
        sb.append(", stallCount='");
        sb.append(this.stallCount);
        sb.append('\'');
        sb.append(", stallDuration='");
        sb.append(this.stallDuration);
        sb.append('\'');
        sb.append(", playoutSampleRate='");
        sb.append(this.playoutSampleRate);
        sb.append('\'');
        sb.append(", e2eDelay='");
        sb.append(this.e2eDelay);
        sb.append('\'');
        sb.append(", rtt='");
        sb.append(this.rtt);
        sb.append('\'');
        sb.append(", quality='");
        sb.append(this.quality);
        sb.append('\'');
        sb.append(", jitterBufferDelay='");
        sb.append(this.jitterBufferDelay);
        sb.append('\'');
        sb.append(", numChannels='");
        sb.append(this.numChannels);
        sb.append('\'');
        sb.append(", receivedSampleRate='");
        sb.append(this.receivedSampleRate);
        sb.append('\'');
        sb.append(", frozenRate='");
        sb.append(this.frozenRate);
        sb.append('\'');
        sb.append(", concealedSamples='");
        sb.append(this.concealedSamples);
        sb.append('\'');
        sb.append(", concealmentEvent='");
        sb.append(this.concealmentEvent);
        sb.append('\'');
        sb.append(", decSampleRate='");
        sb.append(this.decSampleRate);
        sb.append('\'');
        sb.append(", decDuration='");
        sb.append(this.decDuration);
        sb.append('\'');
        sb.append(", total_rtt='");
        sb.append(this.totalRtt);
        sb.append('\'');
        sb.append(", jitter='");
        sb.append(this.jitter);
        sb.append('\'');
        sb.append(", decodeFrameRate='");
        sb.append(this.decodeFrameRate);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RemoteAudioStats(InternalRemoteAudioStats internalRemoteAudioStats) {
        this.audioLossRate = internalRemoteAudioStats.audioLossRate;
        this.receivedKBitrate = internalRemoteAudioStats.receivedKBitrate;
        this.stallCount = internalRemoteAudioStats.stallCount;
        this.stallDuration = internalRemoteAudioStats.stallDuration;
        this.e2eDelay = internalRemoteAudioStats.e2eDelay;
        this.playoutSampleRate = internalRemoteAudioStats.playoutSampleRate;
        this.statsInterval = internalRemoteAudioStats.statsInterval;
        this.rtt = internalRemoteAudioStats.rtt;
        this.totalRtt = internalRemoteAudioStats.totalRtt;
        this.quality = internalRemoteAudioStats.quality;
        this.jitterBufferDelay = internalRemoteAudioStats.jitterBufferDelay;
        this.numChannels = internalRemoteAudioStats.numChannels;
        this.receivedSampleRate = internalRemoteAudioStats.receivedSampleRate;
        this.frozenRate = internalRemoteAudioStats.frozenRate;
        this.concealedSamples = internalRemoteAudioStats.concealedSamples;
        this.concealmentEvent = internalRemoteAudioStats.concealmentEvent;
        this.decSampleRate = internalRemoteAudioStats.decSampleRate;
        this.decDuration = internalRemoteAudioStats.decDuration;
        this.jitter = internalRemoteAudioStats.jitter;
        this.decodeFrameRate = internalRemoteAudioStats.decodeFrameRate;
    }
}
