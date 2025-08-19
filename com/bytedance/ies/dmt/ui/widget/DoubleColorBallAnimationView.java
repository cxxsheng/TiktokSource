package com.bytedance.ies.dmt.ui.widget;

import X.C0XNL;
import X.C1EI9;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.doubleballV2.DoubleV2Scene;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes36.dex */
public class DoubleColorBallAnimationView extends RelativeLayout {
    public com.bytedance.dux.drawable.DoubleColorBallAnimationView a;

    public DoubleColorBallAnimationView() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public final boolean LIZ() {
        return this.a.isAnimating();
    }

    public final void LIZIZ() {
        ToolsExtKt.LIZ("widget/DoubleColorBallAnimationView>>>startAnimate");
        this.a.startAnimate();
    }

    public final void LIZJ() {
        ToolsExtKt.LIZ("widget/DoubleColorBallAnimationView>>>stopAnimate");
        this.a.stopAnimate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ToolsExtKt.LIZ("widget/DoubleColorBallAnimationView>>>onDetachedFromWindow");
            this.a.stopAnimate();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.DoubleColorBallAnimationView", "odet2fwi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setCycleBias(int i) {
        this.a.setCycleBias(i);
    }

    public void setProgress(float f) {
        this.a.setProgress(f);
    }

    public void setProgressBarInfo(int i) {
        this.a.setProgressBarInfo(i);
    }

    public void setStartAnimationAfterAttach(boolean z) {
        this.a.setStartAnimationAfterAttach(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.a.setVisibility(i);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.DoubleColorBallAnimationView", "com_bytedance_ies_dmt_ui_widget_DoubleColorBallAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, DoubleV2Scene.defaultscene.name());
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet, int i, String str) {
        super(context, attributeSet, i);
        if (com.bytedance.dux.drawable.DoubleColorBallAnimationView.LIZLLL()) {
            try {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04050f});
                String string = typedArrayObtainStyledAttributes.getString(0);
                if (string != null && !string.isEmpty()) {
                    str = string;
                }
                typedArrayObtainStyledAttributes.recycle();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.w.DoubleColorBallAnimationView", "in", "java/lang/Exception", ProfileManager.VERSION);
                C1EI9.LIZIZ("DuxLogger", "DoubleColorBall init get attribute error", e);
            }
        }
        com.bytedance.dux.drawable.DoubleColorBallAnimationView doubleColorBallAnimationView = new com.bytedance.dux.drawable.DoubleColorBallAnimationView(context, attributeSet, str);
        this.a = doubleColorBallAnimationView;
        addView(doubleColorBallAnimationView, new ViewGroup.LayoutParams(-1, -1));
    }
}
