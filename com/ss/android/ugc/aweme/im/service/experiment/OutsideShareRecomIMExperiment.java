package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@ABKey("im_feed_quick_share_button_inside_app_recom_strategy")
/* loaded from: classes38.dex */
public final class OutsideShareRecomIMExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS340S0000000_42.get$arr$(179));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZLLL() {
        if (!LIZIZ() && !LIZJ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        if (LIZ() == 1 && PlatformAbility.LIZIZ.getAccount().isLogin()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZ() == 2 && PlatformAbility.LIZIZ.getAccount().isLogin()) {
            return true;
        }
        return false;
    }
}
