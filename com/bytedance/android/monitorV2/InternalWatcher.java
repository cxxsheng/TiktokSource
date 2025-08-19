package com.bytedance.android.monitorV2;

import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS36S2200000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class InternalWatcher {
    public static final Map<String, Map<String, String>> LIZ = Collections.synchronizedMap(new LinkedHashMap());

    public static void LIZ(String str, String event, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(event, "event");
        HybridMonitorExecutor.INSTANCE.post(new ALambdaS36S2200000_10(str, event, (String) map, (Map<String, String>) map2, (Map<String, ? extends Object>) 0));
    }
}
