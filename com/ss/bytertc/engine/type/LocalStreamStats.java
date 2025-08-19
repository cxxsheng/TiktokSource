package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalLocalStreamStats;

/* loaded from: classes8.dex */
public class LocalStreamStats {
    public LocalAudioStats audioStats;
    public boolean isScreen;
    public int rxQuality;
    public int txQuality;
    public LocalVideoStats videoStats;

    public LocalStreamStats() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalStreamStats{audioStats=");
        sb.append(this.audioStats);
        sb.append(", videoStats=");
        sb.append(this.videoStats);
        sb.append(", isScreen=");
        sb.append(this.isScreen);
        sb.append(", txQuality=");
        sb.append(this.txQuality);
        sb.append(", rxQuality=");
        sb.append(this.rxQuality);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LocalStreamStats(InternalLocalStreamStats internalLocalStreamStats) {
        LocalAudioStats localAudioStats = new LocalAudioStats(internalLocalStreamStats.audioStats);
        LocalVideoStats localVideoStats = new LocalVideoStats(internalLocalStreamStats.videoStats);
        this.audioStats = localAudioStats;
        this.videoStats = localVideoStats;
        this.isScreen = internalLocalStreamStats.isScreen;
        this.txQuality = internalLocalStreamStats.txQuality;
        this.rxQuality = internalLocalStreamStats.rxQuality;
    }
}
