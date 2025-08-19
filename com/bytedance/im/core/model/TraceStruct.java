package com.bytedance.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class TraceStruct {
    public final Map<Integer, Long> innerStorage;

    public static TraceStruct getInstance() {
        return new TraceStruct(20);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceStruct{innerStorage=");
        sb.append(this.innerStorage);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TraceStruct(int i) {
        this.innerStorage = new ConcurrentHashMap(i);
    }

    public final void LIZ(int i, long j) {
        this.innerStorage.put(Integer.valueOf(i), Long.valueOf(j));
    }
}
