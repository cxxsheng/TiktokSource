package com.bytedance.ies.uikit.layout;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class UnPressableRelativeLayout extends RelativeLayout {
    public boolean com_bytedance_ies_uikit_layout_UnPressableRelativeLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_layout_UnPressableRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
    }

    public UnPressableRelativeLayout(Context context) {
        super(context);
    }

    public UnPressableRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_ies_uikit_layout_UnPressableRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(UnPressableRelativeLayout unPressableRelativeLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(unPressableRelativeLayout.com_bytedance_ies_uikit_layout_UnPressableRelativeLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, unPressableRelativeLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.lay.UnPressableRelativeLayout", "com_bytedance_ies_uikit_layout_UnPressableRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public UnPressableRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
