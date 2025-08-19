package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import defpackage.v2;
import dmt.viewpager.DmtViewPager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMultiTabViewPager extends DmtViewPager {
    public LazyFragmentPagerAdapter H3;
    public final boolean P3;
    public float V3;
    public boolean b4;

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return true;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJJIFFI() {
        return this.b4;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJI() {
        if (this.H3 != null) {
            return false;
        }
        return this.I;
    }

    public final void setForceDispatchOnSelected(boolean z) {
        this.b4 = z;
    }

    public final void setStartLoadingOffset(float f) {
        this.V3 = f;
    }

    @Override // dmt.viewpager.DmtViewPager
    public void setOffscreenPageLimit(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.P3 && super.canScrollHorizontally(i)) {
            return true;
        }
        return false;
    }

    @Override // dmt.viewpager.DmtViewPager
    public void setAdapter(PagerAdapter pagerAdapter) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        LazyFragmentPagerAdapter lazyFragmentPagerAdapter;
        super.setAdapter(pagerAdapter);
        if (pagerAdapter instanceof LazyFragmentPagerAdapter) {
            lazyFragmentPagerAdapter = (LazyFragmentPagerAdapter) pagerAdapter;
        } else {
            lazyFragmentPagerAdapter = null;
        }
        this.H3 = lazyFragmentPagerAdapter;
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        boolean z;
        boolean zPush = SceneContextTracker.push(this, "onInterceptTouchEvent", "view");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.P3 && super.onInterceptTouchEvent(event)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, event, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.v.ecm55", "com_ss_android_ugc_aweme_commerce_sdk_mall_multitab_view_ECMultiTabViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SceneContextTracker.pop(zPush);
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @Override // dmt.viewpager.DmtViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "c.s.a.u.aw.com2.sd.ma.mul.v.ecm55"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.P3     // Catch: java.lang.Exception -> L16
            if (r0 == 0) goto L29
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.Exception -> L16
            if (r0 == 0) goto L29
            goto L2b
        L16:
            r2 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_sdk_mall_multitab_view_ECMultiTabViewPager__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r3, r4)
            java.lang.String r1 = "ECMultiTabViewPager onTouchEvent "
            java.lang.String r0 = r2.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r2, r0)
        L29:
            r0 = 0
            goto L2c
        L2b:
            r0 = 1
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L54
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4d
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L53
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4d
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4d
            if (r0 == 0) goto L53
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L4d
            defpackage.v2.LIZJ(r2, r7, r6)     // Catch: java.lang.Exception -> L4d
            return r2
        L4d:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_sdk_mall_multitab_view_ECMultiTabViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L53:
            return r2
        L54:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMultiTabViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECMultiTabViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.P3 = true;
        this.V3 = 0.1f;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJII(float f, int i, int i2, int i3) {
        LazyFragmentPagerAdapter lazyFragmentPagerAdapter = this.H3;
        if (lazyFragmentPagerAdapter != null) {
            if (getCurrentItem() == i) {
                int i4 = i + 1;
                if (f >= this.V3 && lazyFragmentPagerAdapter.isLazyItem(i4)) {
                    lazyFragmentPagerAdapter.startUpdate((ViewGroup) this);
                    lazyFragmentPagerAdapter.addLazyItem((ViewGroup) this, i4);
                    lazyFragmentPagerAdapter.finishUpdate((ViewGroup) this);
                }
            } else if (getCurrentItem() > i && 1 - f >= this.V3 && lazyFragmentPagerAdapter.isLazyItem(i)) {
                lazyFragmentPagerAdapter.startUpdate((ViewGroup) this);
                lazyFragmentPagerAdapter.addLazyItem((ViewGroup) this, i);
                lazyFragmentPagerAdapter.finishUpdate((ViewGroup) this);
            }
        }
        super.LJJII(f, i, i2, i3);
    }
}
