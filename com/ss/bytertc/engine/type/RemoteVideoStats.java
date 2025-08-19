package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalRemoteVideoStats;

/* loaded from: classes50.dex */
public class RemoteVideoStats {
    public int avSyncDiffMs;
    public int capToRenderDelay;
    public int codecElapsePerFrame;
    public int codecMode;
    public int codecType;
    public int decoderOutputFrameRate;
    public long e2eDelay;
    public int frozenRate;
    public int height;
    public boolean isScreen;
    public int jitter;
    public float receivedKBitrate;
    public int rendererOutputFrameRate;
    public int rtt;
    public int stallCount;
    public int stallDuration;
    public int statsInterval;
    public int superResolutionMode;
    public int videoIndex;
    public float videoLossRate;
    public int width;

    public RemoteVideoStats() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteVideoStats{width='");
        sb.append(this.width);
        sb.append('\'');
        sb.append(", height='");
        sb.append(this.height);
        sb.append('\'');
        sb.append(", videoLossRate='");
        sb.append(this.videoLossRate);
        sb.append('\'');
        sb.append(", receivedKBitrate='");
        sb.append(this.receivedKBitrate);
        sb.append('\'');
        sb.append(", decoderOutputFrameRate='");
        sb.append(this.decoderOutputFrameRate);
        sb.append('\'');
        sb.append(", rendererOutputFrameRate='");
        sb.append(this.rendererOutputFrameRate);
        sb.append('\'');
        sb.append(", stallCount='");
        sb.append(this.stallCount);
        sb.append('\'');
        sb.append(", stallDuration='");
        sb.append(this.stallDuration);
        sb.append('\'');
        sb.append(", e2eDelay='");
        sb.append(this.e2eDelay);
        sb.append('\'');
        sb.append(", isScreen='");
        sb.append(this.isScreen);
        sb.append('\'');
        sb.append(", rtt='");
        sb.append(this.rtt);
        sb.append('\'');
        sb.append(", frozenRate='");
        sb.append(this.frozenRate);
        sb.append('\'');
        sb.append(", videoIndex='");
        sb.append(this.videoIndex);
        sb.append('\'');
        sb.append(", jitter='");
        sb.append(this.jitter);
        sb.append('\'');
        sb.append(", codecType='");
        sb.append(this.codecType);
        sb.append('\'');
        sb.append(", codecMode='");
        sb.append(this.codecMode);
        sb.append('\'');
        sb.append(", superResolutionMode='");
        sb.append(this.superResolutionMode);
        sb.append('\'');
        sb.append(", capToRenderDelay='");
        sb.append(this.capToRenderDelay);
        sb.append('\'');
        sb.append(", avSyncDiffMs='");
        sb.append(this.avSyncDiffMs);
        sb.append('\'');
        sb.append(", codecElapsePerFrame='");
        sb.append(this.codecElapsePerFrame);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RemoteVideoStats(InternalRemoteVideoStats internalRemoteVideoStats) {
        this.width = internalRemoteVideoStats.width;
        this.height = internalRemoteVideoStats.height;
        this.videoLossRate = internalRemoteVideoStats.videoLossRate;
        this.receivedKBitrate = internalRemoteVideoStats.receivedKBitrate;
        this.decoderOutputFrameRate = internalRemoteVideoStats.decoderOutputFrameRate;
        this.rendererOutputFrameRate = internalRemoteVideoStats.rendererOutputFrameRate;
        this.stallCount = internalRemoteVideoStats.stallCount;
        this.stallDuration = internalRemoteVideoStats.stallDuration;
        this.e2eDelay = internalRemoteVideoStats.e2eDelay;
        this.isScreen = internalRemoteVideoStats.isScreen;
        this.statsInterval = internalRemoteVideoStats.statsInterval;
        this.rtt = internalRemoteVideoStats.rtt;
        this.frozenRate = internalRemoteVideoStats.frozenRate;
        this.codecType = internalRemoteVideoStats.codecType;
        this.videoIndex = internalRemoteVideoStats.videoIndex;
        this.jitter = internalRemoteVideoStats.jitter;
        this.superResolutionMode = internalRemoteVideoStats.superResolutionMode;
        this.capToRenderDelay = internalRemoteVideoStats.capToRenderDelay;
        this.avSyncDiffMs = internalRemoteVideoStats.avSyncDiffMs;
        this.codecElapsePerFrame = internalRemoteVideoStats.codecElapsePerFrame;
    }
}
