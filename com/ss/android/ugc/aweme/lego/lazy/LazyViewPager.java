package com.ss.android.ugc.aweme.lego.lazy;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class LazyViewPager extends ViewPager {
    public LazyPagerAdapter mLazyPagerAdapter;

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_lego_lazy_LazyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_lego_lazy_LazyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public LazyViewPager(Context context) {
        super(context);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter pagerAdapter) throws Resources.NotFoundException {
        LazyPagerAdapter lazyPagerAdapter;
        super.setAdapter(pagerAdapter);
        if (pagerAdapter instanceof LazyPagerAdapter) {
            lazyPagerAdapter = (LazyPagerAdapter) pagerAdapter;
        } else {
            lazyPagerAdapter = null;
        }
        this.mLazyPagerAdapter = lazyPagerAdapter;
    }

    public boolean com_ss_android_ugc_aweme_lego_lazy_LazyViewPager__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.laz2.LazyViewPager", "com_ss_android_ugc_aweme_lego_lazy_LazyViewPager__onInterceptTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public boolean com_ss_android_ugc_aweme_lego_lazy_LazyViewPager__onTouchEvent$___twin___(MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.laz2.LazyViewPager", "com_ss_android_ugc_aweme_lego_lazy_LazyViewPager__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public LazyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_ss_android_ugc_aweme_lego_lazy_LazyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(LazyViewPager lazyViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(lazyViewPager.com_ss_android_ugc_aweme_lego_lazy_LazyViewPager__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, lazyViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.laz2.LazyViewPager", "com_ss_android_ugc_aweme_lego_lazy_LazyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_ss_android_ugc_aweme_lego_lazy_LazyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LazyViewPager lazyViewPager, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(lazyViewPager.com_ss_android_ugc_aweme_lego_lazy_LazyViewPager__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, lazyViewPager);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.laz2.LazyViewPager", "com_ss_android_ugc_aweme_lego_lazy_LazyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void onPageScrolled(int i, float f, int i2) {
        if (this.mLazyPagerAdapter != null) {
            if (getCurrentItem() == i) {
                int i3 = i + 1;
                if (f >= 0.1f && this.mLazyPagerAdapter.isLazyItem(i3)) {
                    this.mLazyPagerAdapter.startUpdate((ViewGroup) this);
                    this.mLazyPagerAdapter.addLazyItem(this, i3);
                    this.mLazyPagerAdapter.finishUpdate((ViewGroup) this);
                }
            } else if (getCurrentItem() > i && 1.0f - f >= 0.1f && this.mLazyPagerAdapter.isLazyItem(i)) {
                this.mLazyPagerAdapter.startUpdate((ViewGroup) this);
                this.mLazyPagerAdapter.addLazyItem(this, i);
                this.mLazyPagerAdapter.finishUpdate((ViewGroup) this);
            }
        }
        super.onPageScrolled(i, f, i2);
    }
}
