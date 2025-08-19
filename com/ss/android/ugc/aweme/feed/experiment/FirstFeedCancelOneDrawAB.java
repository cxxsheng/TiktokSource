package com.ss.android.ugc.aweme.feed.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("first_feed_cancel_one_draw_ab")
/* loaded from: classes.dex */
public final class FirstFeedCancelOneDrawAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.FirstFeedCancelOneDrawAB$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getBoolean("key_first_feed_cancel_one_draw_ab", false));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeBoolean("key_first_feed_cancel_one_draw_ab", ABManager.getInstance().getBooleanValue(true, "first_feed_cancel_one_draw_ab", 31744, false));
    }
}
