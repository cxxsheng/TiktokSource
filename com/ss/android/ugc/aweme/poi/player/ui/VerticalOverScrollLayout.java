package com.ss.android.ugc.aweme.poi.player.ui;

import X.C0XNL;
import X.InterfaceC1228440hxn;
import X.InterpolatorC1228420hxl;
import Y.AUListenerS211S0100000_26;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VerticalOverScrollLayout extends RelativeLayout implements NestedScrollingParent2 {
    public final NestedScrollingParentHelper a;
    public final InterpolatorC1228420hxl b;
    public int c;
    public int d;
    public ValueAnimator e;
    public boolean f;
    public boolean g;
    public InterfaceC1228440hxn h;

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    public final InterfaceC1228440hxn getListener() {
        return this.h;
    }

    public final void setBottomOverScroll(boolean z) {
        this.g = z;
    }

    public final void setListener(InterfaceC1228440hxn interfaceC1228440hxn) {
        this.h = interfaceC1228440hxn;
    }

    public final void setTopOverScroll(boolean z) {
        this.f = z;
    }

    public final void LIZ(int i) {
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i;
        float f = LivePhotoEditExperiments.DEFAULT;
        float f2 = fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY / f;
        InterpolatorC1228420hxl interpolatorC1228420hxl = this.b;
        float fAbs = Math.abs(f2);
        interpolatorC1228420hxl.getClass();
        int iLog = (int) (((((float) Math.log(1 - fAbs)) / ((float) Math.log(0.8f))) / 2) * f);
        this.d = iLog;
        if (f2 < 0.0f) {
            iLog = -iLog;
        }
        this.d = iLog;
        scrollBy(0, i);
    }

    public final void LIZIZ(int i) {
        if (i > 0) {
            if (!this.g) {
                return;
            }
        } else if (i < 0 && !this.f) {
            return;
        }
        this.d = i;
        InterpolatorC1228420hxl interpolatorC1228420hxl = this.b;
        float f = LivePhotoEditExperiments.DEFAULT;
        int interpolation = (int) (f * interpolatorC1228420hxl.getInterpolation(Math.abs(i / f)));
        if (this.d < 0) {
            scrollTo(0, -interpolation);
        } else {
            scrollTo(0, interpolation);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.ui.VerticalOverScrollLayout", "com_ss_android_ugc_aweme_poi_player_ui_VerticalOverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        InterfaceC1228440hxn interfaceC1228440hxn = this.h;
        if (interfaceC1228440hxn != null) {
            interfaceC1228440hxn.LIZIZ(i2);
        }
        super.scrollTo(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalOverScrollLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = new NestedScrollingParentHelper(this);
        this.b = new InterpolatorC1228420hxl();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.a.onStopNestedScroll(target);
        if (this.d != 0) {
            ValueAnimator valueAnimator = this.e;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.d, 0);
            this.e = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            }
            ValueAnimator valueAnimator2 = this.e;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(200L);
            }
            ValueAnimator valueAnimator3 = this.e;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener(new AUListenerS211S0100000_26(this, 21));
            }
            ValueAnimator valueAnimator4 = this.e;
            if (valueAnimator4 != null) {
                valueAnimator4.start();
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.a.onNestedScrollAccepted(child, target, i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.c = i;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        return isEnabled();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > 0) {
            if (i2 < 0) {
                if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + i2 >= 0) {
                    consumed[1] = i2;
                    LIZ(i2);
                    return;
                } else {
                    int i4 = -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    LIZ(i4);
                    consumed[1] = i4;
                    return;
                }
            }
            return;
        }
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY >= 0 || i2 <= 0) {
            return;
        }
        if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + i2 <= 0) {
            consumed[1] = i2;
            LIZ(i2);
        } else {
            int i5 = -iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
            LIZ(i5);
            consumed[1] = i5;
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.c == 2 && i4 != 0 && i5 == 0) {
            LIZIZ(this.d + i4);
        }
    }
}
