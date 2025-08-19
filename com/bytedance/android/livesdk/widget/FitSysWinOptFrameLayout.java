package com.bytedance.android.livesdk.widget;

import X.C04MI;
import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.ILiveCheckDraw;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FitSysWinOptFrameLayout extends FrameLayout {
    public final Boolean a;

    @Override // android.view.View
    public final void requestApplyInsets() {
        if (this.a.booleanValue()) {
            return;
        }
        super.requestApplyInsets();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestFitSystemWindows() {
        if (this.a.booleanValue()) {
            return;
        }
        super.requestFitSystemWindows();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FitSysWinOptFrameLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C04MI.LIZ.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.FitSysWinOptFrameLayout", "com_bytedance_android_livesdk_widget_FitSysWinOptFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FitSysWinOptFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C04MI.LIZ.getValue();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (ILiveCheckDraw.LIZ(view) && super.drawChild(canvas, view, j)) {
            return true;
        }
        return false;
    }
}
