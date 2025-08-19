package com.ss.android.ugc.aweme.feed.warmboot.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("feed_home_back_switch_to_next_active_time")
/* loaded from: classes.dex */
public final class FeedHomeBackSwitchToNextActiveTime {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedHomeBackSwitchToNextActiveTime$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.warmboot.exp.FeedHomeBackSwitchToNextActiveTime$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(ABManager.getInstance().getIntValue(true, "feed_home_back_switch_to_next_active_time", 31744, UserPublishActiveness.INVALID_VALUE), 0));
        }
    });
}
