package com.ss.android.ugc.aweme.feed.warmboot.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("feed_warm_boot_opt_leave_num")
/* loaded from: classes.dex */
public final class FeedWarmBootOptLeaveNum {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedWarmBootOptLeaveNum$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.warmboot.exp.FeedWarmBootOptLeaveNum$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(ABManager.getInstance().getIntValue(true, "feed_warm_boot_opt_leave_num", 31744, 1), 1));
        }
    });
}
