package com.bytedance.ies.uikit.layout;

import X.C0XNL;
import android.content.Context;
import android.graphics.Rect;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.util.SafeViewManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;

/* loaded from: classes23.dex */
public class SafeViewLayout extends FrameLayout {
    public boolean com_bytedance_ies_uikit_layout_SafeViewLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_layout_SafeViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static boolean isMainThread() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!isMainThread()) {
            uploadError();
        }
        super.requestLayout();
    }

    public void uploadError() {
        if (SafeViewManager.getCallBack() != null) {
            SafeViewManager.getCallBack().callBack(new HashMap());
        }
    }

    public SafeViewLayout(Context context) {
        super(context);
    }

    public SafeViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        if (!isMainThread()) {
            uploadError();
        }
        return super.invalidateChildInParent(iArr, rect);
    }

    public static boolean com_bytedance_ies_uikit_layout_SafeViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SafeViewLayout safeViewLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(safeViewLayout.com_bytedance_ies_uikit_layout_SafeViewLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, safeViewLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.lay.SafeViewLayout", "com_bytedance_ies_uikit_layout_SafeViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SafeViewLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
