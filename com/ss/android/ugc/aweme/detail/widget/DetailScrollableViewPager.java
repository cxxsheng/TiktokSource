package com.ss.android.ugc.aweme.detail.widget;

import X.C0XNL;
import X.InterfaceC828170WUa;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.experiment.ViewPagerInLayoutMeasureOpt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DetailScrollableViewPager extends ScrollableViewPager {
    public float F4;
    public float G4;
    public final int H4;
    public InterfaceC828170WUa I4;

    public final void setScrollableInterceptor(InterfaceC828170WUa interfaceC828170WUa) {
        this.I4 = interfaceC828170WUa;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.F4 = ev.getX();
            ev.getY();
            this.G4 = ev.getRawY();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.w.DetailScrollableViewPager", "com_ss_android_ugc_aweme_detail_widget_DetailScrollableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup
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
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r8.getAction()
            r0 = 2
            if (r1 != r0) goto L4e
            float r1 = r7.F4
            float r0 = r8.getX()
            float r1 = r1 - r0
            int r0 = r7.H4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4e
            X.0WUa r4 = r7.I4
            r3 = 1
            if (r4 == 0) goto L4e
            android.content.Context r2 = r7.getContext()
            float r1 = r7.F4
            float r0 = r7.G4
            boolean r0 = r4.isInLeftSlideArea(r2, r1, r0)
            if (r0 != r3) goto L4e
            X.0WUa r1 = r7.I4
            if (r1 == 0) goto L4e
            android.content.Context r0 = r7.getContext()
            boolean r0 = r1.LIZ(r0)
            if (r0 != r3) goto L4e
        L43:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L75
            boolean r5 = r0.booleanValue()
            goto L53
        L4e:
            boolean r3 = super.onInterceptTouchEvent(r8)
            goto L43
        L53:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L65
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L71
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L65
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L71
            defpackage.v2.LIZIZ(r5, r8, r7)     // Catch: java.lang.Exception -> L65
            goto L71
        L65:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.de.w.DetailScrollableViewPager"
            java.lang.String r2 = "com_ss_android_ugc_aweme_detail_widget_DetailScrollableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L71:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r6)
            return r5
        L75:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.widget.DetailScrollableViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailScrollableViewPager(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.H4 = 16;
        if (ViewPagerInLayoutMeasureOpt.LIZ() > 0 && (ViewPagerInLayoutMeasureOpt.LIZ() & 4) == 4) {
            z = true;
        } else {
            z = false;
        }
        setInLayoutMeasureOpt(z);
    }
}
