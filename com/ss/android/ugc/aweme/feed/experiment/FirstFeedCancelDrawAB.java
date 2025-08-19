package com.ss.android.ugc.aweme.feed.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("first_feed_cancel_draw_ab")
/* loaded from: classes21.dex */
public final class FirstFeedCancelDrawAB {
    public static boolean LIZIZ;
    public static boolean LIZ = true;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS325S0000000_27.get$arr$(861));

    @JvmStatic
    public static final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeBoolean("key_first_feed_cancel_draw_ab", ABManager.getInstance().getBooleanValue(true, "first_feed_cancel_draw_ab", 31744, false));
    }
}
