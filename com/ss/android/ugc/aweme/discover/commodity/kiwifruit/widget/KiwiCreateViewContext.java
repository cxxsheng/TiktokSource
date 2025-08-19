package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class KiwiCreateViewContext {
    public final int LIZ = R.layout.__res_0x7f0d2f58;

    public final void LIZ(LayoutInflater inflater, ViewGroup parentView) {
        ViewGroup viewGroup;
        NestedCoordinatorLayout nestedCoordinatorLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        try {
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.w6l);
            ViewParent parent = viewGroup2.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.w33);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, this.LIZ, viewGroup, false);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof NestedCoordinatorLayout) && (nestedCoordinatorLayout = (NestedCoordinatorLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                    ViewGroup viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nestedCoordinatorLayout, R.id.w33);
                    ViewGroup.LayoutParams layoutParams = viewGroup4.getLayoutParams();
                    KiwiCreateViewContext$hookGridCommodityView$1$replaceChild$1 kiwiCreateViewContext$hookGridCommodityView$1$replaceChild$1 = (KiwiCreateViewContext$hookGridCommodityView$1$replaceChild$1) new Function4<ViewGroup, View, View, ViewGroup.LayoutParams, Unit>() { // from class: com.ss.android.ugc.aweme.discover.commodity.kiwifruit.widget.KiwiCreateViewContext$hookGridCommodityView$1$replaceChild$1
                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup5, View view, View view2, ViewGroup.LayoutParams layoutParams2) {
                            ViewGroup viewGroup6 = viewGroup5;
                            View src = view;
                            View target = view2;
                            ViewGroup.LayoutParams targetParams = layoutParams2;
                            Intrinsics.checkNotNullParameter(viewGroup6, "viewGroup");
                            Intrinsics.checkNotNullParameter(src, "src");
                            Intrinsics.checkNotNullParameter(target, "target");
                            Intrinsics.checkNotNullParameter(targetParams, "targetParams");
                            int childCount = viewGroup6.getChildCount();
                            int i = 0;
                            while (true) {
                                if (i >= childCount) {
                                    break;
                                }
                                if (src == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup6, i)) {
                                    if (i != -1) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup6, i);
                                        viewGroup6.addView(target, i, targetParams);
                                    }
                                } else {
                                    i++;
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    AFLambdaS414S0000000_1 aFLambdaS414S0000000_1 = AFLambdaS414S0000000_1.get$arr$(66);
                    Intrinsics.checkNotNull(viewGroup2);
                    aFLambdaS414S0000000_1.invoke(viewGroup2, nestedCoordinatorLayout);
                    Intrinsics.checkNotNull(viewGroup3);
                    Intrinsics.checkNotNull(viewGroup4);
                    aFLambdaS414S0000000_1.invoke(viewGroup3, viewGroup4);
                    ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                    Intrinsics.checkNotNullExpressionValue(layoutParams2, "getLayoutParams(...)");
                    kiwiCreateViewContext$hookGridCommodityView$1$replaceChild$1.invoke(viewGroup, viewGroup2, nestedCoordinatorLayout, layoutParams2);
                    Intrinsics.checkNotNull(layoutParams);
                    kiwiCreateViewContext$hookGridCommodityView$1$replaceChild$1.invoke(nestedCoordinatorLayout, viewGroup3, viewGroup4, layoutParams);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.w.kiw4", "hogricom16v", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
