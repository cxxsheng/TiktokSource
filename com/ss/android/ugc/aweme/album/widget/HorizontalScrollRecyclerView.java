package com.ss.android.ugc.aweme.album.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class HorizontalScrollRecyclerView extends RecyclerView {
    public float a;
    public float b;
    public final int c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.w.HorizontalScrollRecyclerView", "com_ss_android_ugc_aweme_album_widget_HorizontalScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            super.dispatchTouchEvent(r7)
            int r3 = r7.getAction()
            r1 = 0
            r2 = 1
            if (r3 == 0) goto L7b
            if (r3 == r2) goto L71
            r0 = 2
            if (r3 == r0) goto L19
            r0 = 3
            if (r3 == r0) goto L71
        L18:
            return r2
        L19:
            boolean r0 = r6.d
            if (r0 != 0) goto L18
            float r3 = r6.a
            float r0 = r7.getX()
            float r3 = r3 - r0
            float r5 = java.lang.Math.abs(r3)
            float r3 = r6.b
            float r0 = r7.getY()
            float r3 = r3 - r0
            float r4 = java.lang.Math.abs(r3)
            int r0 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            java.lang.String r3 = "testForMixScroll"
            if (r0 <= 0) goto L53
            int r0 = r6.c
            float r0 = (float) r0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 <= 0) goto L53
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L49
            r0.requestDisallowInterceptTouchEvent(r2)
        L49:
            r6.d = r2
            X.0ybm r1 = X.C1868270ybm.LIZJ
            java.lang.String r0 = "横滑"
            r1.LIZIZ(r3, r0)
            return r2
        L53:
            int r0 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r0 >= 0) goto L18
            int r0 = r6.c
            float r0 = (float) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L18
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L67
            r0.requestDisallowInterceptTouchEvent(r1)
        L67:
            r6.d = r2
            X.0ybm r1 = X.C1868270ybm.LIZJ
            java.lang.String r0 = "竖滑"
            r1.LIZIZ(r3, r0)
            return r2
        L71:
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L18
            r0.requestDisallowInterceptTouchEvent(r1)
            return r2
        L7b:
            float r0 = r7.getX()
            r6.a = r0
            float r0 = r7.getY()
            r6.b = r0
            r6.d = r1
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L18
            r0.requestDisallowInterceptTouchEvent(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.widget.HorizontalScrollRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HorizontalScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = ViewConfiguration.get(context).getScaledPagingTouchSlop() / 2;
    }
}
