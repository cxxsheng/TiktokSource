package com.ss.android.ugc.aweme.teen.discovery.ui.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HorizontalScrollRecyclerView extends FpsRecyclerView {
    public float c;
    public float d;
    public final int e;
    public boolean f;

    @Override // com.ss.android.ugc.aweme.views.FpsRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.dis.ui.w.HorizontalScrollRecyclerView", "com_ss_android_ugc_aweme_teen_discovery_ui_widget_HorizontalScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    @Override // com.ss.android.ugc.aweme.views.FpsRecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.dispatchTouchEvent(r6)
            int r3 = r6.getAction()
            r2 = 0
            r1 = 1
            if (r3 == 0) goto L6b
            if (r3 == r1) goto L61
            r0 = 2
            if (r3 == r0) goto L19
            r0 = 3
            if (r3 == r0) goto L61
        L18:
            return r1
        L19:
            boolean r0 = r5.f
            if (r0 != 0) goto L18
            float r3 = r5.c
            float r0 = r6.getX()
            float r3 = r3 - r0
            float r4 = java.lang.Math.abs(r3)
            float r3 = r5.d
            float r0 = r6.getY()
            float r3 = r3 - r0
            float r3 = java.lang.Math.abs(r3)
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 <= 0) goto L4a
            int r0 = r5.e
            float r0 = (float) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4a
            android.view.ViewParent r0 = r5.getParent()
            if (r0 == 0) goto L47
            r0.requestDisallowInterceptTouchEvent(r1)
        L47:
            r5.f = r1
            return r1
        L4a:
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 >= 0) goto L18
            int r0 = r5.e
            float r0 = (float) r0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L18
            android.view.ViewParent r0 = r5.getParent()
            if (r0 == 0) goto L5e
            r0.requestDisallowInterceptTouchEvent(r2)
        L5e:
            r5.f = r1
            return r1
        L61:
            android.view.ViewParent r0 = r5.getParent()
            if (r0 == 0) goto L18
            r0.requestDisallowInterceptTouchEvent(r2)
            return r1
        L6b:
            float r0 = r6.getX()
            r5.c = r0
            float r0 = r6.getY()
            r5.d = r0
            r5.f = r2
            android.view.ViewParent r0 = r5.getParent()
            if (r0 == 0) goto L18
            r0.requestDisallowInterceptTouchEvent(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.discovery.ui.widget.HorizontalScrollRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        this.e = ViewConfiguration.get(context).getScaledPagingTouchSlop() / 2;
    }
}
