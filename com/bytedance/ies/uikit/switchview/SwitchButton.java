package com.bytedance.ies.uikit.switchview;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class SwitchButton extends SwitchBase {
    public OnCheckStateChangeListener mOnCheckStateChangeListener;

    public interface OnCheckStateChangeListener {
        boolean beforeChange(SwitchButton switchButton, boolean z);
    }

    public boolean com_bytedance_ies_uikit_switchview_SwitchButton__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ies.uikit.switchview.SwitchBase, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_switchview_SwitchButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setCheckedWithListener(!isChecked());
    }

    @Override // com.bytedance.ies.uikit.switchview.SwitchBase
    public void animateThumbToCheckedState(boolean z) {
        setCheckedWithListener(z);
    }

    public void setOnCheckStateChangeListener(OnCheckStateChangeListener onCheckStateChangeListener) {
        this.mOnCheckStateChangeListener = onCheckStateChangeListener;
    }

    public SwitchButton(Context context) {
        super(context);
    }

    public void setCheckedWithListener(boolean z) {
        if (z == isChecked()) {
            return;
        }
        OnCheckStateChangeListener onCheckStateChangeListener = this.mOnCheckStateChangeListener;
        if (onCheckStateChangeListener != null && !onCheckStateChangeListener.beforeChange(this, z)) {
            setChecked(!z);
        } else {
            setChecked(z);
        }
    }

    public SwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_ies_uikit_switchview_SwitchButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SwitchButton switchButton, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(switchButton.com_bytedance_ies_uikit_switchview_SwitchButton__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, switchButton);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.switchview.SwitchButton", "com_bytedance_ies_uikit_switchview_SwitchButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SwitchButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
