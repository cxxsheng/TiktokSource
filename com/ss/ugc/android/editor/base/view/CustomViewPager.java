package com.ss.ugc.android.editor.base.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CustomViewPager extends ViewPager {
    public Boolean disableSwiping;
    public boolean smoothScroll;

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_ss_ugc_android_editor_base_view_CustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_ugc_android_editor_base_view_CustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void setDisableSwiping(Boolean bool) {
        this.disableSwiping = bool;
    }

    public final void setSmoothScroll(boolean z) {
        this.smoothScroll = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        super.setCurrentItem(i, this.smoothScroll);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomViewPager(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public boolean com_ss_ugc_android_editor_base_view_CustomViewPager__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        if (Intrinsics.areEqual(this.disableSwiping, Boolean.FALSE)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    public boolean com_ss_ugc_android_editor_base_view_CustomViewPager__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (Intrinsics.areEqual(this.disableSwiping, Boolean.FALSE)) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.disableSwiping = Boolean.FALSE;
        this.smoothScroll = true;
    }

    public static boolean com_ss_ugc_android_editor_base_view_CustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(CustomViewPager customViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(customViewPager.com_ss_ugc_android_editor_base_view_CustomViewPager__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, customViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.v.CustomViewPager", "com_ss_ugc_android_editor_base_view_CustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_ss_ugc_android_editor_base_view_CustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CustomViewPager customViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(customViewPager.com_ss_ugc_android_editor_base_view_CustomViewPager__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, customViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.v.CustomViewPager", "com_ss_ugc_android_editor_base_view_CustomViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
