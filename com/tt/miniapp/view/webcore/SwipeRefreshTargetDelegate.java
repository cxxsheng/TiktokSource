package com.tt.miniapp.view.webcore;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class SwipeRefreshTargetDelegate extends RelativeLayout {
    public boolean com_tt_miniapp_view_webcore_SwipeRefreshTargetDelegate__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_view_webcore_SwipeRefreshTargetDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public SwipeRefreshTargetDelegate(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (getChildCount() > 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).canScrollHorizontally(i);
        }
        return super.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (getChildCount() > 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).canScrollVertically(i);
        }
        return super.canScrollVertically(i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("SwipeRefreshTargetDelegate can host only one direct child");
    }

    public SwipeRefreshTargetDelegate(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
            return;
        }
        throw new IllegalStateException("SwipeRefreshTargetDelegate can host only one direct child");
    }

    public static boolean com_tt_miniapp_view_webcore_SwipeRefreshTargetDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SwipeRefreshTargetDelegate swipeRefreshTargetDelegate, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeRefreshTargetDelegate.com_tt_miniapp_view_webcore_SwipeRefreshTargetDelegate__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, swipeRefreshTargetDelegate);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.web8.SwipeRefreshTargetDelegate", "com_tt_miniapp_view_webcore_SwipeRefreshTargetDelegate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("SwipeRefreshTargetDelegate can host only one direct child");
    }

    public SwipeRefreshTargetDelegate(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException("SwipeRefreshTargetDelegate can host only one direct child");
    }
}
