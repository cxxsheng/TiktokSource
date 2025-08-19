package com.ss.android.ugc.aweme.discover.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PreventParentInterruptRecyclerView extends RecyclerView {
    public boolean a;
    public float b;

    public final boolean getPreventInterrupt() {
        return this.a;
    }

    public final void setPreventInterrupt(boolean z) {
        this.a = z;
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.PreventParentInterruptRecyclerView", "com_ss_android_ugc_aweme_discover_ui_PreventParentInterruptRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.a
            if (r0 != 0) goto L9
            boolean r0 = super.dispatchTouchEvent(r10)
            return r0
        L9:
            if (r10 == 0) goto L29
            int r0 = r10.getAction()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r5 = 1
            if (r2 == 0) goto L29
            int r0 = r2.intValue()
            if (r0 != 0) goto L2e
            float r0 = r10.getX()
            r9.b = r0
            android.view.ViewParent r0 = r9.getParent()
            r0.requestDisallowInterceptTouchEvent(r5)
        L29:
            boolean r0 = super.dispatchTouchEvent(r10)
            return r0
        L2e:
            r3 = 0
            if (r2 == 0) goto L29
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L87
            float r8 = r9.b
            float r7 = r10.getX()
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r9.getLayoutManager()
            boolean r0 = r6 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L7f
            androidx.recyclerview.widget.LinearLayoutManager r6 = (androidx.recyclerview.widget.LinearLayoutManager) r6
            if (r6 == 0) goto L7f
            int r4 = r6.findFirstVisibleItemPosition()
            int r2 = r6.findLastVisibleItemPosition()
            int r1 = r6.getChildCount()
            int r0 = r6.getItemCount()
            if (r1 <= 0) goto L7f
            if (r4 != 0) goto L71
            r0 = -1
            boolean r0 = r9.canScrollHorizontally(r0)
            if (r0 != 0) goto L7f
            int r0 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r0 >= 0) goto L7f
        L69:
            android.view.ViewParent r0 = r9.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L29
        L71:
            int r0 = r0 - r5
            if (r2 != r0) goto L7f
            boolean r0 = r9.canScrollHorizontally(r5)
            if (r0 != 0) goto L7f
            int r0 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r0 <= 0) goto L7f
            goto L69
        L7f:
            android.view.ViewParent r0 = r9.getParent()
            r0.requestDisallowInterceptTouchEvent(r5)
            goto L29
        L87:
            int r0 = r2.intValue()
            if (r0 == r5) goto L94
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L29
        L94:
            android.view.ViewParent r0 = r9.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.PreventParentInterruptRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreventParentInterruptRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
