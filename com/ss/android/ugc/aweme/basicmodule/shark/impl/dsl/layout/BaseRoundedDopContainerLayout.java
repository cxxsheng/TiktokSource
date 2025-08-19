package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout;

import X.AbstractC1420905aW;
import X.C0O9G;
import X.C0XNL;
import X.C1003000c6B;
import X.C969670bEQ;
import X.InterfaceC1002990c6A;
import X.InterfaceC969680bER;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class BaseRoundedDopContainerLayout extends AbstractC1420905aW implements InterfaceC969680bER {
    public int c;
    public float d;
    public float e;
    public final Lazy f;
    public final Lazy g;

    public final int getMOverflow() {
        return this.c;
    }

    private final RoundClipHelper getHelper() {
        return (RoundClipHelper) this.g.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final C1003000c6B getAdapter() {
        return (C1003000c6B) this.f.getValue();
    }

    public final void setMOverflow(int i) {
        this.c = i;
    }

    public final void setOverflow(int i) {
        this.c = i;
    }

    public void setRadius(List<Float> list) {
        C969670bEQ.LIZ(this, list);
    }

    public void setBorderColor(int i) {
        getHelper().LJIIJ = i;
    }

    public void setBorderWidth(float f) {
        getHelper().LJIIIZ = f;
    }

    @Override // X.AbstractC1420905aW
    public final boolean LJIJJLI(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isClickable() && this.c != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getHelper().LJ(canvas);
        super.onDraw(canvas);
        getHelper().LIZIZ(canvas);
    }

    public final void setCanScroll(boolean z) {
        Object layoutManager = getLayoutManager();
        if (!(layoutManager instanceof InterfaceC1002990c6A)) {
            layoutManager = null;
        }
        InterfaceC1002990c6A interfaceC1002990c6A = (InterfaceC1002990c6A) layoutManager;
        if (interfaceC1002990c6A != null) {
            interfaceC1002990c6A.setCanScroll(z);
        }
    }

    public void setRadius(int i) {
        getHelper().LJFF(i);
    }

    @Override // X.AbstractC1420905aW, androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.BaseRoundedDopContainerLayout", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_BaseRoundedDopContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C0O9G listener = getListener();
        if (listener != null) {
            listener.onInterceptTouchEvent(this, ev);
        }
        float x = ev.getX();
        float y = ev.getY();
        int action = ev.getAction();
        boolean z = false;
        if (action != 0) {
            if (action == 2) {
                RecyclerView.LayoutManager layoutManager = getLayoutManager();
                if (layoutManager != null) {
                    float f = this.d - x;
                    float f2 = this.e - y;
                    if (((Math.abs(f) > 8.0f && layoutManager.canScrollHorizontally()) || (Math.abs(f2) > 8.0f && layoutManager.canScrollVertically())) && this.c == 2) {
                        super.requestDisallowInterceptTouchEvent(true);
                        z = true;
                    }
                }
                this.d = x;
                this.e = y;
            }
        } else {
            this.d = x;
            this.e = y;
            super.onInterceptTouchEvent(ev);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.BaseRoundedDopContainerLayout", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_BaseRoundedDopContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRoundedDopContainerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 1;
        setOverScrollMode(2);
        setClipToPadding(false);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 184));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 185));
    }

    public final void LJJ(float f, float f2, float f3, float f4) {
        getHelper().LJI(f, f2, f3, f4);
    }

    @Override // X.InterfaceC969680bER
    public final void setRadius(int i, int i2, int i3, int i4) {
        getHelper().LJI(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ((RectF) getHelper().LIZIZ.getValue()).set(0.0f, 0.0f, i, i2);
    }
}
