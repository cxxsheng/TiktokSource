package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar;

import X.AbstractC1071370dsS;
import X.C1071640dst;
import X.C1072340du1;
import X.C1214030haY;
import X.C1663080tGp;
import X.C506800JnP;
import X.InterfaceC1068150dnG;
import android.animation.AnimatorSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MarginLayoutParamsCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import defpackage.VisionSearchSlidesDetailPositionExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class PinchVisualSearchPresenter extends AbstractC1071370dsS {
    public View h;
    public RelativeLayout i;
    public DmtTextView j;
    public String n;
    public String o;
    public AnimatorSet q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public CountDownTimer f7784t;
    public CountDownTimer u;
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 153), null);
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 154), null);

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7783m = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(29));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(28));

    public final C1214030haY LJJJI() {
        return (C1214030haY) this.f7783m.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((C1663080tGp) this.k.getValue()).e.LIZLLL(getOwner(), new C506800JnP(new ALambdaS908S0100000_24(this, 80)));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        CountDownTimer countDownTimer = this.f7784t;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer2 = this.u;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
        }
        AnimatorSet animatorSet = this.q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final String LJJJ() {
        if (!LJJJI().LIZJ() || ((Keva) this.p.getValue()).getInt("v_search_img_pure_entrance_guide_show_cnt_", 0) >= LJJJI().LIZ() || !LJJIZ() || VisionSearchSlidesDetailPositionExp.LIZ() != 0) {
            return null;
        }
        return this.n;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.h = LJJII(R.id.iw8);
        if (PinchLargeFontExperiment.LIZ()) {
            C1072340du1.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), LJJII(R.id.q_u_res_0x7f0a7221));
            ((TextView) LJJII(R.id._3i8_res_0x7f0abfcc)).setTextSize(17.0f);
            View viewLJJII = LJJII(R.id.ntg);
            if (viewLJJII != null) {
                ViewGroup.LayoutParams layoutParams = viewLJJII.getLayoutParams();
                if (layoutParams != null) {
                    float f = 23;
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                viewLJJII.requestLayout();
            }
        }
    }

    public final boolean LJJIZ() {
        DmtTextView dmtTextView;
        String str;
        int marginEnd;
        int marginStart;
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout == null || (dmtTextView = this.j) == null || (str = this.n) == null) {
            return false;
        }
        View viewLJJII = LJJII(R.id.td3);
        View viewLJJII2 = LJJII(R.id.pd9);
        View viewLJJII3 = LJJII(R.id.ntg);
        int width = viewLJJII.getWidth() - (viewLJJII.getPaddingRight() * 2);
        View view = this.h;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vClose");
            view = null;
        }
        int width2 = ((width - view.getWidth()) - viewLJJII2.getWidth()) - (viewLJJII2.getPaddingRight() * 2);
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginEnd = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            marginEnd = 0;
        }
        int paddingLeft = ((width2 - (marginEnd * 2)) - (relativeLayout.getPaddingLeft() * 2)) - viewLJJII3.getWidth();
        ViewGroup.LayoutParams layoutParams2 = dmtTextView.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginStart = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams2);
        } else {
            marginStart = 0;
        }
        int i = paddingLeft - marginStart;
        float fMeasureText = dmtTextView.getPaint().measureText(str);
        dmtTextView.setText(str);
        if (i <= fMeasureText) {
            return false;
        }
        return true;
    }
}
