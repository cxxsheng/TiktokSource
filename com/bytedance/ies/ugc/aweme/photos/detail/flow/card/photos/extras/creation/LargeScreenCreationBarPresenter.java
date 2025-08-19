package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.creation;

import X.AbstractC1071590dso;
import X.C867103Kg;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class LargeScreenCreationBarPresenter extends AbstractC1071590dso {
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 58), null);
    public View j;
    public ViewGroup k;
    public ViewGroup l;

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        View view;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (PhotosService.LIZIZ.LJJLIIIJJI() && (view = this.j) != null && (viewGroup = this.k) != null && (viewGroup2 = this.l) != null) {
            ((LargeScreenPageVM) this.i.getValue()).e.LIZLLL(getOwner(), new C867103Kg(new ALambdaS102S0400000_24(this, view, viewGroup, viewGroup2, 0)));
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View rootView = LJJIJIIJI().getRootView(LargeScreenCreationBarUIModule.class);
        if (rootView != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ffb);
            this.k = viewGroup;
            if (viewGroup != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ffa);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ffc);
        }
        if (PhotosService.LIZIZ.LJIIJJI()) {
            View view = this.j;
            if (view != null) {
                LJJJJ(view, this.l);
            }
            LJJJJI();
        }
    }

    public final void LJJJJI() {
        View view = this.j;
        if (view == null) {
            return;
        }
        view.setBackgroundResource(R.drawable.__res_0x7f085bea);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 12;
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            float f2 = 10;
            view.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static boolean LJJJJ(View view, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        if (viewGroup == null || view.getParent() == viewGroup) {
            return false;
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
        }
        if (viewGroup.indexOfChild(view) != -1) {
            return false;
        }
        viewGroup.addView(view);
        return true;
    }
}
