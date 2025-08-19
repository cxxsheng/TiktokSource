package com.ss.android.ugc.aweme.teen.fallback.utils;

import X.C0XNL;
import X.C1313220kAX;
import X.InterfaceC1226320huN;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import dmt.viewpager.DmtRtlViewPager;
import java.util.ArrayList;

/* loaded from: classes22.dex */
public class ScrollableViewPagerFallback extends DmtRtlViewPager {
    public int V3;
    public boolean b4;
    public boolean k4;
    public float l4;
    public float m4;
    public InterfaceC1226320huN n4;
    public boolean o4;
    public final C1313220kAX p4;

    public boolean getBlockCanScroll() {
        return this.o4;
    }

    public boolean getEnablePaging() {
        return this.b4;
    }

    public int getItemCount() {
        PagerAdapter adapter = getAdapter();
        if (adapter == null) {
            return 0;
        }
        return adapter.getCount();
    }

    public void setBlockCanScroll(boolean z) {
        this.o4 = z;
    }

    public void setEnableDispatchTouchEventCheck(boolean z) {
        this.k4 = z;
    }

    public void setOnFlingEndListener(InterfaceC1226320huN interfaceC1226320huN) {
        this.n4 = interfaceC1226320huN;
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.b4 && this.k4) {
            if (motionEvent.getAction() == 0) {
                this.l4 = motionEvent.getX();
                this.m4 = motionEvent.getY();
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                LJJJJJ(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zPush = SceneContextTracker.push(this, "onInterceptTouchEvent", "view");
        boolean zOnInterceptTouchEvent = false;
        if ((this.b4 && LJJJJJ(motionEvent)) || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.ut.scr39", "com_ss_android_ugc_aweme_teen_fallback_utils_ScrollableViewPagerFallback_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SceneContextTracker.pop(zPush);
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        boolean zOnTouchEvent = false;
        if ((this.b4 && LJJJJJ(motionEvent)) || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.ut.scr39", "com_ss_android_ugc_aweme_teen_fallback_utils_ScrollableViewPagerFallback_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        if (r4 > 0.0f) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJJ(android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getAction()
            r6 = r0 & 255(0xff, float:3.57E-43)
            r5 = 1
            if (r6 != 0) goto L16
            float r0 = r9.getX()
            r8.l4 = r0
            float r0 = r9.getY()
            r8.m4 = r0
            return r5
        L16:
            float r4 = r9.getX()
            float r0 = r8.l4
            float r4 = r4 - r0
            float r7 = r9.getY()
            float r0 = r8.m4
            float r7 = r7 - r0
            float r1 = java.lang.Math.abs(r4)
            r0 = 897988541(0x358637bd, float:1.0E-6)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L30
            return r5
        L30:
            android.content.Context r0 = r8.getContext()
            boolean r0 = X.C1069280dp5.LIZ(r0)
            if (r0 == 0) goto L3b
            float r4 = -r4
        L3b:
            r0 = 0
            int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r3 <= 0) goto L4c
            int r0 = r8.getCurrentItem()
            if (r0 <= 0) goto L93
            X.0kAX r0 = r8.p4
            r0.getClass()
        L4b:
            return r5
        L4c:
            int r1 = r8.getCurrentItem()
            int r0 = r8.getItemCount()
            int r0 = r0 - r5
            if (r1 >= r0) goto L91
            X.0kAX r0 = r8.p4
            r0.getClass()
            r2 = 1
        L5d:
            if (r6 == r5) goto L62
            r0 = 3
            if (r6 != r0) goto L8b
        L62:
            if (r2 != 0) goto L8b
            X.0huN r0 = r8.n4
            if (r0 == 0) goto L8b
            X.0kAX r0 = r8.p4
            r0.getClass()
            float r1 = java.lang.Math.abs(r4)
            com.ss.android.ugc.aweme.teen.fallback.utils.ScrollableViewPagerFallback r0 = r0.LIZ
            int r0 = r0.V3
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8b
            float r1 = java.lang.Math.abs(r4)
            float r0 = java.lang.Math.abs(r7)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8b
            X.0huN r0 = r8.n4
            r0.LIZ()
        L8b:
            r5 = r2
            if (r5 != 0) goto L4b
            if (r3 <= 0) goto L4b
            goto L94
        L91:
            r2 = 0
            goto L5d
        L93:
            r5 = 0
        L94:
            float r0 = r9.getX()
            r8.l4 = r0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.fallback.utils.ScrollableViewPagerFallback.LJJJJJ(android.view.MotionEvent):boolean");
    }

    public ScrollableViewPagerFallback(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b4 = true;
        this.p4 = new C1313220kAX(this);
        this.V3 = UnitUtils.dp2px(8.0d);
        setDefaultGutterSize(0);
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        try {
            super.addFocusables(arrayList, i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.ut.scr39", "afoc1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            ExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        if (!this.o4 && ViewUtils.LJI(view) && super.canScroll(view, z, i, i2, i3)) {
            return true;
        }
        return false;
    }
}
