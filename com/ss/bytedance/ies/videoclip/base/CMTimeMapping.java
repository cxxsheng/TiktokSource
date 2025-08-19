package com.ss.bytedance.ies.videoclip.base;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class CMTimeMapping {
    public CMTimeRange source;
    public CMTimeRange target;

    public CMTimeRange getSource() {
        return this.source;
    }

    public CMTimeRange getTarget() {
        return this.target;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CMTimeMapping{source=");
        sb.append(this.source.toSimpleString());
        sb.append(", target=");
        sb.append(this.target.toSimpleString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setSource(CMTimeRange cMTimeRange) {
        this.source = cMTimeRange.m1015clone();
    }

    public void setTarget(CMTimeRange cMTimeRange) {
        this.target = cMTimeRange.m1015clone();
    }

    public CMTimeMapping(CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2) {
        this.source = cMTimeRange.m1015clone();
        this.target = cMTimeRange2.m1015clone();
    }
}
