package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.space;

import X.AbstractC1071590dso;
import X.C1071660dsv;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class ExtrasSpacePresenter extends AbstractC1071590dso {
    public View i;

    public ExtrasSpacePresenter() {
        new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 60), null);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        View rootView = LJJIJIIJI().getRootView(ExtrasSpaceUIModule.class);
        if (rootView != null) {
            this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.c28);
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        View view = this.i;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }
}
