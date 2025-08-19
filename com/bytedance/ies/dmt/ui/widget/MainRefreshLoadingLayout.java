package com.bytedance.ies.dmt.ui.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MainRefreshLoadingLayout extends LinearLayout {
    public final Lazy a;
    public LottieAnimationView b;
    public DoubleColorBallAnimationView c;
    public TextView d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public boolean h;
    public boolean i;
    public long j;
    public long k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MainRefreshLoadingLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void getStatus$annotations() {
    }

    public final long getCommonAnimationDuration() {
        return this.k;
    }

    public final LottieAnimationView getConfirmAnimationView() {
        return this.b;
    }

    public final boolean getEnableConfirmView() {
        return this.h;
    }

    public final boolean getEnableFinishNoticeView() {
        return this.i;
    }

    public final DoubleColorBallAnimationView getLoadingDoubleBall() {
        return this.c;
    }

    public final long getLongPressConfirmDuration() {
        return this.j;
    }

    public final TextView getTvTitle() {
        return this.d;
    }

    public final View[] getConfirmViews() {
        return (View[]) this.e.getValue();
    }

    public final View[] getLoadingViews() {
        return (View[]) this.f.getValue();
    }

    public final View[] getSubViews() {
        return (View[]) this.g.getValue();
    }

    public final int getTextVerticalTranslation() {
        return ((Number) this.a.getValue()).intValue();
    }

    public final void setCommonAnimationDuration(long j) {
        this.k = j;
    }

    public final void setConfirmAnimationView(LottieAnimationView lottieAnimationView) {
        this.b = lottieAnimationView;
    }

    public final void setEnableConfirmView(boolean z) {
        this.h = z;
    }

    public final void setEnableFinishNoticeView(boolean z) {
        this.i = z;
    }

    public final void setLoadingDoubleBall(DoubleColorBallAnimationView doubleColorBallAnimationView) {
        this.c = doubleColorBallAnimationView;
    }

    public final void setLongPressConfirmDuration(long j) {
        this.j = j;
    }

    public final void setTvTitle(TextView textView) {
        this.d = textView;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.MainRefreshLoadingLayout", "com_bytedance_ies_dmt_ui_widget_MainRefreshLoadingLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MainRefreshLoadingLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 67));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 74));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 75));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 76));
        this.i = true;
        this.j = 800L;
        this.k = 200L;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4408, this);
        if (viewInflate != null) {
            setGravity(17);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p9g);
            this.b = lottieAnimationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation("uikit_main_tab_confirm_refresh_anim.json");
            }
            this.c = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ga_);
            this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2nk_res_0x7f0aba2f);
        }
    }
}
