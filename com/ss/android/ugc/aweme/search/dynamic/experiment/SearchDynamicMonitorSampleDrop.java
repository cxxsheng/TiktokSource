package com.ss.android.ugc.aweme.search.dynamic.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.deeplink.annotations.Title;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_dynamic_monitor_sample_drop")
@Title("搜索动态化性能埋点前置采样")
/* loaded from: classes15.dex */
public final class SearchDynamicMonitorSampleDrop {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(521));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(522));

    public static boolean LIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if ((!((Boolean) LIZ.getValue()).booleanValue() || !AppLog.isHitStickySamplingDrop(eventName)) && !((Boolean) LIZIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }
}
