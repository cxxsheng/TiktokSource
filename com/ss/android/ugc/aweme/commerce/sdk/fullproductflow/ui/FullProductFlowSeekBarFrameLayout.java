package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.ui;

import X.C0XNL;
import X.C10834045l;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SupportSeekBarFrameLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FullProductFlowSeekBarFrameLayout extends SupportSeekBarFrameLayout {
    public int j;

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    public final void setRadius(int i) {
        this.j = i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.j > 0) {
            setClipToOutline(true);
            setOutlineProvider(new C10834045l(this.j, measuredWidth, measuredHeight));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.seekbar.SupportSeekBarFrameLayout, com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ful4.ui.FullProductFlowSeekBarFrameLayout", "com_ss_android_ugc_aweme_commerce_sdk_fullproductflow_ui_FullProductFlowSeekBarFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullProductFlowSeekBarFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        new Path();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.j > 0) {
            setClipToOutline(true);
            setOutlineProvider(new C10834045l(this.j, i, i2));
        }
    }
}
