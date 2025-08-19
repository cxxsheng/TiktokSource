package com.bytedance.android.ug.expore.lowmau.icon;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DesktopFloatIconHelper {
    public static String LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(13));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(10));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(12));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(11));
    public static volatile boolean LJFF;

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static void LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("floating_cell", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconHelper", "com.bytedance.android.ug.expore.lowmau.icon.DesktopFloatIconHelper", "floatCell", "(Ljava/lang/String;)V", "0");
    }
}
