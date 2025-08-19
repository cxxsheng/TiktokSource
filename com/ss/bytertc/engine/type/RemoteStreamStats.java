package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalRemoteStreamStats;

/* loaded from: classes8.dex */
public class RemoteStreamStats {
    public RemoteAudioStats audioStats;
    public boolean isScreen;
    public int rxQuality;
    public int txQuality;
    public String uid;
    public RemoteVideoStats videoStats;

    public RemoteStreamStats() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteStreamStats{uid='");
        sb.append(this.uid);
        sb.append('\'');
        sb.append(", audioStats=");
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

    public RemoteStreamStats(InternalRemoteStreamStats internalRemoteStreamStats) {
        RemoteAudioStats remoteAudioStats = new RemoteAudioStats(internalRemoteStreamStats.audioStats);
        RemoteVideoStats remoteVideoStats = new RemoteVideoStats(internalRemoteStreamStats.videoStats);
        this.audioStats = remoteAudioStats;
        this.videoStats = remoteVideoStats;
        this.uid = internalRemoteStreamStats.uid;
        this.isScreen = internalRemoteStreamStats.isScreen;
        this.rxQuality = internalRemoteStreamStats.rxQuality;
        this.txQuality = internalRemoteStreamStats.txQuality;
    }
}
