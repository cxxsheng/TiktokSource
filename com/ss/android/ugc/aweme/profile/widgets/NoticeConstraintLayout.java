package com.ss.android.ugc.aweme.profile.widgets;

import X.C0XNL;
import X.InterfaceC1323970kRs;
import X.InterfaceC1324040kRz;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.NestedScrollingChildHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ProfileOnMeasureOpt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class NoticeConstraintLayout extends ConstraintLayout implements InterfaceC1323970kRs {
    public final Lazy a;
    public boolean b;
    public float c;
    public float d;
    public float e;

    @Override // X.InterfaceC1323970kRs
    public final void LLJILJIL() {
        this.b = true;
    }

    @Override // X.InterfaceC1323970kRs
    public final void LLLLJI() {
        this.b = false;
    }

    public final InterfaceC1324040kRz getMListener() {
        return null;
    }

    public final void setMListener(InterfaceC1324040kRz interfaceC1324040kRz) {
    }

    private final NestedScrollingChildHelper getChildScrollHelper() {
        return (NestedScrollingChildHelper) this.a.getValue();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.wid.NoticeConstraintLayout", "com_ss_android_ugc_aweme_profile_widgets_NoticeConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            this.c = ev.getY();
            this.d = ev.getY();
            this.e = ev.getX();
        } else if (actionMasked == 2) {
            if (this.e == Float.MIN_VALUE) {
                this.e = ev.getX();
            }
            if (this.c == Float.MIN_VALUE || this.d == Float.MIN_VALUE) {
                this.c = ev.getY();
                this.d = ev.getY();
            }
        } else if (actionMasked == 1 || actionMasked == 3) {
            ev.getX();
            ev.getY();
            this.c = Float.MIN_VALUE;
            this.d = Float.MIN_VALUE;
            this.e = Float.MIN_VALUE;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoticeConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        if (ProfileOnMeasureOpt.LIZ() && this.b) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
        } else {
            super.onMeasure(i, i2);
        }
        if (ProfileOnMeasureOpt.LIZ() && this.b) {
            this.b = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 600));
        this.c = Float.MIN_VALUE;
        this.d = Float.MIN_VALUE;
        this.e = Float.MIN_VALUE;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
