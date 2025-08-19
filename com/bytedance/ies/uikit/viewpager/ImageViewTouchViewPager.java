package com.bytedance.ies.uikit.viewpager;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.imageview.imagezoom.ImageViewTouch;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class ImageViewTouchViewPager extends SSViewPager {
    public boolean com_bytedance_ies_uikit_viewpager_ImageViewTouchViewPager__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ies.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_viewpager_ImageViewTouchViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public ImageViewTouchViewPager(Context context) {
        super(context);
    }

    public ImageViewTouchViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_ies_uikit_viewpager_ImageViewTouchViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ImageViewTouchViewPager imageViewTouchViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(imageViewTouchViewPager.com_bytedance_ies_uikit_viewpager_ImageViewTouchViewPager__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, imageViewTouchViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.vie4.ImageViewTouchViewPager", "com_bytedance_ies_uikit_viewpager_ImageViewTouchViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager
    public boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        if (view instanceof ImageViewTouch) {
            return ((ImageViewTouch) view).canScroll(i);
        }
        return super.canScroll(view, z, i, i2, i3);
    }
}
