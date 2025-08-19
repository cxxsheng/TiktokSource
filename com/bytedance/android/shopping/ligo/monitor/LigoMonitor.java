package com.bytedance.android.shopping.ligo.monitor;

import X.C0O67;
import X.C2214401Bet;
import X.C2214421Bev;
import X.C2214431Bew;
import X.C2214451Bey;
import X.C2214461Bez;
import X.C2214481Bf1;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LigoMonitor {
    public final C0O67 LIZ;
    public final Lazy LIZIZ;
    public final C2214431Bew LIZJ;

    public final C2214401Bet LIZ() {
        return (C2214401Bet) this.LIZIZ.getValue();
    }

    public LigoMonitor(C0O67 eventTracker) {
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.LIZ = eventTracker;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 18));
        this.LIZJ = new C2214431Bew(eventTracker.LIZ());
    }

    public final void LIZJ(DynamicRegion dynamicRegion) {
        Intrinsics.checkNotNullParameter(dynamicRegion, "dynamicRegion");
        this.LIZ.LIZIZ("livesdk_ligo_load_success", C2214421Bev.LIZ(dynamicRegion));
        C2214431Bew c2214431Bew = this.LIZJ;
        c2214431Bew.getClass();
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = c2214431Bew.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load_success_");
        sb.append(dynamicRegion.getRegionName());
        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
        c2214451Bey.LIZJ = C2214431Bew.LIZ(dynamicRegion, new Pair[0]);
        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("Ligo").LJ(4, c2214461BezLIZ);
    }

    public final void LIZIZ(DynamicRegion dynamicRegion, String errorCode, String str) {
        Intrinsics.checkNotNullParameter(dynamicRegion, "dynamicRegion");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C0O67 c0o67 = this.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(C2214421Bev.LIZ(dynamicRegion));
        linkedHashMap.put("error_code", errorCode);
        linkedHashMap.put("error_msg", str);
        c0o67.LIZIZ("livesdk_ligo_load_failed", linkedHashMap);
        C2214431Bew c2214431Bew = this.LIZJ;
        c2214431Bew.getClass();
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = c2214431Bew.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load_fail_");
        sb.append(dynamicRegion.getRegionName());
        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
        c2214451Bey.LIZJ = C2214431Bew.LIZ(dynamicRegion, new Pair("error_code", errorCode), new Pair("error_msg", str));
        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("Ligo").LJ(6, c2214461BezLIZ);
    }

    public final void LIZLLL(DynamicRegion dynamicRegion, String errorCode, String str) {
        Intrinsics.checkNotNullParameter(dynamicRegion, "dynamicRegion");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C2214431Bew c2214431Bew = this.LIZJ;
        c2214431Bew.getClass();
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = c2214431Bew.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load_lynx_fail_");
        sb.append(dynamicRegion.getRegionName());
        c2214451Bey.LIZIZ = StringBuilderCache.release(sb);
        c2214451Bey.LIZJ = C2214431Bew.LIZ(dynamicRegion, new Pair("error_code", errorCode), new Pair("error_msg", str));
        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("Ligo").LJ(6, c2214461BezLIZ);
    }
}
