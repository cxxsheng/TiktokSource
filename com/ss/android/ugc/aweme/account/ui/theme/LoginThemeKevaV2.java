package com.ss.android.ugc.aweme.account.ui.theme;

import X.C0VJ5;
import X.C411590FyE;
import android.os.Bundle;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.DateUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginThemeKevaV2 {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    public static Keva LIZ() {
        return (Keva) LIZJ.getValue();
    }

    public static Keva LIZIZ() {
        return (Keva) LIZIZ.getValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS317S0000000_19.get$arr$(335));
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS317S0000000_19.get$arr$(337));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS317S0000000_19.get$arr$(336));
    }

    public static void LIZJ(Bundle bundle, String str, boolean z) {
        int iLIZIZ;
        int iLIZIZ2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (str == null) {
            return;
        }
        int iLJII = 0;
        int i = LIZ().getInt("key_theme_reset_period_times", 0);
        int i2 = LIZIZ().getInt("key_start_show_theme_day", 0);
        int iLIZIZ3 = DateUtils.LIZIZ(System.currentTimeMillis());
        int i3 = UserPublishActiveness.INVALID_VALUE;
        if (i2 != 0) {
            int i4 = iLIZIZ3 - i2;
            C411590FyE c411590FyE = LoginShowThemeHelperV2.LIZJ;
            if (c411590FyE == null || (iLIZIZ2 = c411590FyE.LIZIZ()) <= 0) {
                iLIZIZ2 = UserPublishActiveness.INVALID_VALUE;
            }
            if (i4 >= iLIZIZ2) {
                LIZIZ().clear();
                LIZIZ().storeInt("key_start_show_theme_day", iLIZIZ3);
                i++;
                LIZ().storeInt("key_theme_reset_period_times", i);
            }
        } else {
            LIZIZ().storeInt("key_start_show_theme_day", iLIZIZ3);
            i++;
            LIZ().storeInt("key_theme_reset_period_times", i);
        }
        int i5 = LIZIZ().getInt("key_theme_show_counts_".concat(str), 0) + 1;
        int i6 = LIZ().getInt("key_theme_history_show_times_".concat(str), 0) + 1;
        LIZIZ().storeInt("key_theme_show_counts_".concat(str), i5);
        LIZ().storeInt("key_theme_history_show_times_".concat(str), i6);
        if (!z) {
            LIZIZ().storeInt("key_last_show_theme_day", iLIZIZ3);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", bundle.get("enter_from"));
        eventMapBuilderNewBuilder.appendParam("enter_method", bundle.get("enter_method"));
        eventMapBuilderNewBuilder.appendParam("themeid", str);
        eventMapBuilderNewBuilder.appendParam("period_ord", i);
        eventMapBuilderNewBuilder.appendParam("period_show_cnt", i5);
        C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj5 != null) {
            iLJII = c0vj5.LJII();
        }
        eventMapBuilderNewBuilder.appendParam("period_show_limit", iLJII);
        C411590FyE c411590FyE2 = LoginShowThemeHelperV2.LIZJ;
        if (c411590FyE2 != null && (iLIZIZ = c411590FyE2.LIZIZ()) > 0) {
            i3 = iLIZIZ;
        }
        eventMapBuilderNewBuilder.appendParam("period_len", i3);
        eventMapBuilderNewBuilder.appendParam("hist_show_cnt", i6);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_theme_freq_stat", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.ui.theme.LoginThemeKevaV2", "com.ss.android.ugc.aweme.account.ui.theme.LoginThemeKevaV2", "updateThemeShowKeva", "(Ljava/lang/String;ZLandroid/os/Bundle;)V", "0");
    }
}
