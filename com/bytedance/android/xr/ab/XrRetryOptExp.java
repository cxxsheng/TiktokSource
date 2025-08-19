package com.bytedance.android.xr.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@ABKey("xr_retry_opt")
/* loaded from: classes31.dex */
public final class XrRetryOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(32));

    public static void LIZ(int i, int i2, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from", from);
        eventMapBuilderNewBuilder.appendParam("cnt", i);
        eventMapBuilderNewBuilder.appendParam("failed_reason", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_xr_rtc_opt_retry", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.xr.ab.XrRetryOptExp", "com.bytedance.android.xr.ab.XrRetryOptExp", "mobRetryEvent", "(Ljava/lang/String;II)V", "0");
    }
}
