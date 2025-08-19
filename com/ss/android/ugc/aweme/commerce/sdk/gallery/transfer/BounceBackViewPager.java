package com.ss.android.ugc.aweme.commerce.sdk.gallery.transfer;

import X.C0XNL;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.gallery.transfer.BounceBackViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class BounceBackViewPager extends ViewPager {
    public final OverscrollEffect a;
    public final Camera b;
    public ViewPager.OnPageChangeListener c;
    public float d;
    public int e;
    public int f;
    public float g;
    public final int h;
    public float i;
    public int j;
    public int k;

    public int getOverscrollAnimationDuration() {
        return this.j;
    }

    public float getOverscrollTranslation() {
        return this.i;
    }

    public class OverscrollEffect {
        public Animator mAnimator;
        public float mOverscroll;

        public void onRelease() {
            Animator animator = this.mAnimator;
            if (animator != null && animator.isRunning()) {
                TimonTransmit.android_animation_Animator_addListener(this.mAnimator, new Animator.AnimatorListener() { // from class: X.0X5d
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        this.a.startAnimation(0.0f);
                    }
                });
                this.mAnimator.cancel();
            } else {
                startAnimation(0.0f);
            }
        }

        public boolean isOverscrolling() {
            BounceBackViewPager bounceBackViewPager = BounceBackViewPager.this;
            if (bounceBackViewPager.f == 0 && this.mOverscroll < 0.0f) {
                return true;
            }
            if (bounceBackViewPager.getAdapter().getCount() - 1 == BounceBackViewPager.this.f && this.mOverscroll > 0.0f) {
                return true;
            }
            return false;
        }

        public OverscrollEffect() {
        }

        public void setPull(float f) {
            this.mOverscroll = f;
            BounceBackViewPager bounceBackViewPager = BounceBackViewPager.this;
            for (int i = 0; i < bounceBackViewPager.getChildCount(); i++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bounceBackViewPager, i).invalidate();
            }
        }

        public void startAnimation(float f) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "pull", this.mOverscroll, f);
            this.mAnimator = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            this.mAnimator.setDuration((long) (BounceBackViewPager.this.j * Math.abs(f - this.mOverscroll)));
            this.mAnimator.start();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.c = onPageChangeListener;
    }

    public void setOverscrollAnimationDuration(int i) {
        this.j = i;
    }

    public void setOverscrollTranslation(int i) {
        this.i = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.tra.bou", "dis2toe", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.gal.tra.bou", "dis2toe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        }
    }

    public BounceBackViewPager(Context context) {
        super(context, null);
        this.a = new OverscrollEffect();
        this.b = new Camera();
        this.k = 0;
        setStaticTransformationsEnabled(true);
        this.h = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
        super.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0X5c
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.c;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageSelected(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.c;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrollStateChanged(i);
                }
                if (i == 0) {
                    this.a.g = 0.0f;
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                ViewPager.OnPageChangeListener onPageChangeListener = this.a.c;
                if (onPageChangeListener != null) {
                    onPageChangeListener.onPageScrolled(i, f, i2);
                }
                BounceBackViewPager bounceBackViewPager = this.a;
                bounceBackViewPager.f = i;
                bounceBackViewPager.g = f;
                bounceBackViewPager.k = i;
                for (int i3 = 0; i3 < bounceBackViewPager.getChildCount(); i3++) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(bounceBackViewPager, i3).invalidate();
                }
            }
        });
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f0403f1, R.attr.__res_0x7f0403f2});
        this.i = typedArrayObtainStyledAttributes.getDimension(1, 400.0f);
        this.j = typedArrayObtainStyledAttributes.getInt(0, 400);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = false;
        try {
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if (action == 5) {
                    int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                    this.d = MotionEventCompat.getX(motionEvent, actionIndex);
                    this.e = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                }
            } else {
                this.d = motionEvent.getX();
                this.e = MotionEventCompat.getPointerId(motionEvent, 0);
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.tra.bou", "com_ss_android_ugc_aweme_commerce_sdk_gallery_transfer_BounceBackViewPager__onInterceptTouchEvent$___twin___", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.gal.tra.bou", "com_ss_android_ugc_aweme_commerce_sdk_gallery_transfer_BounceBackViewPager__onInterceptTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.gal.tra.bou", "com_ss_android_ugc_aweme_commerce_sdk_gallery_transfer_BounceBackViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010c  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.gallery.transfer.BounceBackViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean getChildStaticTransformation(View view, Transformation transformation) {
        boolean z;
        float fMax;
        if (view.getWidth() == 0) {
            return false;
        }
        int i = this.f;
        if (i != 0 && i != getAdapter().getCount() - 1) {
            z = false;
        } else {
            z = true;
        }
        if (!this.a.isOverscrolling() || !z) {
            return false;
        }
        float width = getWidth() / 2;
        int height = getHeight() / 2;
        transformation.getMatrix().reset();
        float f = this.i;
        float f2 = this.a.mOverscroll;
        if (f2 > 0.0f) {
            fMax = Math.min(f2, 1.0f);
        } else {
            fMax = Math.max(f2, -1.0f);
        }
        this.b.save();
        this.b.translate(-(f * fMax), 0.0f, 0.0f);
        this.b.getMatrix(transformation.getMatrix());
        this.b.restore();
        transformation.getMatrix().preTranslate(-width, -height);
        transformation.getMatrix().postTranslate(width, height);
        if (getChildCount() == 1) {
            invalidate();
            return true;
        }
        view.invalidate();
        return true;
    }
}
