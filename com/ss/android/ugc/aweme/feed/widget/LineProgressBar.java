package com.ss.android.ugc.aweme.feed.widget;

import X.C0XNL;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class LineProgressBar extends FrameLayout {
    public ObjectAnimator mEndAnimator;
    public View mLineBelow;
    public View mLineUp;
    public View mRoot;
    public ObjectAnimator mStartAnimator;
    public ValueAnimator mValueAnimator;
    public ValueAnimator.AnimatorUpdateListener mValueListener;
    public float mWidth;

    public boolean com_ss_android_ugc_aweme_feed_widget_LineProgressBar__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_feed_widget_LineProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private void initValueAnimListener() {
        this.mValueListener = new AUListenerS211S0200000_4(this, 17);
    }

    private void startStartAnim() {
        addStartAnimListener();
        this.mStartAnimator.start();
    }

    private void addStartAnimListener() {
        if (CollectionUtils.isEmpty(this.mStartAnimator.getListeners())) {
            TimonTransmit.android_animation_Animator_addListener(this.mStartAnimator, new AnimatorListenerAdapter() { // from class: X.08uc
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    if (CollectionUtils.isEmpty(this.a.mValueAnimator.getListeners())) {
                        LineProgressBar lineProgressBar = this.a;
                        lineProgressBar.mValueAnimator.addUpdateListener(lineProgressBar.mValueListener);
                    }
                    this.a.mValueAnimator.start();
                }
            });
        }
    }

    public void stopAnimationV2() {
        ObjectAnimator objectAnimator = this.mStartAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (getVisibility() == 0) {
            setVisibility(4);
        }
    }

    public void onDestroyView() {
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.mValueAnimator.cancel();
        }
        ObjectAnimator objectAnimator = this.mStartAnimator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.mStartAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.mEndAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
            this.mEndAnimator.cancel();
        }
    }

    public void stopAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.mEndAnimator = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(this.mEndAnimator, new AnimatorListenerAdapter() { // from class: X.08ud
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ValueAnimator valueAnimator = this.a.mValueAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    this.a.setAlpha(1.0f);
                    this.a.setVisibility(4);
                }
            });
            this.mEndAnimator.start();
        }
    }

    public void startAnimation() {
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        if (this.mValueAnimator == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, CameraPositionSearchWaitTime.DEFAULT);
            this.mValueAnimator = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setDuration(600L);
                this.mValueAnimator.setRepeatCount(-1);
                this.mValueAnimator.addUpdateListener(this.mValueListener);
            }
        }
        if (this.mStartAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mLineBelow, "alpha", 0.0f, 1.0f);
            this.mStartAnimator = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(300L);
                addStartAnimListener();
            }
        }
        ObjectAnimator objectAnimator = this.mEndAnimator;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.mEndAnimator.cancel();
            startStartAnim();
        } else {
            if (this.mStartAnimator.isRunning() || this.mValueAnimator.isRunning()) {
                return;
            }
            startStartAnim();
        }
    }

    public LineProgressBar(Context context) {
        super(context);
        initView(context);
    }

    private void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d449c, this);
        this.mRoot = viewInflate;
        this.mLineUp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ot__res_0x7f0a62f4);
        this.mLineBelow = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRoot, R.id.otb);
        this.mLineUp.setAlpha(0.0f);
        this.mLineBelow.setAlpha(0.0f);
        this.mWidth = UIUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 30.0f);
        initValueAnimListener();
    }

    public LineProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    public static boolean com_ss_android_ugc_aweme_feed_widget_LineProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LineProgressBar lineProgressBar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(lineProgressBar.com_ss_android_ugc_aweme_feed_widget_LineProgressBar__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, lineProgressBar);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.LineProgressBar", "com_ss_android_ugc_aweme_feed_widget_LineProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LineProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(context);
    }
}
