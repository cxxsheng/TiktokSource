package com.lynx.tasm.behavior.ui.view;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes45.dex */
public class ComponentView extends AndroidView {
    public int mPosition;

    public boolean com_lynx_tasm_behavior_ui_view_ComponentView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.view.AndroidView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_lynx_tasm_behavior_ui_view_ComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public int getPosition() {
        return this.mPosition;
    }

    public ComponentView(Context context) {
        super(context);
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    public static boolean com_lynx_tasm_behavior_ui_view_ComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ComponentView componentView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(componentView.com_lynx_tasm_behavior_ui_view_ComponentView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, componentView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
