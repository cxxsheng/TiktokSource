package com.ss.android.vesdk;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class FluencyFrameDetail {
    public final int frameDuration;
    public final int lagLevel;
    public final long timestamp;

    public long getFrameDuration() {
        return this.frameDuration;
    }

    public int getLagLevel() {
        return this.lagLevel;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FluencyFrameDetail{timestamp=");
        sb.append(this.timestamp);
        sb.append(", lagLevel=");
        sb.append(this.lagLevel);
        sb.append(", frameDuration=");
        sb.append(this.frameDuration);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public FluencyFrameDetail(long j, int i, int i2) {
        this.timestamp = j;
        this.lagLevel = i;
        this.frameDuration = i2;
    }
}
