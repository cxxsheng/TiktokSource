package com.ss.android.ugc.aweme.feed.long_press_panel.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPViewMeasureOpt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MaxHeightRelativeLayout extends MeasureOnceRelativeLayout2 {
    public static final /* synthetic */ int v = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f9907t;
    public int u;

    public final int getMaxHeight() {
        return this.f9907t;
    }

    public final void setMaxHeight(int i) {
        this.f9907t = i;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        LJIILIIL(i, 0, false);
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2, X.C2234511CRa, X.C285500B0v, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.MaxHeightRelativeLayout", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_MaxHeightRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxHeightRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setEnableOptimize(((Boolean) LPPViewMeasureOpt.LIZ.getValue()).booleanValue());
        this.f9907t = -1;
    }

    @Override // com.bytedance.highperformanceview.layout.MeasureOnceRelativeLayout2, android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int i3 = this.f9907t;
        if (size > i3) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void LJIILIIL(int i, int i2, boolean z) {
        if (i2 < this.u) {
            return;
        }
        if (z) {
            i2 = 0;
        }
        this.u = i2;
        super.setVisibility(i);
    }
}
