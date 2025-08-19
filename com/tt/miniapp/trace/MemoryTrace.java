package com.tt.miniapp.trace;

import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes48.dex */
public class MemoryTrace {
    public String mTraceId;
    public List<MemoryTracePoint> points = new ArrayList();

    public String getTraceId() {
        return this.mTraceId;
    }

    public List<MemoryTracePoint> getTracePoints() {
        return Collections.unmodifiableList(this.points);
    }

    public synchronized void clear() {
        this.points.clear();
    }

    public void appendPoint(String str) {
        appendPoint(createPoint(str));
    }

    public MemoryTrace(String str) {
        this.mTraceId = str;
    }

    public static MemoryTracePoint createPoint(String str) {
        MemoryTracePoint memoryTracePoint = new MemoryTracePoint(str);
        memoryTracePoint.setUsedMemory((Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1024);
        return memoryTracePoint;
    }

    public void appendPointAsync(final String str) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(new Runnable() { // from class: com.tt.miniapp.trace.MemoryTrace.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MemoryTrace.this.appendPoint(str);
            }
        });
        builder.onIO();
        builder.start();
    }

    public synchronized void appendPoint(MemoryTracePoint memoryTracePoint) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryTrace-");
        sb.append(this.mTraceId);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("add point: ");
        sb2.append(memoryTracePoint.getDesc());
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(memoryTracePoint.getUsedMemory());
        BdpLogger.i(strRelease, StringBuilderCache.release(sb2));
        this.points.add(memoryTracePoint);
    }
}
