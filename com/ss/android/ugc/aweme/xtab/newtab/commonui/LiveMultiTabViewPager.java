package com.ss.android.ugc.aweme.xtab.newtab.commonui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveSubMultiTabPagerAdapter;
import dmt.viewpager.DmtViewPager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveMultiTabViewPager extends DmtViewPager {
    public LazyFragmentPagerAdapter H3;
    public boolean P3;
    public boolean V3;

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJIILLIIL() {
        return true;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJJIFFI() {
        return this.V3;
    }

    public final boolean getCanHorizontalScroll() {
        return this.P3;
    }

    @Override // dmt.viewpager.DmtViewPager
    public Map<View, Integer> getViewIndexMap() {
        LiveSubMultiTabPagerAdapter liveSubMultiTabPagerAdapter;
        Fragment fragmentFindFragmentByTag;
        View view;
        LazyFragmentPagerAdapter lazyFragmentPagerAdapter = this.H3;
        LinkedHashMap linkedHashMap = null;
        if ((lazyFragmentPagerAdapter instanceof LiveSubMultiTabPagerAdapter) && (liveSubMultiTabPagerAdapter = (LiveSubMultiTabPagerAdapter) lazyFragmentPagerAdapter) != null) {
            linkedHashMap = new LinkedHashMap();
            int[] iArr = liveSubMultiTabPagerAdapter.f;
            int length = iArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                String str = liveSubMultiTabPagerAdapter.g.get(iArr[i]);
                if (str != null && (fragmentFindFragmentByTag = liveSubMultiTabPagerAdapter.mFragmentManager.findFragmentByTag(str)) != null && (view = fragmentFindFragmentByTag.getView()) != null) {
                    linkedHashMap.put(view, Integer.valueOf(i2));
                }
                i++;
                i2 = i3;
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                entry.getKey();
                ((Number) entry.getValue()).intValue();
            }
        }
        return linkedHashMap;
    }

    public final void setCanHorizontalScroll(boolean z) {
        this.P3 = z;
    }

    public final void setForceDispatchOnSelected(boolean z) {
        this.V3 = z;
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r2 = "onInterceptTouchEvent"
            java.lang.String r0 = "view"
            boolean r6 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r7, r2, r0)
            java.lang.String r5 = "c.s.a.u.aw.xt.new10.com175.liv310"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            boolean r0 = r7.P3     // Catch: java.lang.Exception -> L1a
            if (r0 == 0) goto L25
            boolean r0 = super.onInterceptTouchEvent(r8)     // Catch: java.lang.Exception -> L1a
            if (r0 == 0) goto L25
            r0 = 1
            goto L26
        L1a:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_xtab_newtab_commonui_LiveMultiTabViewPager__onInterceptTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            java.lang.String r0 = "LiveMultiTabViewPager"
            X.C932530aGW.LIZLLL(r0, r2, r1)
        L25:
            r0 = 0
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L51
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L47
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L4d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L47
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L4d
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L47
            defpackage.v2.LIZIZ(r2, r8, r7)     // Catch: java.lang.Exception -> L47
            goto L4d
        L47:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_xtab_newtab_commonui_LiveMultiTabViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L4d:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r6)
            return r2
        L51:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.commonui.LiveMultiTabViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    @Override // dmt.viewpager.DmtViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "c.s.a.u.aw.xt.new10.com175.liv310"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            boolean r0 = r6.P3     // Catch: java.lang.Exception -> L12
            if (r0 == 0) goto L1f
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.Exception -> L12
            if (r0 == 0) goto L1f
            r0 = 1
            goto L20
        L12:
            r2 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_xtab_newtab_commonui_LiveMultiTabViewPager__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r3, r4)
            java.lang.String r1 = "LiveMultiTabViewPager"
            java.lang.String r0 = "onTouchEvent"
            X.C932530aGW.LIZLLL(r1, r0, r2)
        L1f:
            r0 = 0
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L48
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L41
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L41
            if (r0 == 0) goto L47
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L41
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L41
            if (r0 == 0) goto L47
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L41
            defpackage.v2.LIZJ(r2, r7, r6)     // Catch: java.lang.Exception -> L41
            return r2
        L41:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_xtab_newtab_commonui_LiveMultiTabViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L47:
            return r2
        L48:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.commonui.LiveMultiTabViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveMultiTabViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJII(float f, int i, int i2, int i3) {
        LazyFragmentPagerAdapter lazyFragmentPagerAdapter = this.H3;
        if (lazyFragmentPagerAdapter != null) {
            if (getCurrentItem() == i) {
                int i4 = i + 1;
                if (f >= 0.1f && lazyFragmentPagerAdapter.isLazyItem(i4)) {
                    lazyFragmentPagerAdapter.startUpdate((ViewGroup) this);
                    lazyFragmentPagerAdapter.addLazyItem((ViewGroup) this, i4);
                    lazyFragmentPagerAdapter.finishUpdate((ViewGroup) this);
                }
            } else if (getCurrentItem() > i && 1 - f >= 0.1f && lazyFragmentPagerAdapter.isLazyItem(i)) {
                lazyFragmentPagerAdapter.startUpdate((ViewGroup) this);
                lazyFragmentPagerAdapter.addLazyItem((ViewGroup) this, i);
                lazyFragmentPagerAdapter.finishUpdate((ViewGroup) this);
            }
        }
        super.LJJII(f, i, i2, i3);
    }
}
