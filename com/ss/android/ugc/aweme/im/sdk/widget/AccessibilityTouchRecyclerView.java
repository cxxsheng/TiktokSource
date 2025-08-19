package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C0XNL;
import X.C1740710vI2;
import X.InterfaceC680080QfD;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AccessibilityTouchRecyclerView extends RecyclerView {
    public AccessibilityTouchRecyclerView() {
        throw null;
    }

    public final void setAccessibilityCallback(InterfaceC680080QfD callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
    }

    private final boolean getTouchExplorationEnabled() {
        AccessibilityManager accessibilityManager;
        Object systemService = C1740710vI2.LIZJ().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
            return accessibilityManager.isTouchExplorationEnabled();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.AccessibilityTouchRecyclerView", "com_ss_android_ugc_aweme_im_sdk_widget_AccessibilityTouchRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityTouchRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View child, AccessibilityEvent accessibilityEvent) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (accessibilityEvent != null && accessibilityEvent.getEventType() == 32768 && (child.getTag() instanceof String)) {
            Object tag = child.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
            if (TextUtils.equals((String) tag, "talk_back_root_flag")) {
                getTouchExplorationEnabled();
            }
        }
        return super.requestSendAccessibilityEvent(child, accessibilityEvent);
    }
}
