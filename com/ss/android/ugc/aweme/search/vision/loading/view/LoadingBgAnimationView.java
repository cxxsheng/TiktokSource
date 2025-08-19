package com.ss.android.ugc.aweme.search.vision.loading.view;

import X.C0XNL;
import X.InterpolatorC699100RNp;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LoadingBgAnimationView extends FrameLayout {
    public Map<Integer, View> a;
    public Animator b;
    public Animator c;

    public final void LIZIZ() {
        View viewLIZ;
        View viewLIZ2;
        if (this.b == null && (viewLIZ2 = LIZ(R.id.axd)) != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewLIZ2, PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
            objectAnimatorOfPropertyValuesHolder.setDuration(900L);
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.0f, 1.0f, 1.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewLIZ2, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(400L);
            objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.0f, 1.0f, 1.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewLIZ2, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setDuration(500L);
            objectAnimatorOfFloat2.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.0f, 1.0f, 1.0f));
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfPropertyValuesHolder, animatorSet);
            this.b = animatorSet2;
        }
        if (this.c == null && (viewLIZ = LIZ(R.id.axe)) != null) {
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(viewLIZ, PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "ofPropertyValuesHolder(...)");
            objectAnimatorOfPropertyValuesHolder2.setDuration(1100L);
            objectAnimatorOfPropertyValuesHolder2.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.0f, 1.0f, 1.0f));
            objectAnimatorOfPropertyValuesHolder2.setStartDelay(200L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewLIZ, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(600L);
            objectAnimatorOfFloat3.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.0f, 1.0f, 1.0f));
            objectAnimatorOfFloat3.setStartDelay(200L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewLIZ, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat4.setDuration(500L);
            objectAnimatorOfFloat4.setInterpolator(new InterpolatorC699100RNp(0.0f, 0.0f, 1.0f, 1.0f));
            objectAnimatorOfFloat4.setStartDelay(200L);
            animatorSet3.playSequentially(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(objectAnimatorOfPropertyValuesHolder2, animatorSet3);
            this.c = animatorSet4;
        }
        Animator animator = this.b;
        if (animator != null) {
            animator.start();
        }
        Animator animator2 = this.c;
        if (animator2 != null) {
            animator2.start();
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.loa5.v.LoadingBgAnimationView", "com_ss_android_ugc_aweme_search_vision_loading_view_LoadingBgAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingBgAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d31a3, this);
    }
}
