package com.ss.android.ugc.aweme.pad.topic;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PadTopicTabDataManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(413));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static int LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tabId);
        sb.append("_key_last_show_bubble_version");
        return kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
    }

    public static void LIZJ(int i, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tabId);
        sb.append("_key_last_show_bubble_version");
        kevaLIZ.storeInt(StringBuilderCache.release(sb), i);
    }

    public static void LIZLLL(int i, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tabId);
        sb.append("_key_last_show_red_point_version");
        kevaLIZ.storeInt(StringBuilderCache.release(sb), i);
    }
}
