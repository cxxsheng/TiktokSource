package com.tt.miniapp.component.nativeview.bgplay.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BgPlayFloatLayout extends FrameLayout {
    public float downX;
    public float downY;
    public WindowManager.LayoutParams layoutParams;
    public int layoutX;
    public int layoutY;
    public WindowManager windowManager;

    public boolean com_tt_miniapp_component_nativeview_bgplay_view_BgPlayFloatLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_bgplay_view_BgPlayFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BgPlayFloatLayout(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.windowManager != null && this.layoutParams != null) {
            int action = ev.getAction();
            if (action != 0) {
                if (action != 2) {
                    if (action == 3) {
                        WindowManager.LayoutParams layoutParams = this.layoutParams;
                        Intrinsics.checkNotNull(layoutParams);
                        this.layoutX = layoutParams.x;
                        WindowManager.LayoutParams layoutParams2 = this.layoutParams;
                        Intrinsics.checkNotNull(layoutParams2);
                        this.layoutY = layoutParams2.y;
                    }
                } else {
                    float rawX = ev.getRawX();
                    float rawY = ev.getRawY();
                    int i = (int) (rawX - this.downX);
                    int i2 = (int) (rawY - this.downY);
                    WindowManager.LayoutParams layoutParams3 = this.layoutParams;
                    Intrinsics.checkNotNull(layoutParams3);
                    layoutParams3.x = this.layoutX - i;
                    WindowManager.LayoutParams layoutParams4 = this.layoutParams;
                    Intrinsics.checkNotNull(layoutParams4);
                    layoutParams4.y = this.layoutY + i2;
                    WindowManager windowManager = this.windowManager;
                    if (windowManager != null) {
                        windowManager.updateViewLayout(this, this.layoutParams);
                    }
                }
            } else {
                this.downX = ev.getRawX();
                this.downY = ev.getRawY();
                WindowManager.LayoutParams layoutParams5 = this.layoutParams;
                Intrinsics.checkNotNull(layoutParams5);
                this.layoutX = layoutParams5.x;
                WindowManager.LayoutParams layoutParams6 = this.layoutParams;
                Intrinsics.checkNotNull(layoutParams6);
                this.layoutY = layoutParams6.y;
            }
            return super.dispatchTouchEvent(ev);
        }
        return false;
    }

    public final void onAttach(WindowManager windowManager, WindowManager.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(windowManager, "windowManager");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        this.windowManager = windowManager;
        this.layoutParams = layoutParams;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BgPlayFloatLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_component_nativeview_bgplay_view_BgPlayFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BgPlayFloatLayout bgPlayFloatLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(bgPlayFloatLayout.com_tt_miniapp_component_nativeview_bgplay_view_BgPlayFloatLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, bgPlayFloatLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.bgp.v.BgPlayFloatLayout", "com_tt_miniapp_component_nativeview_bgplay_view_BgPlayFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgPlayFloatLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
