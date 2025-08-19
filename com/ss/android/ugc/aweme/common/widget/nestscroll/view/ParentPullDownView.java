package com.ss.android.ugc.aweme.common.widget.nestscroll.view;

import X.C0XNL;
import X.C1FUC;
import X.C1FY1;
import X.C1FY3;
import X.C1FY4;
import X.C1FY5;
import X.C1FY6;
import X.C1FY7;
import X.C1IQ3;
import X.C2310451FPc;
import X.C2387041IPr;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.nestscroll.interal.ParentViewScrollStateContext;
import com.ss.android.ugc.aweme.common.widget.nestscroll.view.ParentPullDownView;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollConfig;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS146S0101000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class ParentPullDownView extends View {
    public static final int i;
    public final OverScroller a;
    public long b;
    public ValueAnimator c;
    public C1FY7 d;
    public C1FY5 e;
    public C2387041IPr f;
    public final C1FY3 g;
    public final C1FY1 h;

    public final C1FY5 getHeightChangedListener() {
        return this.e;
    }

    public final C2387041IPr getParentNestedScrollView() {
        return this.f;
    }

    public final int getPullDownHeight() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            return 0;
        }
        return layoutParams.height;
    }

    static {
        int pullDownMaxMs;
        Lazy lazy = ProfileNestedScrollOptExp.LIZIZ;
        if (((ProfileNestedScrollConfig) lazy.getValue()).getRecoveryAnimationOpt()) {
            pullDownMaxMs = ((ProfileNestedScrollConfig) lazy.getValue()).getPullDownMaxMs();
        } else {
            pullDownMaxMs = 600;
        }
        i = pullDownMaxMs;
    }

    public final boolean LIZIZ() {
        C1FY7 c1fy7;
        ValueAnimator valueAnimator = this.c;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((c1fy7 = this.d) != null && c1fy7.isRunning()) || !this.a.isFinished())) {
            return true;
        }
        return false;
    }

    public final void LIZJ() {
        int height;
        C2387041IPr c2387041IPr = this.f;
        if (c2387041IPr != null) {
            height = c2387041IPr.getHeight();
        } else {
            height = 0;
        }
        if (this.c == null && this.d == null && height > 0 && getHeight() < height) {
            ValueAnimator valueAnimator = C2310451FPc.LIZ;
            int height2 = getHeight();
            ALambdaS146S0101000_50 aLambdaS146S0101000_50 = new ALambdaS146S0101000_50(this, height, 1);
            ValueAnimator valueAnimator2 = C2310451FPc.LIZ;
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.cancel();
            valueAnimator2.setIntValues(height2, height);
            valueAnimator2.setDuration(200L);
            valueAnimator2.addUpdateListener(new AUListenerS189S0100000_1(aLambdaS146S0101000_50, 356));
            valueAnimator2.setInterpolator(new DecelerateInterpolator());
            valueAnimator2.start();
            Intrinsics.checkNotNull(valueAnimator2);
            this.c = valueAnimator2;
        }
    }

    public final void LIZLLL() {
        if (this.d == null && this.c == null && getHeight() > 0) {
            if (((ProfileNestedScrollConfig) ProfileNestedScrollOptExp.LIZIZ.getValue()).getRecoveryAnimationOpt()) {
                C1FUC c1fuc = new C1FUC(this, getHeight(), new ALambdaS934S0100000_50(this, 139));
                View view = c1fuc.e.get();
                if (view != null && !c1fuc.c) {
                    c1fuc.d = System.currentTimeMillis();
                    TimonTransmit.android_view_View_postOnAnimation(view, c1fuc);
                    c1fuc.c = true;
                }
                this.d = c1fuc;
                return;
            }
            ValueAnimator valueAnimator = C2310451FPc.LIZ;
            int height = getHeight();
            ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 140);
            final ValueAnimator valueAnimator2 = C2310451FPc.LIZ;
            valueAnimator2.removeAllUpdateListeners();
            valueAnimator2.cancel();
            valueAnimator2.setIntValues(height, 0);
            valueAnimator2.setDuration(200L);
            valueAnimator2.addUpdateListener(new AUListenerS189S0100000_1(aLambdaS934S0100000_50, 357));
            valueAnimator2.setInterpolator(new DecelerateInterpolator());
            valueAnimator2.start();
            Intrinsics.checkNotNull(valueAnimator2);
            this.d = new C1FY7(valueAnimator2) { // from class: X.1FUE
                public final ValueAnimator a;

                @Override // X.C1FY7
                public final void cancel() {
                    this.a.cancel();
                }

                @Override // X.C1FY7
                public final boolean isRunning() {
                    return this.a.isRunning();
                }

                {
                    Intrinsics.checkNotNullParameter(valueAnimator2, "valueAnimator");
                    this.a = valueAnimator2;
                }
            };
        }
    }

    public final void setHeightChangedListener(C1FY5 c1fy5) {
        this.e = c1fy5;
    }

    public final void setParentNestedScrollView(C2387041IPr c2387041IPr) {
        this.f = c2387041IPr;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.nestscroll.v.ParentPullDownView", "com_ss_android_ugc_aweme_common_widget_nestscroll_view_ParentPullDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i2) {
        float fPow;
        ParentViewScrollStateContext sContext$profile_release;
        C2387041IPr c2387041IPr = this.f;
        int pullDownHeight = 0;
        if (c2387041IPr != null && (sContext$profile_release = c2387041IPr.getSContext$profile_release()) != null && sContext$profile_release.LJII) {
            pullDownHeight = getPullDownHeight() + i2;
        } else {
            C1FY3 c1fy3 = this.g;
            int iLIZ = c1fy3.LIZ.LIZ();
            int iLIZIZ = c1fy3.LIZ.LIZIZ();
            float f = 1 - (iLIZIZ / iLIZ);
            if (i2 > 0) {
                fPow = ((float) Math.pow(f, 7)) + 0.3f;
            } else {
                fPow = 1.0f;
            }
            int i3 = iLIZIZ + ((int) (i2 * fPow));
            if (i3 > 0) {
                if (i3 > iLIZ) {
                    pullDownHeight = iLIZ;
                } else {
                    pullDownHeight = i3;
                }
            }
        }
        setCurrentHeight(pullDownHeight);
    }

    public final void setCurrentHeight(int i2) {
        int iLJI;
        ParentViewScrollStateContext sContext$profile_release;
        C1IQ3 nestedScrollProvider$profile_release;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null && layoutParams.height != i2) {
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            C1FY5 c1fy5 = this.e;
            if (c1fy5 != null) {
                c1fy5.LIZ();
            }
            C2387041IPr c2387041IPr = this.f;
            if (c2387041IPr != null) {
                int measuredHeight = c2387041IPr.getMeasuredHeight();
                C2387041IPr c2387041IPr2 = this.f;
                boolean z = false;
                if (c2387041IPr2 != null && (nestedScrollProvider$profile_release = c2387041IPr2.getNestedScrollProvider$profile_release()) != null) {
                    iLJI = nestedScrollProvider$profile_release.LJI();
                } else {
                    iLJI = 0;
                }
                C2387041IPr c2387041IPr3 = this.f;
                if (c2387041IPr3 != null && (sContext$profile_release = c2387041IPr3.getSContext$profile_release()) != null) {
                    if (measuredHeight > 0 && i2 > iLJI) {
                        z = true;
                    }
                    sContext$profile_release.LJIJI = z;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setHeight, height=[");
            sb.append(i2);
            sb.append(']');
            C1FY6.LIZ("NS_ParentPullDownView", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1FY1] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1FY2] */
    public ParentPullDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new OverScroller(context);
        this.g = new C1FY3(new C1FY4() { // from class: X.1FY2
            @Override // X.C1FY4
            public final int LIZIZ() {
                return this.LIZ.getPullDownHeight();
            }

            @Override // X.C1FY4
            public final int LIZ() {
                C1IQ3 nestedScrollProvider$profile_release;
                C2387041IPr parentNestedScrollView = this.LIZ.getParentNestedScrollView();
                if (parentNestedScrollView != null && (nestedScrollProvider$profile_release = parentNestedScrollView.getNestedScrollProvider$profile_release()) != null) {
                    return nestedScrollProvider$profile_release.LJI();
                }
                return 0;
            }
        });
        this.h = new Runnable() { // from class: X.1FY1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ParentPullDownView parentPullDownView = this.a;
                    long j = jCurrentTimeMillis - parentPullDownView.b;
                    if (parentPullDownView.a.computeScrollOffset() && j < ParentPullDownView.i) {
                        int currY = this.a.a.getCurrY();
                        ParentPullDownView parentPullDownView2 = this.a;
                        parentPullDownView2.LIZ(currY - parentPullDownView2.getPullDownHeight());
                        TimonTransmit.android_view_View_postOnAnimation(this.a, this);
                        return;
                    }
                    this.a.a.abortAnimation();
                    C2387041IPr c2387041IPr = this.a.f;
                    if (c2387041IPr != null) {
                        c2387041IPr.getUserStrategy();
                    }
                    this.a.LIZLLL();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.nestscroll.v.ParentPullDownView$runnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }
}
