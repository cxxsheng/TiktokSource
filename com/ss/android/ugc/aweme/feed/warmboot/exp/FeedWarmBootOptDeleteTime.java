package com.ss.android.ugc.aweme.feed.warmboot.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("feed_warm_boot_opt_delete_time")
/* loaded from: classes.dex */
public final class FeedWarmBootOptDeleteTime {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedWarmBootOptDeleteTime$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.warmboot.exp.FeedWarmBootOptDeleteTime$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(ABManager.getInstance().getIntValue(true, "feed_warm_boot_opt_delete_time", 31744, UserPublishActiveness.INVALID_VALUE), 0));
        }
    });
}
