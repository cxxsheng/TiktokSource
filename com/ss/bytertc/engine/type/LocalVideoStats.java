package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalLocalVideoStats;

/* loaded from: classes50.dex */
public class LocalVideoStats {
    public int codecMode;
    public int codecType;
    public int encodedBitrate;
    public int encodedFrameCount;
    public int encodedFrameHeight;
    public int encodedFrameWidth;
    public int encoderOutputFrameRate;
    public int inputFrameRate;
    public boolean isScreen;
    public int jitter;
    public int rendererOutputFrameRate;
    public int rtt;
    public int sentFrameRate;
    public float sentKBitrate;
    public int statsInterval;
    public int videoDenoiseMode;
    public float videoLossRate;

    public LocalVideoStats() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalVideoStats{sentKBitrate='");
        sb.append(this.sentKBitrate);
        sb.append('\'');
        sb.append(", inputFrameRate='");
        sb.append(this.inputFrameRate);
        sb.append('\'');
        sb.append(", sentFrameRate='");
        sb.append(this.sentFrameRate);
        sb.append('\'');
        sb.append(", encoderOutputFrameRate='");
        sb.append(this.encoderOutputFrameRate);
        sb.append('\'');
        sb.append(", rendererOutputFrameRate='");
        sb.append(this.rendererOutputFrameRate);
        sb.append('\'');
        sb.append(", videoLossRate='");
        sb.append(this.videoLossRate);
        sb.append('\'');
        sb.append(", rtt='");
        sb.append(this.rtt);
        sb.append('\'');
        sb.append(", statsInterval='");
        sb.append(this.statsInterval);
        sb.append('\'');
        sb.append(", encodedBitrate='");
        sb.append(this.encodedBitrate);
        sb.append('\'');
        sb.append(", encodedFrameWidth='");
        sb.append(this.encodedFrameWidth);
        sb.append('\'');
        sb.append(", encodedFrameHeight='");
        sb.append(this.encodedFrameHeight);
        sb.append('\'');
        sb.append(", encodedFrameCount='");
        sb.append(this.encodedFrameCount);
        sb.append('\'');
        sb.append(", codecType='");
        sb.append(this.codecType);
        sb.append('\'');
        sb.append(", codecMode='");
        sb.append(this.codecMode);
        sb.append('\'');
        sb.append(", isScreen='");
        sb.append(this.isScreen);
        sb.append('\'');
        sb.append(", jitter='");
        sb.append(this.jitter);
        sb.append('\'');
        sb.append(", videoDenoiseMode");
        sb.append(this.videoDenoiseMode);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LocalVideoStats(InternalLocalVideoStats internalLocalVideoStats) {
        this.sentKBitrate = internalLocalVideoStats.sentKBitrate;
        this.inputFrameRate = internalLocalVideoStats.inputFrameRate;
        this.sentFrameRate = internalLocalVideoStats.sentFrameRate;
        this.encoderOutputFrameRate = internalLocalVideoStats.encoderOutputFrameRate;
        this.rendererOutputFrameRate = internalLocalVideoStats.rendererOutputFrameRate;
        this.statsInterval = internalLocalVideoStats.statsInterval;
        this.videoLossRate = internalLocalVideoStats.videoLossRate;
        this.rtt = internalLocalVideoStats.rtt;
        this.encodedBitrate = internalLocalVideoStats.encodedBitrate;
        this.encodedFrameWidth = internalLocalVideoStats.encodedFrameWidth;
        this.encodedFrameHeight = internalLocalVideoStats.encodedFrameHeight;
        this.encodedFrameCount = internalLocalVideoStats.encodedFrameCount;
        this.codecType = internalLocalVideoStats.codecType;
        this.isScreen = internalLocalVideoStats.isScreen;
        this.jitter = internalLocalVideoStats.jitter;
        this.videoDenoiseMode = internalLocalVideoStats.videoDenoiseMode;
    }
}
