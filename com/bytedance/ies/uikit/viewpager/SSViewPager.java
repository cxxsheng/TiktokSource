package com.bytedance.ies.uikit.viewpager;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class SSViewPager extends ViewPager {
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_viewpager_SSViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_viewpager_SSViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public SSViewPager(Context context) {
        super(context);
    }

    public boolean com_bytedance_ies_uikit_viewpager_SSViewPager__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.vie4.SSViewPager", "com_bytedance_ies_uikit_viewpager_SSViewPager__onInterceptTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public boolean com_bytedance_ies_uikit_viewpager_SSViewPager__onTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.uik.vie4.SSViewPager", "com_bytedance_ies_uikit_viewpager_SSViewPager__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public SSViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_ies_uikit_viewpager_SSViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(SSViewPager sSViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(sSViewPager.com_bytedance_ies_uikit_viewpager_SSViewPager__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, sSViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.vie4.SSViewPager", "com_bytedance_ies_uikit_viewpager_SSViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_ies_uikit_viewpager_SSViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SSViewPager sSViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(sSViewPager.com_bytedance_ies_uikit_viewpager_SSViewPager__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, sSViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.vie4.SSViewPager", "com_bytedance_ies_uikit_viewpager_SSViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
