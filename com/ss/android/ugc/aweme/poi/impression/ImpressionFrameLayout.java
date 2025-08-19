package com.ss.android.ugc.aweme.poi.impression;

import X.C0XNL;
import X.C1EP7;
import X.C1EPV;
import X.C2284991EPe;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ImpressionFrameLayout extends FrameLayout implements C1EP7 {
    public final C2284991EPe a;

    @Override // X.C1EP7
    public final void LIZIZ() {
        this.a.LIZJ = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2284991EPe c2284991EPe = this.a;
        c2284991EPe.LJIIIIZZ();
        c2284991EPe.LJI();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        C2284991EPe c2284991EPe = this.a;
        c2284991EPe.LJIIIIZZ();
        c2284991EPe.LJI();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2284991EPe c2284991EPe = this.a;
        c2284991EPe.LIZ();
        QmiHandler.removeCallbacks2(c2284991EPe.LJIIIZ, c2284991EPe.LJIILL);
        c2284991EPe.LIZLLL = false;
        c2284991EPe.LIZJ = false;
        if (!c2284991EPe.LIZIZ) {
            c2284991EPe.LIZJ();
        }
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        C2284991EPe c2284991EPe = this.a;
        c2284991EPe.LIZ();
        QmiHandler.removeCallbacks2(c2284991EPe.LJIIIZ, c2284991EPe.LJIILL);
        c2284991EPe.LIZLLL = false;
        c2284991EPe.LIZJ = false;
        if (!c2284991EPe.LIZIZ) {
            c2284991EPe.LIZJ();
        }
    }

    @Override // X.C1EP7
    public final void LIZ(C1EPV c1epv) {
        this.a.LIZIZ(c1epv);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.imp4.ImpressionFrameLayout", "com_ss_android_ugc_aweme_poi_impression_ImpressionFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImpressionFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C2284991EPe(this);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        this.a.LJFF(i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.LJII();
    }
}
