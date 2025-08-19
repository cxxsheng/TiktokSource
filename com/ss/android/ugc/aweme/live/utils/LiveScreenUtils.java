package com.ss.android.ugc.aweme.live.utils;

import X.C0ZUU;
import X.C1621630sBy;
import X.C1740690vI0;
import X.C2399611Ipw;
import X.C928110a9O;
import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewFluencyOpt;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes16.dex */
public final class LiveScreenUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(953));

    public static final int LJ() {
        Resources resourcesLJIJI = C1621630sBy.LJIJI();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesLJIJI, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return resourcesLJIJI.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (C2399611Ipw.LIZ.LIZLLL()) {
            return C1740690vI0.LIZ();
        }
        C928110a9O c928110a9OLLLLII = LiveOuterService.LLLLLLIL().LLLLII();
        if (c928110a9OLLLLII != null && c928110a9OLLLLII.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(Context context) {
        C928110a9O c928110a9OLLLLII;
        if (LivePreviewFluencyOpt.LIZ()) {
            return ((Number) LIZJ(context).getSecond()).intValue();
        }
        if (C0ZUU.LIZ() || ((c928110a9OLLLLII = LiveOuterService.LLLLLLIL().LLLLII()) != null && c928110a9OLLLLII.LIZIZ())) {
            return ScreenUtils.getScreenHeight(context);
        }
        return RangesKt___RangesKt.coerceAtLeast(ScreenUtils.getScreenHeight(context), ScreenUtils.getScreenWidth(context));
    }

    public static int LIZLLL(Context context) {
        C928110a9O c928110a9OLLLLII;
        if (LivePreviewFluencyOpt.LIZ()) {
            return ((Number) LIZJ(context).getFirst()).intValue();
        }
        if (C0ZUU.LIZ() || ((c928110a9OLLLLII = LiveOuterService.LLLLLLIL().LLLLII()) != null && c928110a9OLLLLII.LIZIZ())) {
            return ScreenUtils.getScreenWidth(context);
        }
        return RangesKt___RangesKt.coerceAtMost(ScreenUtils.getScreenWidth(context), ScreenUtils.getScreenHeight(context));
    }

    public static Pair LIZJ(Context context) {
        Pair pair = TuplesKt.to(Integer.valueOf(ScreenUtils.getScreenWidth(context)), Integer.valueOf(ScreenUtils.getScreenHeight(context)));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        if (iIntValue < iIntValue2) {
            return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        return TuplesKt.to(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }
}
