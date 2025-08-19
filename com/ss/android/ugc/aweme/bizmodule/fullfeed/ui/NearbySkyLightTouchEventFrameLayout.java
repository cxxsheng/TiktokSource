package com.ss.android.ugc.aweme.bizmodule.fullfeed.ui;

import X.C0XNL;
import X.C999310c0E;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.CustomInterceptTouchEventFrameLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class NearbySkyLightTouchEventFrameLayout extends FrameLayout {
    public boolean a;
    public float b;
    public float c;
    public long d;
    public final int e;
    public C999310c0E f;
    public Function0<Unit> g;
    public Function2<? super Float, ? super Float, Boolean> h;
    public boolean i;
    public Function0<Unit> j;
    public boolean k;
    public float l;

    public final Function0<Unit> getCallBack() {
        return this.g;
    }

    public final float getMagicDy() {
        return this.l;
    }

    public final boolean getMapSlideIntercept() {
        return this.k;
    }

    public final Function0<Unit> getMapSlideInterceptCallback() {
        return this.j;
    }

    public final boolean getNeedIntercept() {
        return this.i;
    }

    public final Function2<Float, Float, Boolean> getScrollPredicate() {
        return this.h;
    }

    public final C999310c0E getSkylightViewModel() {
        return this.f;
    }

    public final void setMagicDy(float f) {
        this.l = f;
    }

    public final void setMapSlideIntercept(boolean z) {
        this.k = z;
    }

    public final void setNeedIntercept(boolean z) {
        this.i = z;
    }

    public final void setSkylightViewModel(C999310c0E c999310c0E) {
        this.f = c999310c0E;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
    }

    public final void setCallBack(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.g = function0;
    }

    public final void setMapSlideInterceptCallback(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.j = function0;
    }

    public final void setScrollPredicate(Function2<? super Float, ? super Float, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.h = function2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        C999310c0E c999310c0E;
        Intrinsics.checkNotNullParameter(ev, "ev");
        float f = this.l;
        if (f != 0.0f) {
            ev.offsetLocation(0.0f, f);
        }
        if (ev.getY() < this.e && (c999310c0E = this.f) != null && c999310c0E.U) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.NearbySkyLightTouchEventFrameLayout", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_NearbySkyLightTouchEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        C999310c0E c999310c0E;
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.onInterceptTouchEvent(ev);
        boolean z = false;
        if (ev.getY() >= this.e || (c999310c0E = this.f) == null || !c999310c0E.U) {
            this.a = false;
            if (ev.getAction() == 0) {
                this.b = ev.getX();
                this.c = ev.getY();
                ev.getRawX();
                ev.getRawY();
                this.d = System.currentTimeMillis();
            }
            int action = ev.getAction();
            if (action != 1) {
                if (action == 2 && this.i) {
                    float x = ev.getX() - this.b;
                    float y = ev.getY() - this.c;
                    float fAbs = Math.abs(x);
                    float f = CustomInterceptTouchEventFrameLayout.a;
                    if (fAbs <= f && Math.abs(y) <= f) {
                        if (System.currentTimeMillis() - this.d > ViewConfiguration.getDoubleTapTimeout()) {
                            this.g.invoke();
                            this.a = true;
                        }
                    } else if (this.h.invoke(Float.valueOf(x), Float.valueOf(y)).booleanValue()) {
                        this.g.invoke();
                        this.a = true;
                    }
                }
            } else if (this.i) {
                float x2 = ev.getX() - this.b;
                float y2 = ev.getY() - this.c;
                float fAbs2 = Math.abs(x2);
                float f2 = CustomInterceptTouchEventFrameLayout.a;
                if (fAbs2 < f2 && Math.abs(y2) < f2) {
                    this.g.invoke();
                    this.a = true;
                }
            }
            z = this.a;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.ui.NearbySkyLightTouchEventFrameLayout", "com_ss_android_ugc_aweme_bizmodule_fullfeed_ui_NearbySkyLightTouchEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbySkyLightTouchEventFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = ScreenUtils.getStatusBarHeight();
        this.g = AFLambdaS300S0000000_4.get$arr$(198);
        this.h = (NearbySkyLightTouchEventFrameLayout$scrollPredicate$1) new Function2<Float, Float, Boolean>() { // from class: com.ss.android.ugc.aweme.bizmodule.fullfeed.ui.NearbySkyLightTouchEventFrameLayout$scrollPredicate$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2) {
                f.floatValue();
                f2.floatValue();
                return Boolean.FALSE;
            }
        };
        this.j = AFLambdaS300S0000000_4.get$arr$(199);
    }
}
