package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0XNL;
import Y.AUListenerS294S0000000_1;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class PressFadeFrameLayout extends FrameLayout {
    public static final /* synthetic */ int b = 0;
    public boolean a;

    public final void LIZ() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.clearAnimation();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "alpha", viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getAlpha(), 1.0f);
            objectAnimatorOfFloat.setDuration(100L);
            objectAnimatorOfFloat.start();
            objectAnimatorOfFloat.addUpdateListener(new AUListenerS294S0000000_1(3));
        }
    }

    public void setIntercept(boolean z) {
        this.a = z;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(this.a);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PressFadeFrameLayout", "com_ss_android_ugc_aweme_shortvideo_ui_PressFadeFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                LIZ();
            }
        } else {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i), "alpha", 1.0f, 0.5f);
                objectAnimatorOfFloat.setDuration(100L);
                objectAnimatorOfFloat.start();
                objectAnimatorOfFloat.addUpdateListener(new AUListenerS294S0000000_1(3));
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PressFadeFrameLayout", "com_ss_android_ugc_aweme_shortvideo_ui_PressFadeFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PressFadeFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }
}
