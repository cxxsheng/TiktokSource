package com.ss.android.ugc.aweme.im.sdk.relations;

import X.C0XNL;
import X.C960590azm;
import X.C962640b35;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TopOnlineRecyclerView extends RecyclerView {
    public boolean a;
    public int b;
    public int c;
    public VelocityTracker d;

    public TopOnlineRecyclerView() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (motionEvent != null && motionEvent.getAction() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.TopOnlineRecyclerView", "com_ss_android_ugc_aweme_im_sdk_relations_TopOnlineRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            float r0 = r7.getX()
            int r4 = (int) r0
            float r0 = r7.getY()
            int r3 = (int) r0
            android.view.VelocityTracker r0 = r6.d
            if (r0 != 0) goto L19
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.d = r0
        L19:
            android.view.VelocityTracker r0 = r6.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.addMovement(r7)
            int r1 = r7.getAction()
            if (r1 == 0) goto Lbb
            r5 = 0
            r2 = 1
            if (r1 == r2) goto L9e
            r0 = 2
            if (r1 == r0) goto L4c
            r0 = 3
            if (r1 == r0) goto L9e
            android.view.VelocityTracker r0 = r6.d
            if (r0 == 0) goto L3d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.recycle()
            r6.d = r5
        L3d:
            boolean r2 = super.onInterceptTouchEvent(r7)
        L41:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Le0
            boolean r5 = r0.booleanValue()
            goto Lc1
        L4c:
            android.view.VelocityTracker r0 = r6.d
            if (r0 != 0) goto L56
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.d = r0
        L56:
            android.view.VelocityTracker r1 = r6.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r0)
            android.view.VelocityTracker r0 = r6.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r1 = r0.getXVelocity()
            android.view.VelocityTracker r0 = r6.d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r0 = r0.getYVelocity()
            float r1 = java.lang.Math.abs(r1)
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3d
            int r0 = r6.b
            int r4 = r4 - r0
            int r1 = java.lang.Math.abs(r4)
            int r0 = r6.c
            int r3 = r3 - r0
            int r0 = java.lang.Math.abs(r3)
            if (r1 <= r0) goto L3d
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            X.0X1J r0 = new X.0X1J
            r0.<init>(r2)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            goto L41
        L9e:
            android.view.ViewParent r0 = r6.getParent()
            r1 = 0
            r0.requestDisallowInterceptTouchEvent(r1)
            android.view.VelocityTracker r0 = r6.d
            if (r0 == 0) goto Lb2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.recycle()
            r6.d = r5
        Lb2:
            X.0X1J r0 = new X.0X1J
            r0.<init>(r1)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            goto L3d
        Lbb:
            r6.b = r4
            r6.c = r3
            goto L3d
        Lc1:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld3
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld3
            if (r0 == 0) goto Ldf
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld3
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld3
            if (r0 == 0) goto Ldf
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Ld3
            return r5
        Ld3:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.rel.TopOnlineRecyclerView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_im_sdk_relations_TopOnlineRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ldf:
            return r5
        Le0:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.TopOnlineRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopOnlineRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        C960590azm c960590azm = C962640b35.LIZ;
        if (C962640b35.LIZIZ) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        } else {
            super.onMeasure(i, i2);
        }
    }
}
