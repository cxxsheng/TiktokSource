package com.ss.android.ugc.aweme.discover.helper.uiupgrade;

import X.C0YQR;
import X.C0YYE;
import X.C1803850wvs;
import X.C210900kq;
import X.C860140Xhx;
import X.C886210Yiu;
import X.C887530Yl2;
import X.C892160YsV;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.widget.SearchSuperEllipseLinearLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class SearchUiQualityUpgradeHelper {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 83, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(215));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(216));
    public static final int LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final C892160YsV LJFF = new C892160YsV();
    public static final int LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static Integer LJII;

    public static int LIZ() {
        return ((Number) LIZLLL.getValue()).intValue();
    }

    public static int LIZIZ(int i) {
        if (C860140Xhx.LIZ()) {
            return i - (LIZ() * 2);
        }
        return i;
    }

    @JvmStatic
    public static final C892160YsV LIZJ(C0YYE c0yye) {
        if (LIZLLL(c0yye)) {
            return LJFF;
        }
        return null;
    }

    public static void LJ(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        view.setBackground(null);
        view.setOutlineProvider(null);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMargins(0, 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public static boolean LIZLLL(C0YYE c0yye) {
        if (c0yye == null) {
            return false;
        }
        SearchCardUiInfo searchCardUiInfoObtainUiInfo = c0yye.obtainUiInfo();
        if (searchCardUiInfoObtainUiInfo != null && searchCardUiInfoObtainUiInfo.getUseCardOriginConfig() != 1 && (searchCardUiInfoObtainUiInfo.isInBackGround() == 1 || searchCardUiInfoObtainUiInfo.getInFloatingBgColor() == 2 || searchCardUiInfoObtainUiInfo.getInFloatingBgColor() == 1)) {
            return false;
        }
        return true;
    }

    public static void LJFF(View view) {
        boolean z;
        if (view instanceof SearchSuperEllipseLinearLayout) {
            int i = C210900kq.LIZ;
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                SearchSuperEllipseLinearLayout searchSuperEllipseLinearLayout = (SearchSuperEllipseLinearLayout) view;
                int i2 = LJI;
                Context context = searchSuperEllipseLinearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                searchSuperEllipseLinearLayout.LIZJ(i2, C887530Yl2.LIZ(context));
                return;
            }
            if (i == 2) {
                SearchSuperEllipseLinearLayout searchSuperEllipseLinearLayout2 = (SearchSuperEllipseLinearLayout) view;
                float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                Context context2 = searchSuperEllipseLinearLayout2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                searchSuperEllipseLinearLayout2.LIZ(fRoundToInt, C887530Yl2.LIZ(context2));
                return;
            }
            int i3 = LJI;
            float f = i3;
            ((SearchSuperEllipseLinearLayout) view).setRectWithSuperEllipseCorner(new C1803850wvs(f, f, i3, i3, false));
        }
    }

    @JvmStatic
    public static final boolean LJI(Context context, SearchCardUiInfo searchCardUiInfo) {
        if (C860140Xhx.LIZ()) {
            Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
            if (!C0YQR.LIZIZ(searchCardUiInfo, C886210Yiu.LIZIZ(context))) {
                return true;
            }
            return false;
        }
        return false;
    }
}
