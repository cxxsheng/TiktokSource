package com.ss.android.ugc.aweme.dito.poi.player.ui;

import X.C0XNL;
import X.InterfaceC1228440hxn;
import X.InterpolatorC1228450hxo;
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
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HorizontalOverScrollLayout extends RelativeLayout implements NestedScrollingParent2 {
    public WeakReference<View> a;
    public final NestedScrollingParentHelper b;
    public final InterpolatorC1228450hxo c;
    public int d;
    public int e;
    public int f;
    public ValueAnimator g;
    public InterfaceC1228440hxn h;

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    public final InterfaceC1228440hxn getListener() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a = null;
    }

    public final void setListener(InterfaceC1228440hxn interfaceC1228440hxn) {
        this.h = interfaceC1228440hxn;
    }

    public final void setMaxOverScrollDistance(int i) {
        this.e = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.pl.ui.HorizontalOverScrollLayout", "com_ss_android_ugc_aweme_dito_poi_player_ui_HorizontalOverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i) {
        View view;
        int i2;
        WeakReference<View> weakReference = this.a;
        if (weakReference != null && (view = weakReference.get()) != null) {
            int left = view.getLeft();
            this.f = i;
            float interpolation = this.c.getInterpolation(Math.abs(i / this.e));
            if (this.f > 0) {
                i2 = -((int) (this.e * interpolation));
            } else {
                i2 = (int) (this.e * interpolation);
            }
            ViewCompat.offsetLeftAndRight(view, i2 - left);
            InterfaceC1228440hxn interfaceC1228440hxn = this.h;
            if (interfaceC1228440hxn != null) {
                interfaceC1228440hxn.LIZIZ(view.getLeft());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalOverScrollLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.b = new NestedScrollingParentHelper(this);
        this.c = new InterpolatorC1228450hxo();
        this.e = LivePhotoEditExperiments.DEFAULT;
    }

    public final void LIZ(int i, View view) {
        float left = (i - view.getLeft()) / this.e;
        InterpolatorC1228450hxo interpolatorC1228450hxo = this.c;
        float fAbs = Math.abs(left);
        interpolatorC1228450hxo.getClass();
        int iLog = (int) (((((float) Math.log(1 - fAbs)) / ((float) Math.log(0.8f))) / 2) * this.e);
        this.f = iLog;
        if (left < 0.0f) {
            iLog = -iLog;
        }
        this.f = iLog;
        ViewCompat.offsetLeftAndRight(view, -i);
        InterfaceC1228440hxn interfaceC1228440hxn = this.h;
        if (interfaceC1228440hxn != null) {
            interfaceC1228440hxn.LIZIZ(view.getLeft());
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        View view;
        int left;
        InterfaceC1228440hxn interfaceC1228440hxn;
        Intrinsics.checkNotNullParameter(target, "target");
        this.b.onStopNestedScroll(target);
        if (this.f != 0) {
            ValueAnimator valueAnimator = this.g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f, 0);
            this.g = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            }
            ValueAnimator valueAnimator2 = this.g;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(200L);
            }
            ValueAnimator valueAnimator3 = this.g;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener(new AUListenerS211S0100000_26(this, 41));
            }
            ValueAnimator valueAnimator4 = this.g;
            if (valueAnimator4 != null) {
                valueAnimator4.start();
            }
            WeakReference<View> weakReference = this.a;
            if (weakReference != null && (view = weakReference.get()) != null && (left = view.getLeft()) < 0 && Math.abs(left) > this.e * 0.5f && (interfaceC1228440hxn = this.h) != null) {
                interfaceC1228440hxn.LIZ();
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.b.onNestedScrollAccepted(child, target, i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        this.a = new WeakReference<>(child);
        this.d = i;
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        return isEnabled();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        View view;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        WeakReference<View> weakReference = this.a;
        if (weakReference != null && (view = weakReference.get()) != null) {
            int left = view.getLeft();
            if (left > 0) {
                if (i > 0) {
                    if (left - i >= 0) {
                        consumed[0] = i;
                        LIZ(i, view);
                        return;
                    } else {
                        consumed[0] = left;
                        LIZ(left, view);
                        return;
                    }
                }
                return;
            }
            if (left >= 0 || i >= 0) {
                return;
            }
            if (left - i <= 0) {
                consumed[0] = i;
                LIZ(i, view);
            } else {
                consumed[0] = left;
                LIZ(left, view);
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.d == 1 && i3 != 0 && i5 == 0) {
            LIZIZ(this.f + i3);
        }
    }
}
