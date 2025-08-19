package com.ss.android.ugc.aweme.effect;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class NoScrollViewPager extends ViewPager {
    public boolean a;

    public void setNoScroll(boolean z) {
        this.a = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        super.setCurrentItem(i, false);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.a && super.onInterceptTouchEvent(motionEvent)) {
            z = true;
        } else {
            z = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ef.NoScrollViewPager", "com_ss_android_ugc_aweme_effect_NoScrollViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r5 = "c.s.a.u.aw.ef.NoScrollViewPager"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            boolean r0 = r7.a     // Catch: java.lang.Exception -> L12
            if (r0 != 0) goto L4a
            boolean r0 = super.onTouchEvent(r8)     // Catch: java.lang.Exception -> L12
            if (r0 == 0) goto L4a
            r0 = 1
            goto L4b
        L12:
            r6 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_effect_NoScrollViewPager__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r0, r3, r4)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "cur_item:"
            r2.<init>(r0)
            int r0 = r7.getCurrentItem()
            r2.append(r0)
            androidx.viewpager.widget.PagerAdapter r0 = r7.getAdapter()
            if (r0 == 0) goto L3c
            java.lang.String r0 = ", count:"
            r2.append(r0)
            androidx.viewpager.widget.PagerAdapter r0 = r7.getAdapter()
            int r0 = r0.getCount()
            r2.append(r0)
        L3c:
            X.0RQu r1 = com.ss.android.ugc.tools.CukaieManifest.LJFF()
            java.lang.String r0 = r2.toString()
            r1.e(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)
        L4a:
            r0 = 0
        L4b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L6e
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L67
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L6d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L67
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L6d
            defpackage.v2.LIZJ(r2, r8, r7)     // Catch: java.lang.Exception -> L67
            return r2
        L67:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_effect_NoScrollViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L6d:
            return r2
        L6e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.effect.NoScrollViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        super.setCurrentItem(i, z);
    }

    public NoScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
        if (getLayoutParams().height == -2) {
            int i3 = 0;
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                if (measuredHeight > i3) {
                    i3 = measuredHeight;
                }
            }
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
