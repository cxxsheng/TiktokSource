package com.bytedance.android.livesdk.livecommerce.room.utils;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveRoomRedirectInfo {
    public static final Lazy<ConcurrentHashMap<String, Map<String, String>>> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(199));
    public final Map<String, String> LIZ;
    public final LiveRoomRedirectPriority LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveRoomRedirectInfo) {
            return CheckNpe.checkEqual(((LiveRoomRedirectInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveRoomRedirectInfo:%s,%s,%s", LIZ());
    }

    public LiveRoomRedirectInfo(Map<String, String> route, LiveRoomRedirectPriority priority, long j) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.LIZ = route;
        this.LIZIZ = priority;
        this.LIZJ = j;
    }
}
