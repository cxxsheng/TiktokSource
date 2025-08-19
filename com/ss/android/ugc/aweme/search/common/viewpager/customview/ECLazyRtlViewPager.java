package com.ss.android.ugc.aweme.search.common.viewpager.customview;

import X.C0XNL;
import X.C281870AuU;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.RtlViewPager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ECLazyRtlViewPager extends RtlViewPager {
    public Boolean d;

    @Override // com.ss.android.ugc.aweme.views.RtlViewPager, androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter pagerAdapter) throws Resources.NotFoundException {
        super.setAdapter(pagerAdapter);
    }

    public void setScroll(Boolean bool) {
        this.d = bool;
    }

    @Override // com.ss.android.ugc.aweme.views.RtlViewPager, androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        super.setCurrentItem(i, this.d.booleanValue());
    }

    @Override // com.ss.android.ugc.aweme.views.RtlViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.vie4.cus12.ecl3", "com_ss_android_ugc_aweme_search_common_viewpager_customview_ECLazyRtlViewPager__onInterceptTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (this.d.booleanValue()) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.vie4.cus12.ecl3", "com_ss_android_ugc_aweme_search_common_viewpager_customview_ECLazyRtlViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.views.RtlViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        try {
            if (this.d.booleanValue()) {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                zOnTouchEvent = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.vie4.cus12.ecl3", "com_ss_android_ugc_aweme_search_common_viewpager_customview_ECLazyRtlViewPager__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.vie4.cus12.ecl3", "com_ss_android_ugc_aweme_search_common_viewpager_customview_ECLazyRtlViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ECLazyRtlViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = Boolean.TRUE;
        addOnPageChangeListener(new C281870AuU(this));
    }
}
