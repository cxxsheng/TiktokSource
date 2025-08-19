package com.ss.android.ugc.aweme.im.business.readedpage.lazy;

import X.AbstractC1707180uPx;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DmLikeExprViewWrapper extends LinearLayout {
    public AbstractC1707180uPx a;
    public boolean b;
    public boolean c;
    public int d;
    public Function1<? super Integer, Unit> e;

    public final void setSender(boolean z) {
    }

    public final boolean getEnableHeightChangedCallback() {
        return this.b;
    }

    public final boolean getHasInit() {
        return this.c;
    }

    public final int getLastBottom() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d = 0;
    }

    public final void setEnableHeightChangedCallback(boolean z) {
        this.b = z;
    }

    public final void setHasInit(boolean z) {
        this.c = z;
    }

    public final void setLastBottom(int i) {
        this.d = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.laz2.DmLikeExprViewWrapper", "com_ss_android_ugc_aweme_im_business_readedpage_lazy_DmLikeExprViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DmLikeExprViewWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Function1<? super Integer, Unit> function1;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i4 - this.d;
        if (i5 != 0 && (function1 = this.e) != null) {
            function1.invoke(Integer.valueOf(i5));
        }
        this.d = i4;
    }
}
