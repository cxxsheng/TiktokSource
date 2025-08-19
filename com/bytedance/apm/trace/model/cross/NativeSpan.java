package com.bytedance.apm.trace.model.cross;

import X.AbstractC1216720het;
import com.bytedance.apm.trace.api.ITracingWindowSpan;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes20.dex */
public class NativeSpan {
    public long finishTime;
    public boolean isErrorSpan;
    public boolean isFinish;
    public String parentId;
    public String referenceId;
    public String spanId;
    public String spanName;
    public long startTime;
    public Map<String, String> tags;
    public String threadName;

    public long getFinishTime() {
        return this.finishTime;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeSpan{, spanName='");
        sb.append(this.spanName);
        sb.append('\'');
        sb.append(", spanId=");
        sb.append(this.spanId);
        sb.append(", parentId=");
        sb.append(this.parentId);
        sb.append(", referenceId=");
        sb.append(this.referenceId);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", finishTime=");
        sb.append(this.finishTime);
        sb.append(", threadName='");
        sb.append(this.threadName);
        sb.append('\'');
        sb.append(", tags=");
        sb.append(this.tags);
        sb.append(", isErrorSpan=");
        sb.append(this.isErrorSpan);
        sb.append(", isFinish=");
        sb.append(this.isFinish);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ITracingWindowSpan parseToSpan(AbstractC1216720het abstractC1216720het) throws NumberFormatException {
        if (!this.isFinish) {
            return null;
        }
        Long.parseLong(this.spanId);
        throw null;
    }

    public NativeSpan(String str, String str2, String str3, String str4, long j, long j2, String str5, HashMap<String, String> map, boolean z, boolean z2) {
        this.spanName = str;
        this.spanId = str2;
        this.parentId = str3;
        this.referenceId = str4;
        this.startTime = j;
        this.finishTime = j2;
        this.threadName = str5;
        this.tags = map;
        this.isErrorSpan = z;
        this.isFinish = z2;
    }
}
