package com.bytedance.ies.bullet.core.common;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DebugConfig {
    public static final DebugConfig INSTANCE = new DebugConfig();
    public static final ConcurrentHashMap<String, DebugInfo> LIZ = new ConcurrentHashMap<>();

    public final DebugInfo getDefault() {
        DebugInfo debugInfo = LIZ.get("default_bid");
        if (debugInfo == null) {
            return new DebugInfo();
        }
        return debugInfo;
    }

    public static DebugInfo LIZ(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        DebugInfo debugInfo = LIZ.get(bid);
        if (debugInfo == null) {
            return new DebugInfo();
        }
        return debugInfo;
    }

    public final void bind(String bid, DebugInfo debugInfo) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(debugInfo, "debugInfo");
        LIZ.put(bid, debugInfo);
    }
}
