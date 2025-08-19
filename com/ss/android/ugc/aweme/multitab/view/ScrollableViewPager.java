package com.ss.android.ugc.aweme.multitab.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.multitab.view.ScrollableViewPager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class ScrollableViewPager extends ViewPager {
    public boolean a;
    public boolean b;
    public boolean c;

    public final boolean getScrollable() {
        return this.a;
    }

    public final boolean getSmoothScroll() {
        return this.c;
    }

    public final void setScrollable(boolean z) {
        this.a = z;
    }

    public final void setSlidingByDrag(boolean z) {
        this.b = z;
    }

    public final void setSmoothScroll(boolean z) {
        this.c = z;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) throws Resources.NotFoundException {
        super.setCurrentItem(i, this.c);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mul.v.ScrollableViewPager", "com_ss_android_ugc_aweme_multitab_view_ScrollableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "c.s.a.u.aw.mul.v.ScrollableViewPager"
            java.lang.String r4 = "1"
            boolean r0 = r6.a     // Catch: java.lang.IllegalArgumentException -> L10
            if (r0 == 0) goto L18
            boolean r0 = super.onInterceptTouchEvent(r7)     // Catch: java.lang.IllegalArgumentException -> L10
            if (r0 == 0) goto L18
            r0 = 1
            goto L19
        L10:
            r2 = move-exception
            java.lang.String r1 = "java/lang/IllegalArgumentException"
            java.lang.String r0 = "com_ss_android_ugc_aweme_multitab_view_ScrollableViewPager__onInterceptTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
        L18:
            r0 = 0
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L43
            boolean r3 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L3a
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L42
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L3a
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L42
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L3a
            defpackage.v2.LIZIZ(r3, r7, r6)     // Catch: java.lang.Exception -> L3a
            return r3
        L3a:
            r2 = move-exception
            java.lang.String r1 = "com_ss_android_ugc_aweme_multitab_view_ScrollableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r4)
        L42:
            return r3
        L43:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.multitab.view.ScrollableViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void setCurrentItem(int i, boolean z) throws Resources.NotFoundException {
        super.setCurrentItem(i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.043G
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i == 1) {
                    this.a.setSlidingByDrag(true);
                } else {
                    if (i != 0) {
                        return;
                    }
                    ScrollableViewPager scrollableViewPager = this.a;
                    if (!scrollableViewPager.b) {
                        return;
                    }
                    scrollableViewPager.setSlidingByDrag(false);
                }
            }
        });
    }
}
