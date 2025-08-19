package com.ss.android.ugc.aweme.hotspot.discuss.view;

import X.C1655106Ti;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotDiscussRelativeLayout extends RelativeLayout {
    public final C1655106Ti a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        Integer num = (Integer) this.a.b.getValue();
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return super.canScrollVertically(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            X.06Ti r0 = r6.a
            androidx.lifecycle.MutableLiveData r0 = r0.b
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L21
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L21
            r6.requestDisallowInterceptTouchEvent(r1)
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L45
            boolean r5 = r0.booleanValue()
            goto L26
        L21:
            boolean r1 = super.onTouchEvent(r7)
            goto L16
        L26:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L38
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L38
            if (r0 == 0) goto L44
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L38
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L38
            if (r0 == 0) goto L44
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L38
            return r5
        L38:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.hot.dis5.v.HotSpotDiscussRelativeLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_hotspot_discuss_view_HotSpotDiscussRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L44:
            return r5
        L45:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussRelativeLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotDiscussRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.a = (C1655106Ti) ViewModelProviders.of((FragmentActivity) activity).get(C1655106Ti.class);
    }
}
