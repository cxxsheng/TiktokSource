package com.ss.android.ugc.aweme.adaptation;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("enable_feed_adapt_info_report")
/* loaded from: classes36.dex */
public final class FeedAdaptInfoReportAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(NitaOptAB.OPEN_ALL));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
