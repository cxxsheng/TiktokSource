package com.bytedance.minigame.merge.appbase.media.chooser.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class HackyViewPager extends ViewPager {
    public boolean com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public HackyViewPager(Context context) {
        super(context);
    }

    public boolean com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.v.hac1", "com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager__onInterceptTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return false;
        }
    }

    public HackyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(HackyViewPager hackyViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(hackyViewPager.com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, hackyViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.v.hac1", "com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(HackyViewPager hackyViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(hackyViewPager.com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, hackyViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.v.hac1", "com_bytedance_minigame_merge_appbase_media_chooser_view_HackyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
