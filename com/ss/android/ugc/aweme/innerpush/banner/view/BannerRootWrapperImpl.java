package com.ss.android.ugc.aweme.innerpush.banner.view;

import X.C0XNL;
import X.C689430QuI;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushSlideDownOffset;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerRootWrapper;
import com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDismissReason;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class BannerRootWrapperImpl extends BaseBannerRootWrapper {
    public static final Companion Companion = new Companion();
    public static final int PADDING_BOTTOM = -12;
    public static final int SLIDE_DOWN_THRESHOLD = C689430QuI.LIZ(InnerPushSlideDownOffset.offset());
    public static final int SLIDE_UP_HIDE_SPAN = 40;
    public IBannerWindow bannerWindow;
    public boolean canSlideDown;
    public boolean canSlideUp;
    public boolean dismissBySlideDown;
    public boolean hasMoved;
    public boolean isOutOfHotArea;
    public float lastRawX;
    public float lastRawY;
    public long lastTime;
    public Function0<Unit> slidePullListener;
    public float touchDownRowX;
    public float touchDownRowY;

    public static final class Companion {
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerRootWrapper, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final boolean getCanSlideDown() {
        return this.canSlideDown;
    }

    public final Function0<Unit> getSlidePullListener() {
        return this.slidePullListener;
    }

    private final boolean onTouchDownFlowUP() {
        IBannerWindow iBannerWindow;
        if (!this.dismissBySlideDown && (iBannerWindow = this.bannerWindow) != null) {
            iBannerWindow.restartTimer();
        }
        return !this.isOutOfHotArea;
    }

    public BannerRootWrapperImpl() {
        super(AppContextManager.INSTANCE.getApplicationContext(), null, 0);
        int i = PADDING_BOTTOM;
        if (i > 0) {
            setPadding(0, 0, 0, (int) UIUtils.dip2Px(getContext(), i));
        }
        this.canSlideUp = true;
    }

    private final void onSlideDownTrigger() {
        this.isOutOfHotArea = true;
        this.dismissBySlideDown = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.aweme.innerpush.banner.view.BannerRootWrapperImpl.onSlideDownTrigger.1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> slidePullListener = BannerRootWrapperImpl.this.getSlidePullListener();
                if (slidePullListener != null) {
                    slidePullListener.invoke();
                }
                IBannerWindow iBannerWindow = BannerRootWrapperImpl.this.bannerWindow;
                if (iBannerWindow != null) {
                    IBannerWindow.DefaultImpls.dismiss$default(iBannerWindow, InnerPushDismissReason.USER_DISMISS, false, null, 4, null);
                }
            }
        });
        objectAnimatorOfFloat.start();
    }

    public final void setCanSlideDown(boolean z) {
        this.canSlideDown = z;
    }

    public final void setSlidePullListener(Function0<Unit> function0) {
        this.slidePullListener = function0;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerRootWrapper
    public void injectBannerWindow(IBannerWindow bannerWindow) {
        Intrinsics.checkNotNullParameter(bannerWindow, "bannerWindow");
        this.bannerWindow = bannerWindow;
    }

    private final void calculateIFOutOfHotArea(MotionEvent motionEvent) {
        boolean z;
        if (PADDING_BOTTOM < 0 && getHeight() - motionEvent.getY() < ((int) UIUtils.dip2Px(getContext(), -r3))) {
            z = true;
        } else {
            z = false;
        }
        this.isOutOfHotArea = z;
    }

    private final boolean onTouchDownFlowDown(MotionEvent motionEvent) {
        float rawX;
        this.hasMoved = false;
        this.lastTime = System.currentTimeMillis();
        float rawY = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
        } else {
            rawX = 0.0f;
        }
        this.lastRawX = rawX;
        if (motionEvent != null) {
            rawY = motionEvent.getRawY();
        }
        this.lastRawY = rawY;
        this.touchDownRowX = this.lastRawX;
        this.touchDownRowY = rawY;
        IBannerWindow iBannerWindow = this.bannerWindow;
        if (iBannerWindow != null) {
            iBannerWindow.cancelTimer();
        }
        if (motionEvent != null) {
            calculateIFOutOfHotArea(motionEvent);
        }
        return false;
    }

    private final boolean shouldIntercept(MotionEvent motionEvent) {
        float rawX;
        if (this.isOutOfHotArea) {
            return false;
        }
        float rawY = 0.0f;
        if (motionEvent != null) {
            rawX = motionEvent.getRawX();
            rawY = motionEvent.getRawY();
        } else {
            rawX = 0.0f;
        }
        float f = rawX - this.touchDownRowX;
        float f2 = rawY - this.touchDownRowY;
        if (Math.abs(f) >= 30.0f || Math.abs(f2) >= 30.0f) {
            this.hasMoved = true;
        }
        this.lastTime = System.currentTimeMillis();
        this.lastRawX = rawX;
        this.lastRawY = rawY;
        return this.hasMoved;
    }

    public boolean com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl__onTouchEvent$___twin___(MotionEvent motionEvent) {
        Integer numValueOf;
        if ((this.canSlideUp || this.canSlideDown) && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                return onTouchDownFlowUP();
            }
            if (numValueOf.intValue() == 2) {
                return moveBannerView(motionEvent);
            }
            if (numValueOf.intValue() == 1) {
                return resetOrHideBannerView(motionEvent);
            }
        }
        return true;
    }

    private final boolean moveBannerView(MotionEvent motionEvent) {
        float rawY;
        if (this.isOutOfHotArea) {
            return false;
        }
        float f = 0.0f;
        if (motionEvent != null) {
            rawY = motionEvent.getRawY();
        } else {
            rawY = 0.0f;
        }
        float measuredHeight = getMeasuredHeight() + UIUtils.getStatusBarHeight(getContext());
        float translationY = (getTranslationY() + rawY) - this.lastRawY;
        if ((this.canSlideUp && translationY < 0.0f && translationY > (-measuredHeight)) || (this.canSlideDown && translationY > 0.0f)) {
            f = translationY;
        }
        setTranslationY(f);
        if (getTranslationY() >= SLIDE_DOWN_THRESHOLD) {
            onSlideDownTrigger();
        }
        this.lastRawY = rawY;
        return true;
    }

    public boolean com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        Integer numValueOf;
        IBannerWindow iBannerWindow;
        IBannerWindow iBannerWindow2;
        if ((this.canSlideUp || this.canSlideDown) && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                return onTouchDownFlowDown(motionEvent);
            }
            if (numValueOf.intValue() == 2) {
                return shouldIntercept(motionEvent);
            }
            if (numValueOf.intValue() == 1 && (iBannerWindow = this.bannerWindow) != null && iBannerWindow.isShowing() && !this.dismissBySlideDown && (iBannerWindow2 = this.bannerWindow) != null) {
                iBannerWindow2.restartTimer();
            }
        }
        return false;
    }

    private final boolean resetOrHideBannerView(MotionEvent motionEvent) {
        float rawY;
        boolean z;
        float fAbs;
        if (this.dismissBySlideDown) {
            return true;
        }
        float f = 0.0f;
        if (motionEvent != null) {
            rawY = motionEvent.getRawY();
        } else {
            rawY = 0.0f;
        }
        float fCurrentTimeMillis = (rawY - this.touchDownRowY) / (System.currentTimeMillis() - this.lastTime);
        if (getTranslationY() >= 0.0f ? !(getTranslationY() != 0.0f || fCurrentTimeMillis >= -2.0f) : !(Math.abs(getTranslationY()) <= UIUtils.dip2Px(getContext(), SLIDE_UP_HIDE_SPAN) && fCurrentTimeMillis >= -2.0f)) {
            z = true;
        } else {
            z = false;
        }
        float measuredHeight = getMeasuredHeight() + UIUtils.getStatusBarHeight(getContext());
        if (z) {
            f = -measuredHeight;
            fAbs = (Math.abs(getTranslationY() + measuredHeight) * 300.0f) / measuredHeight;
        } else {
            fAbs = (Math.abs(getTranslationY()) * 300.0f) / measuredHeight;
            IBannerWindow iBannerWindow = this.bannerWindow;
            if (iBannerWindow != null) {
                iBannerWindow.restartTimer();
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", getTranslationY(), f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration((long) fAbs);
        if (z) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.aweme.innerpush.banner.view.BannerRootWrapperImpl.resetOrHideBannerView.1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    IBannerWindow iBannerWindow2 = BannerRootWrapperImpl.this.bannerWindow;
                    if (iBannerWindow2 != null) {
                        IBannerWindow.DefaultImpls.dismiss$default(iBannerWindow2, InnerPushDismissReason.USER_DISMISS, false, null, 4, null);
                    }
                }
            });
        }
        objectAnimatorOfFloat.start();
        return true;
    }

    public static boolean com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(BannerRootWrapperImpl bannerRootWrapperImpl, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bannerRootWrapperImpl.com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, bannerRootWrapperImpl);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.v.BannerRootWrapperImpl", "com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BannerRootWrapperImpl bannerRootWrapperImpl, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bannerRootWrapperImpl.com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bannerRootWrapperImpl);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.v.BannerRootWrapperImpl", "com_ss_android_ugc_aweme_innerpush_banner_view_BannerRootWrapperImpl_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
