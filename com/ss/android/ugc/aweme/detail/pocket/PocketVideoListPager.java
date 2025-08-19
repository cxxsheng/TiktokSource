package com.ss.android.ugc.aweme.detail.pocket;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PocketVideoListPager extends ViewPager {
    public float a;
    public float b;
    public boolean c;
    public final int d;

    public final int getTouchSlop() {
        return this.d;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.poc.PocketVideoListPager", "com_ss_android_ugc_aweme_detail_pocket_PocketVideoListPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r3 = r7.getActionMasked()
            r2 = 1
            r1 = 0
            if (r3 == 0) goto L65
            if (r3 == r2) goto L5b
            r0 = 2
            if (r3 == r0) goto L24
            r0 = 3
            if (r3 == r0) goto L5b
        L15:
            boolean r0 = super.onInterceptTouchEvent(r7)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L9a
            boolean r5 = r0.booleanValue()
            goto L7b
        L24:
            float r4 = r7.getX(r1)
            float r3 = r7.getY(r1)
            float r0 = r6.a
            float r4 = r4 - r0
            float r0 = r6.b
            float r3 = r3 - r0
            boolean r0 = r6.c
            if (r0 != 0) goto L15
            float r1 = java.lang.Math.abs(r4)
            int r0 = r6.d
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L4c
            float r1 = java.lang.Math.abs(r3)
            int r0 = r6.d
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L15
        L4c:
            float r1 = java.lang.Math.abs(r4)
            float r0 = java.lang.Math.abs(r3)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L15
            r6.c = r2
            goto L15
        L5b:
            r6.c = r1
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L15
        L65:
            float r0 = r7.getX(r1)
            r6.a = r0
            float r0 = r7.getY(r1)
            r6.b = r0
            r6.c = r1
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L15
        L7b:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8d
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L99
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8d
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L99
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L8d
            return r5
        L8d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.de.poc.PocketVideoListPager"
            java.lang.String r0 = "com_ss_android_ugc_aweme_detail_pocket_PocketVideoListPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L99:
            return r5
        L9a:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.pocket.PocketVideoListPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PocketVideoListPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
