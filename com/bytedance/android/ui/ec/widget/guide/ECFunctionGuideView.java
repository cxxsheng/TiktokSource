package com.bytedance.android.ui.ec.widget.guide;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class ECFunctionGuideView extends FrameLayout {

    public interface FunctionLayer {
        FrameLayout.LayoutParams getLayerParams();

        View getView();
    }

    public ECFunctionGuideView addFunctionLayer(FunctionLayer functionLayer) {
        if (functionLayer != null) {
            View view = functionLayer.getView();
            FrameLayout.LayoutParams layerParams = functionLayer.getLayerParams();
            if (view != null && layerParams != null) {
                addView(view, layerParams);
            }
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent != null) {
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                if (!zDispatchTouchEvent) {
                    setVisibility(8);
                }
            } else if (action == 1) {
                setVisibility(8);
                return zDispatchTouchEvent;
            }
        }
        return zDispatchTouchEvent;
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
                CatcherTrace.reportThrowable(e, "c.b.a.ui.e.w.gu.ECFunctionGuideView", "com_bytedance_android_ui_ec_widget_guide_ECFunctionGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ECFunctionGuideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
