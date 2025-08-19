package com.ss.android.ugc.aweme.share.socialpanel.dialog;

import X.C0XNL;
import X.InterfaceC1083860eCb;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SocialActionsPanelRecyclerView extends RecyclerView {
    public float a;
    public float b;

    public SocialActionsPanelRecyclerView() {
        throw null;
    }

    public final void setControlsCallback(InterfaceC1083860eCb callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.soc5.di.SocialActionsPanelRecyclerView", "com_ss_android_ugc_aweme_share_socialpanel_dialog_SocialActionsPanelRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L81
            int r0 = r7.getAction()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        La:
            r3 = 0
            if (r1 == 0) goto L1f
            int r0 = r1.intValue()
            if (r0 != 0) goto L53
            float r0 = r7.getRawX()
            r6.a = r0
            float r0 = r7.getRawY()
            r6.b = r0
        L1f:
            r2 = 1
            if (r7 == 0) goto L51
            int r0 = r7.getAction()
            if (r0 != 0) goto L51
            r0 = 1
        L29:
            r1 = -1
            if (r0 == 0) goto L49
            boolean r0 = r6.canScrollVertically(r2)
            if (r0 == 0) goto L38
            boolean r0 = r6.canScrollVertically(r1)
            if (r0 != 0) goto L49
        L38:
            super.onInterceptTouchEvent(r7)
            r6.stopScroll()
        L3e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto La2
            boolean r5 = r0.booleanValue()
            goto L83
        L49:
            boolean r3 = super.onInterceptTouchEvent(r7)
            r6.canScrollVertically(r1)
            goto L3e
        L51:
            r0 = 0
            goto L29
        L53:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L1f
            float r2 = r7.getRawY()
            float r0 = r6.b
            float r2 = r2 - r0
            float r1 = r6.a
            float r0 = r7.getRawX()
            float r1 = r1 - r0
            float r0 = r7.getRawX()
            r6.a = r0
            float r0 = r7.getRawY()
            r6.b = r0
            float r1 = java.lang.Math.abs(r1)
            float r0 = java.lang.Math.abs(r2)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L1f
            goto L3e
        L81:
            r1 = 0
            goto La
        L83:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L95
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L95
            if (r0 == 0) goto La1
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L95
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L95
            if (r0 == 0) goto La1
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L95
            return r5
        L95:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sha.soc5.di.SocialActionsPanelRecyclerView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_share_socialpanel_dialog_SocialActionsPanelRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La1:
            return r5
        La2:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanelRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialActionsPanelRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
