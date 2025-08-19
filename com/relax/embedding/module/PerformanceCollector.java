package com.relax.embedding.module;

import com.bytedance.memoryx.StringBuilderCache;
import com.relax.embedding.InvokeMethod;
import com.relax.embedding.LLog;
import java.util.Map;

/* loaded from: classes30.dex */
public class PerformanceCollector {
    @InvokeMethod
    public static void reportTiming(String str, Object obj, NativeModuleCallback nativeModuleCallback) {
        String str2 = null;
        Object value = null;
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            String str3 = (String) entry.getKey();
            if (str3.equals("flag")) {
                str2 = (String) entry.getValue();
            } else if (str3.equals("timing")) {
                value = entry.getValue();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerformanceCollector, flag:");
        sb.append(str2);
        sb.append(", timings:");
        sb.append(value);
        LLog.e(StringBuilderCache.release(sb));
    }
}
