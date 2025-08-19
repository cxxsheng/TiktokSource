package com.ss.android.ugc.aweme.feed.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("first_feed_cancel_draw_max_time")
/* loaded from: classes.dex */
public final class FirstFeedCancelDrawMaxTime {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FirstFeedCancelDrawMaxTime$time$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getLong("key_first_feed_cancel_draw_max_time", 1000L));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeLong("key_first_feed_cancel_draw_max_time", ABManager.getInstance().getLongValue(true, "first_feed_cancel_draw_max_time", 31744, 1000L));
    }
}
