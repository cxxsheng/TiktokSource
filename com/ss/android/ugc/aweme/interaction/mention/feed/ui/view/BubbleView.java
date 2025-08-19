package com.ss.android.ugc.aweme.interaction.mention.feed.ui.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.interpolator.EaseCubicInterpolator;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interaction.mention.feed.settings.MentionBubbleDismissSetting;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.view.BubbleView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class BubbleView extends RelativeLayout {
    public View a;
    public View b;
    public View c;
    public ViewPropertyAnimator d;
    public boolean e;
    public final Lazy f;

    private final Runnable getDismissRunnable() {
        return (Runnable) this.f.getValue();
    }

    public final void LIZ() {
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithStartAction;
        View view = this.a;
        if ((view != null && view.getVisibility() == 8) || this.e) {
            return;
        }
        View view2 = this.a;
        if (view2 != null) {
            view2.setPivotY(0.0f);
        }
        View view3 = this.a;
        if (view3 != null && (viewPropertyAnimatorAnimate = view3.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(0.0f)) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorScaleY.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (viewPropertyAnimatorWithStartAction = duration.withStartAction(new Runnable() { // from class: X.0dx5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.e = true;
            }
        })) != null) {
            viewPropertyAnimatorWithEndAction = viewPropertyAnimatorWithStartAction.withEndAction(new Runnable() { // from class: X.0dx4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view4 = this.a.a;
                    if (view4 != null) {
                        view4.setVisibility(8);
                    }
                    BubbleView bubbleView = this.a;
                    View view5 = bubbleView.a;
                    if (view5 != null) {
                        view5.setScaleX(1.0f);
                        view5.setScaleY(1.0f);
                        view5.setAlpha(1.0f);
                    }
                    bubbleView.e = false;
                }
            });
        } else {
            viewPropertyAnimatorWithEndAction = null;
        }
        this.d = viewPropertyAnimatorWithEndAction;
        if (viewPropertyAnimatorWithEndAction != null) {
            viewPropertyAnimatorWithEndAction.setInterpolator(new EaseCubicInterpolator() { // from class: X.0fcr
                {
                    PointF pointF = this.mControlPoint1;
                    pointF.x = 0.25f;
                    pointF.y = 0.1f;
                    PointF pointF2 = this.mControlPoint2;
                    pointF2.x = 0.25f;
                    pointF2.y = 1.0f;
                }
            });
        }
        ViewPropertyAnimator viewPropertyAnimator = this.d;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.start();
        }
        TimonTransmit.android_view_View_removeCallbacks(this, getDismissRunnable());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.men2.f.ui.v.BubbleView", "com_ss_android_ugc_aweme_interaction_mention_feed_ui_view_BubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BubbleView(Context context, AttributeSet attributeSet) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super(context, attributeSet);
        Lazy lazy = MentionBubbleDismissSetting.LIZ;
        ((Number) MentionBubbleDismissSetting.LIZ.getValue()).intValue();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 640));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d458a, this, true);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.crp);
        }
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.crn);
        }
        View view2 = this.a;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cru);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.a;
        this.c = view3 != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cq__res_0x7f0a1643) : null;
    }
}
