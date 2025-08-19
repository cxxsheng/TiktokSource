package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class FeedErrorMonitorExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FeedErrorMonitorExp$feedErrorListSize$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedErrorMonitorExp$feedErrorListSize$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_error_list_size", 31744, 6));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedErrorMonitorExp$feedErrorExpirationTime$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedErrorMonitorExp$feedErrorExpirationTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(ABManager.getInstance().getLongValue(true, "feed_error_expiration_time", 31744, 600000L));
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((FeedErrorMonitorExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FeedErrorMonitorExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (ABManager.getInstance().getIntValue(true, "feed_error_switch", 31744, 1) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
}
