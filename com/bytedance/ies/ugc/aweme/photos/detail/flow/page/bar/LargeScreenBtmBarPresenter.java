package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar;

import X.AbstractC1071370dsS;
import X.C1071660dsv;
import X.C506680JnD;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class LargeScreenBtmBarPresenter extends AbstractC1071370dsS {
    public final OwnerViewModelLazy h;
    public View i;
    public View j;
    public ViewGroup k;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((LargeScreenPageVM) this.h.getValue()).a.LIZLLL(getOwner(), new C506680JnD(new ALambdaS908S0100000_24(this, 47)));
    }

    public LargeScreenBtmBarPresenter() {
        new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 99), null);
        this.h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 100), null);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ConstraintLayout.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJIFFI(), R.id.syk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJIFFI(), R.id.fpt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJIFFI(), R.id.tbk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view = this.j;
        ViewGroup viewGroup = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentInput");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams).width = 0;
            layoutParams.endToStart = R.id.tbk;
            View view2 = this.j;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentInput");
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        ViewGroup viewGroup2 = this.k;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionLayoutContainer");
            viewGroup2 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
        if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            marginLayoutParams.width = (int) DuxUnitExtensionKt.LJ(176);
            ViewGroup viewGroup3 = this.k;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionLayoutContainer");
            } else {
                viewGroup = viewGroup3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        }
    }
}
