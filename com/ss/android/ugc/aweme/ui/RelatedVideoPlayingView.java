package com.ss.android.ugc.aweme.ui;

import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.RelatedVideoLottieOptExp;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class RelatedVideoPlayingView extends LinearLayout {
    public final View a;
    public final View b;
    public final View c;
    public final Lazy d;
    public final Lazy e;

    private final List<ValueAnimator> getAnimators() {
        return (List) this.d.getValue();
    }

    private final List<Runnable> getRunnables() {
        return (List) this.e.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (((Boolean) RelatedVideoLottieOptExp.LIZ.getValue()).booleanValue()) {
            setVisibility(0);
            LIZIZ();
        }
    }

    public final void LIZIZ() {
        final ValueAnimator valueAnimatorLIZ = LIZ(this.a);
        ValueAnimator valueAnimatorLIZ2 = LIZ(this.b);
        final ValueAnimator valueAnimatorLIZ3 = LIZ(this.c);
        valueAnimatorLIZ2.start();
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.08KF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                valueAnimatorLIZ.start();
            }
        }, 240L);
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.08KG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                valueAnimatorLIZ3.start();
            }
        }, 160L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setVisibility(8);
        Iterator<ValueAnimator> it = getAnimators().iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        Iterator<Runnable> it2 = getRunnables().iterator();
        while (it2.hasNext()) {
            QmiHandler.removeCallbacks2(getHandler(), it2.next());
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.RelatedVideoPlayingView", "com_ss_android_ugc_aweme_ui_RelatedVideoPlayingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final ValueAnimator LIZ(View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(ExtKt.LJ(2), ExtKt.LJ(10));
        valueAnimatorOfInt.setDuration(400L);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.setRepeatMode(2);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 268));
        List<ValueAnimator> animators = getAnimators();
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        animators.add(valueAnimatorOfInt);
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedVideoPlayingView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(977));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(978));
        setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ca5, this, true);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vwa);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vwb);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vwc);
    }
}
