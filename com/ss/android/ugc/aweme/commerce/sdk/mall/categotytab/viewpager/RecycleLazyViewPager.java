package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager;

import X.C0N8J;
import X.C0N8R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import dmt.viewpager.DmtViewPager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class RecycleLazyViewPager extends DmtViewPager {
    public C0N8J H3;
    public boolean P3;
    public final float V3;
    public boolean b4;
    public boolean k4;
    public C0N8R l4;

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

    @Override // dmt.viewpager.DmtViewPager
    public Map<View, Integer> getViewIndexMap() {
        View view;
        C0N8J c0n8j = this.H3;
        LinkedHashMap linkedHashMap = null;
        if (c0n8j != null) {
            linkedHashMap = new LinkedHashMap();
            int size = c0n8j.d.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = c0n8j.d.keyAt(i);
                Fragment fragmentValueAt = c0n8j.d.valueAt(i);
                if (fragmentValueAt != null && (view = fragmentValueAt.getView()) != null) {
                    linkedHashMap.put(view, Integer.valueOf(iKeyAt));
                }
            }
        }
        return linkedHashMap;
    }

    public final void setBlockCanScroll(boolean z) {
        this.k4 = z;
    }

    public final void setForceDispatchOnSelected(boolean z) {
        this.b4 = z;
    }

    @Override // dmt.viewpager.DmtViewPager
    public void setOffscreenPageLimit(int i) {
        throw new UnsupportedOperationException();
    }

    public final void setPagerTouchEventListener(C0N8R listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l4 = listener;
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
        C0N8J c0n8j;
        super.setAdapter(pagerAdapter);
        if (pagerAdapter instanceof C0N8J) {
            c0n8j = (C0N8J) pagerAdapter;
        } else {
            c0n8j = null;
        }
        this.H3 = c0n8j;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r1 = "onInterceptTouchEvent"
            java.lang.String r0 = "view"
            boolean r6 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r7, r1, r0)
            java.lang.String r5 = "c.s.a.u.aw.com2.sd.ma.cat1.vie4.rec45"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0N8R r0 = r7.l4     // Catch: java.lang.Exception -> L25
            if (r0 == 0) goto L1a
            r0.onInterceptTouchEvent(r8)     // Catch: java.lang.Exception -> L25
        L1a:
            boolean r0 = r7.P3     // Catch: java.lang.Exception -> L25
            if (r0 == 0) goto L3b
            boolean r0 = super.onInterceptTouchEvent(r8)     // Catch: java.lang.Exception -> L25
            if (r0 == 0) goto L3b
            goto L3d
        L25:
            r2 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_viewpager_RecycleLazyViewPager__onInterceptTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r3, r4)
            java.lang.String r1 = "MallCTPager onInterceptTouchEvent "
            java.lang.String r0 = r2.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            X.C0N7Q.LIZIZ(r0)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r2, r0)
        L3b:
            r0 = 0
            goto L3e
        L3d:
            r0 = 1
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L69
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L5f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L65
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L5f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto L65
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L5f
            defpackage.v2.LIZIZ(r2, r8, r7)     // Catch: java.lang.Exception -> L5f
            goto L65
        L5f:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_viewpager_RecycleLazyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L65:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r6)
            return r2
        L69:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    @Override // dmt.viewpager.DmtViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "c.s.a.u.aw.com2.sd.ma.cat1.vie4.rec45"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0N8R r0 = r6.l4     // Catch: java.lang.Exception -> L1d
            if (r0 == 0) goto L12
            r0.onTouchEvent(r7)     // Catch: java.lang.Exception -> L1d
        L12:
            boolean r0 = r6.P3     // Catch: java.lang.Exception -> L1d
            if (r0 == 0) goto L33
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.Exception -> L1d
            if (r0 == 0) goto L33
            goto L35
        L1d:
            r2 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_viewpager_RecycleLazyViewPager__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r3, r4)
            java.lang.String r1 = "MallCTPager onTouchEvent "
            java.lang.String r0 = r2.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            X.C0N7Q.LIZIZ(r0)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r2, r0)
        L33:
            r0 = 0
            goto L36
        L35:
            r0 = 1
        L36:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L5e
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L57
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L57
            if (r0 == 0) goto L5d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L57
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L57
            if (r0 == 0) goto L5d
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L57
            defpackage.v2.LIZJ(r2, r7, r6)     // Catch: java.lang.Exception -> L57
            return r2
        L57:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_sdk_mall_categotytab_viewpager_RecycleLazyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L5d:
            return r2
        L5e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJJ(int i, boolean z) throws Resources.NotFoundException {
        super.LJJJ(i, z);
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecycleLazyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.P3 = true;
        this.V3 = 0.1f;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJII(float f, int i, int i2, int i3) {
        C0N8J c0n8j = this.H3;
        if (c0n8j != null) {
            if (getCurrentItem() == i) {
                int i4 = i + 1;
                if (f >= this.V3) {
                    if (c0n8j.o.get(i4) != null) {
                        c0n8j.q = this;
                        c0n8j.addLazyItem(this, i4);
                        c0n8j.finishUpdate((ViewGroup) this);
                    } else if (c0n8j.LJJIJIIJI(i4)) {
                        c0n8j.LJJ(i4);
                    }
                }
            } else if (getCurrentItem() > i && 1 - f >= this.V3) {
                if (c0n8j.o.get(i) != null) {
                    c0n8j.q = this;
                    c0n8j.addLazyItem(this, i);
                    c0n8j.finishUpdate((ViewGroup) this);
                } else if (c0n8j.LJJIJIIJI(i)) {
                    c0n8j.LJJ(i);
                }
            }
        }
        super.LJJII(f, i, i2, i3);
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        if (!this.k4 && super.canScroll(view, z, i, i2, i3)) {
            return true;
        }
        return false;
    }
}
