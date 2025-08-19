package com.ss.android.vesdk;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes9.dex */
public class EventTrace {
    public double customDouble;
    public long customInt;
    public String customString;
    public double duration;
    public long timeStamp;
    public EventTraceType type;

    public EventTrace() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventTrace{type=");
        sb.append(this.type);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", timeStamp=");
        sb.append(this.timeStamp);
        sb.append(", customInt=");
        sb.append(this.customInt);
        sb.append(", customDouble=");
        sb.append(this.customDouble);
        sb.append(", customString='");
        sb.append(this.customString);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public EventTrace(EventTraceType eventTraceType, double d, long j, long j2, double d2, String str) {
        this.type = eventTraceType;
        this.duration = d;
        this.timeStamp = j;
        this.customInt = j2;
        this.customDouble = d2;
        this.customString = str;
    }
}
