package com.ss.android.ugc.aweme.feed.detail_page_panel.ui.bottom;

import X.C552100LeH;
import Y.AObjectS495S0100000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes6.dex */
public final class SearchGuideHelper {
    public static final SearchGuideHelper INSTANCE = new SearchGuideHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(112));
    public static InnerRelatedRecommend lastSearchGuideConfig;

    public final Keva getKeva() {
        return (Keva) LIZ.getValue();
    }

    public static C552100LeH LIZ(View view) {
        if (view != null) {
            return (C552100LeH) view.findViewWithTag(Reflection.getOrCreateKotlinClass(C552100LeH.class));
        }
        return null;
    }

    @JvmStatic
    public static final void LIZIZ(View view, AObjectS495S0100000_13 mobDataProvider) {
        Intrinsics.checkNotNullParameter(mobDataProvider, "mobDataProvider");
        if (view == null || !(view instanceof ViewGroup)) {
            return;
        }
        INSTANCE.getClass();
        if (LIZ(view) == null) {
            ViewGroup viewGroup = (ViewGroup) view;
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C552100LeH c552100LeH = new C552100LeH(context);
            c552100LeH.setTag(Reflection.getOrCreateKotlinClass(C552100LeH.class));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c552100LeH, new FrameLayout.LayoutParams(-1, -1));
            c552100LeH.setOnHide(new ALambdaS844S0100000_13(view, 262));
            c552100LeH.setOnShow(new ALambdaS844S0100000_13(mobDataProvider, (Function0<Unit>) 263));
            c552100LeH.setShowGuideConfig(lastSearchGuideConfig);
            viewGroup.addView(c552100LeH);
        }
    }
}
