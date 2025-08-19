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
public class SwipeControlledViewPager extends SSViewPager {
    public boolean mSwipeEnabled;

    @Override // com.bytedance.ies.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.ies.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setSwipeEnabled(boolean z) {
        this.mSwipeEnabled = z;
    }

    public SwipeControlledViewPager(Context context) {
        super(context);
        this.mSwipeEnabled = true;
    }

    public boolean com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mSwipeEnabled) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    public boolean com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (this.mSwipeEnabled) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public SwipeControlledViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSwipeEnabled = true;
    }

    public static boolean com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(SwipeControlledViewPager swipeControlledViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeControlledViewPager.com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, swipeControlledViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.vie4.SwipeControlledViewPager", "com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SwipeControlledViewPager swipeControlledViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(swipeControlledViewPager.com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, swipeControlledViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.vie4.SwipeControlledViewPager", "com_bytedance_ies_uikit_viewpager_SwipeControlledViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
