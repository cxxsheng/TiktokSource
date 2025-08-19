package com.bytedance.im.core.report;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes.dex */
public final class IMPerfMonitorUtils {
    static {
        new IMPerfMonitorUtils();
    }

    @JvmStatic
    public static final Map<String, Object> LIZ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        HashMap map = new HashMap(6);
        String stackTraceString = Log.getStackTraceString(throwable);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        int i = 0;
        for (Object obj : StringsKt___StringsKt.chunked(stackTraceString, 1000)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error_stack_");
            sb.append(i);
            map.put(StringBuilderCache.release(sb), obj);
            i = i2;
        }
        return map;
    }
}
