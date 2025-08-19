package com.ss.android.ugc.aweme.aggregation.ui;

import X.C0XNL;
import X.C1383460lzp;
import Y.AUListenerS1S0202000_4;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.ConfigurableDiggAnimationView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class IncompleteDiggAnimationView extends ConfigurableDiggAnimationView {
    public ValueAnimator g;
    public ValueAnimator h;
    public final Lazy i;
    public boolean j;

    public final boolean getUseColorAnim() {
        return this.j;
    }

    public final ArgbEvaluator getArgbEvaluator() {
        return (ArgbEvaluator) this.i.getValue();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.h;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ImageStopLossLanect.clearImage(this);
    }

    public final void setUseColorAnim(boolean z) {
        this.j = z;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.component.digg.icondigg.ConfigurableDiggAnimationView, com.ss.android.ugc.aweme.feed.widget.DiggAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ag.ui.IncompleteDiggAnimationView", "com_ss_android_ugc_aweme_aggregation_ui_IncompleteDiggAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public IncompleteDiggAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(170));
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.DiggAnimationView
    public final void LJ(View view, boolean z) {
        ImageView imageView;
        if (!this.j) {
            super.LJ(view, z);
            return;
        }
        if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1F65");
            if (isSelected()) {
                LJIIJ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, -1, imageView);
                return;
            } else {
                LJIIJ(-1, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, imageView);
                return;
            }
        }
        super.LJ(view, z);
    }

    public final void LJIIJ(int i, int i2, ImageView imageView) {
        if (getContext() != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setInterpolator(new C1383460lzp());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS1S0202000_4(this, i, i2, imageView, 1));
            this.g = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }
}
