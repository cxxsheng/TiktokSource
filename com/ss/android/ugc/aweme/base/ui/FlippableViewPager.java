package com.ss.android.ugc.aweme.base.ui;

import X.C14HE;
import X.C335001Bp;
import X.C920003bv;
import X.InterfaceC21636219fB;
import X.InterfaceC21636319fC;
import X.InterfaceC21636419fD;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.setting.MainPageScrollEnableLoggerSetting;
import dmt.viewpager.DmtViewPager;

/* loaded from: classes40.dex */
public class FlippableViewPager extends DmtViewPager {
    public LazyFragmentPagerAdapter H3;
    public boolean P3;
    public final float V3;
    public boolean b4;
    public boolean k4;
    public InterfaceC21636419fD l4;
    public InterfaceC21636219fB m4;
    public InterfaceC21636319fC n4;
    public int o4;
    public int p4;

    public boolean LJJJJ(int i) {
        return true;
    }

    public boolean LJJJJIZL() {
        return false;
    }

    public boolean LJJJJJL() {
        return false;
    }

    public void LJJJJL(int i) {
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return true;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJJIFFI() {
        return this.b4;
    }

    public boolean getEnablePaging() {
        return this.P3;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJI() {
        if (this.H3 != null) {
            return false;
        }
        return this.I;
    }

    public void setCustomOnScrollListener(InterfaceC21636419fD interfaceC21636419fD) {
        this.l4 = interfaceC21636419fD;
    }

    public void setForceDispatchOnSelected(boolean z) {
        this.b4 = z;
    }

    public void setOnPageScrollRealStartListener(InterfaceC21636219fB interfaceC21636219fB) {
        this.m4 = interfaceC21636219fB;
    }

    public void setOnScrollAddLazyItemListener(InterfaceC21636319fC interfaceC21636319fC) {
        this.n4 = interfaceC21636319fC;
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        this.o4 = -1;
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

    public FlippableViewPager(Context context) {
        super(context);
        this.P3 = true;
        this.V3 = 0.1f;
        this.k4 = true;
        this.o4 = -1;
        this.p4 = -1;
    }

    public void LJJJJI(boolean z) {
        this.P3 = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlippableViewPager.enablePaging ");
        sb.append(z);
        String strRelease = StringBuilderCache.release(sb);
        if (MainPageScrollEnableLoggerSetting.enabled) {
            CrashlyticsWrapper.log(3, "MainPageScrollEnableLogger", Log.getStackTraceString(new Throwable(strRelease)));
        }
    }

    public final boolean LJJJJJ(MotionEvent motionEvent) {
        if (LJJJJJL()) {
            if (this.p4 <= 0) {
                int height = getHeight();
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                Context context = getContext();
                c14he.getClass();
                this.p4 = height - UnitUtils.dp2px(C14HE.LJIIJ(context) + 28);
            }
            if (this.p4 < motionEvent.getRawY()) {
                return true;
            }
            return false;
        }
        if (C335001Bp.LIZ) {
            if (-1 == this.o4) {
                this.o4 = C14HE.LJIILLIIL(getContext());
            }
            if (this.o4 < motionEvent.getRawY()) {
                return true;
            }
            return false;
        }
        return C14HE.LJIJJ(getContext(), motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r1 = "onInterceptTouchEvent"
            java.lang.String r0 = "view"
            boolean r6 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r7, r1, r0)
            java.lang.String r5 = "c.s.a.u.aw.ba.ui.fli1"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            boolean r0 = r7.LJJJJJ(r8)     // Catch: java.lang.Exception -> L20
            if (r0 != 0) goto L29
            boolean r0 = r7.P3     // Catch: java.lang.Exception -> L20
            if (r0 == 0) goto L29
            boolean r0 = super.onInterceptTouchEvent(r8)     // Catch: java.lang.Exception -> L20
            if (r0 == 0) goto L29
            r0 = 1
            goto L2a
        L20:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_base_ui_FlippableViewPager__onInterceptTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L29:
            r0 = 0
        L2a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L55
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4b
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4b
            if (r0 == 0) goto L51
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4b
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4b
            if (r0 == 0) goto L51
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L4b
            defpackage.v2.LIZIZ(r2, r8, r7)     // Catch: java.lang.Exception -> L4b
            goto L51
        L4b:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_base_ui_FlippableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L51:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r6)
            return r2
        L55:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.FlippableViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    @Override // dmt.viewpager.DmtViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "c.s.a.u.aw.ba.ui.fli1"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            boolean r0 = r6.P3     // Catch: java.lang.Exception -> L12
            if (r0 == 0) goto L1b
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.Exception -> L12
            if (r0 == 0) goto L1b
            r0 = 1
            goto L1c
        L12:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_base_ui_FlippableViewPager__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L1b:
            r0 = 0
        L1c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L44
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L3d
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L3d
            if (r0 == 0) goto L43
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L3d
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L3d
            if (r0 == 0) goto L43
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L3d
            defpackage.v2.LIZJ(r2, r7, r6)     // Catch: java.lang.Exception -> L3d
            return r2
        L3d:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_base_ui_FlippableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L43:
            return r2
        L44:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.FlippableViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public FlippableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.P3 = true;
        this.V3 = 0.1f;
        this.k4 = true;
        this.o4 = -1;
        this.p4 = -1;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJII(float f, int i, int i2, int i3) {
        if (LJJJJIZL()) {
            super.LJJII(f, i, i2, i3);
        }
        InterfaceC21636219fB interfaceC21636219fB = this.m4;
        if (interfaceC21636219fB != null) {
            interfaceC21636219fB.LIZ(f, i);
        }
        if (this.H3 != null) {
            if (getCurrentItem() == i) {
                int i4 = i + 1;
                if (f >= this.V3 && this.H3.isLazyItem(i4)) {
                    if (this.k4) {
                        LJJJJL(i4);
                        this.k4 = false;
                    }
                    if (LJJJJ(i4)) {
                        this.H3.startUpdate((ViewGroup) this);
                        this.H3.addLazyItem((ViewGroup) this, i4);
                        this.H3.finishUpdate((ViewGroup) this);
                        InterfaceC21636319fC interfaceC21636319fC = this.n4;
                        if (interfaceC21636319fC != null) {
                            interfaceC21636319fC.LIZ(i4);
                        }
                    }
                }
            } else if (getCurrentItem() > i && 1.0f - f >= this.V3 && this.H3.isLazyItem(i)) {
                if (this.k4) {
                    LJJJJL(i);
                    this.k4 = false;
                }
                if (LJJJJ(i)) {
                    this.H3.startUpdate((ViewGroup) this);
                    this.H3.addLazyItem((ViewGroup) this, i);
                    this.H3.finishUpdate((ViewGroup) this);
                    InterfaceC21636319fC interfaceC21636319fC2 = this.n4;
                    if (interfaceC21636319fC2 != null) {
                        interfaceC21636319fC2.LIZ(i);
                    }
                }
            }
        }
        if (!LJJJJIZL()) {
            super.LJJII(f, i, i2, i3);
        }
        if (f == 0.0f) {
            this.k4 = true;
        }
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            this.p4 = -1;
        }
    }
}
