package com.ss.android.ugc.aweme.homepage.experiment;

import X.C1FJ4;
import X.C2309041FJr;
import X.C2309051FJs;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes47.dex */
public final class HomePageTopStyleServiceImpl implements IHomePageTopStyleService {
    public static HomePageTopStyleServiceImpl LIZLLL() {
        return new HomePageTopStyleServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public final boolean isTopTabSpacingOptOpen() {
        return C1FJ4.LIZ.W3();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public final Integer getTopRightCtaRightSpacing() {
        if (isTopTabSpacingOptOpen()) {
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            return Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.C4(0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.L4(0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public final Pair<Integer, Integer> LIZ() {
        if (isTopTabSpacingOptOpen()) {
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            return TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.J3(0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.K4(0), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public final Pair<Integer, Integer> LIZIZ() {
        int iIntValue;
        Integer numLJIILJJIL;
        Integer numLJIILIIL;
        if (C2309041FJr.LJIIJJI()) {
            C2309051FJs c2309051FJsLIZJ = C2309041FJr.LIZJ();
            Boolean boolLIZ = c2309051FJsLIZJ.LIZ();
            Boolean bool = Boolean.TRUE;
            int iIntValue2 = 0;
            if (Intrinsics.areEqual(boolLIZ, bool) && (numLJIILIIL = c2309051FJsLIZJ.LJIILIIL()) != null) {
                iIntValue = numLJIILIIL.intValue();
            } else {
                iIntValue = 0;
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            C2309051FJs c2309051FJsLIZJ2 = C2309041FJr.LIZJ();
            if (Intrinsics.areEqual(c2309051FJsLIZJ2.LIZ(), bool) && (numLJIILJJIL = c2309051FJsLIZJ2.LJIILJJIL()) != null) {
                iIntValue2 = numLJIILJJIL.intValue();
            }
            return TuplesKt.to(numValueOf, Integer.valueOf(iIntValue2));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public final Integer LIZJ() {
        int iIntValue;
        Integer numLJIIL;
        Integer numLJIIJJI;
        if (C2309041FJr.LJIIJJI()) {
            C2309051FJs c2309051FJsLIZJ = C2309041FJr.LIZJ();
            Boolean boolLIZ = c2309051FJsLIZJ.LIZ();
            Boolean bool = Boolean.TRUE;
            int iIntValue2 = 0;
            if (Intrinsics.areEqual(boolLIZ, bool) && (numLJIIJJI = c2309051FJsLIZJ.LJIIJJI()) != null) {
                iIntValue = numLJIIJJI.intValue();
            } else {
                iIntValue = 0;
            }
            int i = iIntValue + 32;
            C2309051FJs c2309051FJsLIZJ2 = C2309041FJr.LIZJ();
            if (Intrinsics.areEqual(c2309051FJsLIZJ2.LIZ(), bool) && (numLJIIL = c2309051FJsLIZJ2.LJIIL()) != null) {
                iIntValue2 = numLJIIL.intValue();
            }
            Integer numValueOf = Integer.valueOf(i + iIntValue2);
            if (numValueOf != null) {
                return Integer.valueOf(numValueOf.intValue());
            }
        }
        return null;
    }
}
