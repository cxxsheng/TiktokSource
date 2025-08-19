package com.ss.android.ugc.aweme.discover.commodity.kiwifruit;

import X.AbstractC1217050hfQ;
import X.C0ZK1;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedAppbarLayout;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes20.dex */
public final class KiwiFruitHandlerKt {
    public static int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 98, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(263));

    public static final int LIZIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }

    public static final CommodityNestedCoordinatorController LIZ(NestedCoordinatorLayout nestedCoordinatorLayout) {
        AbstractC1217050hfQ nestedCoordinatorController = nestedCoordinatorLayout.getNestedCoordinatorController();
        Intrinsics.checkNotNull(nestedCoordinatorController, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController");
        return (CommodityNestedCoordinatorController) nestedCoordinatorController;
    }

    public static final boolean LIZJ(NestedAppbarLayout nestedAppbarLayout) {
        try {
            if (((int) Math.abs(nestedAppbarLayout.getY())) != 0) {
                if (Math.abs(nestedAppbarLayout.getY()) >= nestedAppbarLayout.getTotalScrollRange()) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.kiw1.kiw2", "iscol14", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final CommodityKiwiFruitHandler LIZLLL(SearchGridCommodityFragment searchGridCommodityFragment, C0ZK1 kiwiFruitHost) {
        Intrinsics.checkNotNullParameter(searchGridCommodityFragment, "<this>");
        Intrinsics.checkNotNullParameter(kiwiFruitHost, "kiwiFruitHost");
        return new CommodityKiwiFruitHandler(kiwiFruitHost, AFLambdaS384S0000000_26.get$arr$(18));
    }
}
