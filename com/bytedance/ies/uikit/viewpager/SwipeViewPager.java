package com.bytedance.ies.uikit.viewpager;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class SwipeViewPager extends SSViewPager {
    public boolean mSwipeEnabled;

    @Override // com.bytedance.ies.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_viewpager_SwipeViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.ies.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_viewpager_SwipeViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setSwipeEnabled(boolean z) {
        this.mSwipeEnabled = z;
    }

    public SwipeViewPager(Context context) {
        super(context);
        this.mSwipeEnabled = true;
    }

    public boolean com_bytedance_ies_uikit_viewpager_SwipeViewPager__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mSwipeEnabled) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    public boolean com_bytedance_ies_uikit_viewpager_SwipeViewPager__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mSwipeEnabled) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public SwipeViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSwipeEnabled = true;
    }

    public static boolean com_bytedance_ies_uikit_viewpager_SwipeViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(SwipeViewPager swipeViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeViewPager.com_bytedance_ies_uikit_viewpager_SwipeViewPager__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, swipeViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.vie4.SwipeViewPager", "com_bytedance_ies_uikit_viewpager_SwipeViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_ies_uikit_viewpager_SwipeViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SwipeViewPager swipeViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeViewPager.com_bytedance_ies_uikit_viewpager_SwipeViewPager__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, swipeViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.vie4.SwipeViewPager", "com_bytedance_ies_uikit_viewpager_SwipeViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
