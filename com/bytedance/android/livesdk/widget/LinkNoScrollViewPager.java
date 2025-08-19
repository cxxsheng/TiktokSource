package com.bytedance.android.livesdk.widget;

import X.C040J;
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

/* loaded from: classes12.dex */
public class LinkNoScrollViewPager extends ViewPager {
    public C040J a;
    public int b;
    public int c;

    public void setScrollEnable(C040J c040j) {
        this.a = c040j;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C040J c040j = this.a;
        if (c040j != null && !c040j.LJLLI()) {
            zOnTouchEvent = true;
        } else {
            try {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.lin27", "com_bytedance_android_livesdk_widget_LinkNoScrollViewPager__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                zOnTouchEvent = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.w.lin27", "com_bytedance_android_livesdk_widget_LinkNoScrollViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C040J c040j = this.a;
        boolean z = false;
        if (c040j == null || c040j.LJLLI()) {
            super.onInterceptTouchEvent(motionEvent);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 2 && Math.abs(motionEvent.getX() - this.b) > Math.abs(motionEvent.getY() - this.c) && Math.abs(motionEvent.getX() - this.b) > 15.0f) {
                    z = true;
                }
            } else {
                this.b = (int) motionEvent.getX();
                this.c = (int) motionEvent.getY();
            }
            this.b = (int) motionEvent.getX();
            this.c = (int) motionEvent.getY();
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.lin27", "com_bytedance_android_livesdk_widget_LinkNoScrollViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LinkNoScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
