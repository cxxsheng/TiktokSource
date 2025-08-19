package com.ss.android.ugc.aweme.feed.long_press_panel.ui;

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

/* loaded from: classes34.dex */
public final class EasyHorizontalScrollRecyclerView extends RecyclerView {
    public int a;
    public int b;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.EasyHorizontalScrollRecyclerView", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_EasyHorizontalScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto Lb
            int r0 = r7.getAction()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Lb:
            r2 = 1056964608(0x3f000000, float:0.5)
            r3 = 0
            if (r0 == 0) goto L53
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L53
            int r0 = r6.a
            int r0 = r7.findPointerIndex(r0)
            if (r0 < 0) goto L48
            float r0 = r7.getX(r0)
            float r0 = r0 + r2
            int r2 = (int) r0
            int r1 = r6.getScrollState()
            r0 = 1
            if (r1 == r0) goto L44
            int r0 = r6.b
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            if (r0 == 0) goto L36
            r3 = 1
        L36:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r6.getLayoutManager()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.long_press_panel.ui.EasyHorizontalLinearLayoutManager
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.feed.long_press_panel.ui.EasyHorizontalLinearLayoutManager r1 = (com.ss.android.ugc.aweme.feed.long_press_panel.ui.EasyHorizontalLinearLayoutManager) r1
            if (r1 == 0) goto L44
            r1.a = r3
        L44:
            boolean r3 = super.onInterceptTouchEvent(r7)
        L48:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Lbb
            boolean r5 = r0.booleanValue()
            goto L9c
        L53:
            if (r7 == 0) goto L73
            int r0 = r7.getAction()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L73
            int r0 = r1.intValue()
            if (r0 != 0) goto L82
            int r0 = r7.getPointerId(r3)
            r6.a = r0
            float r0 = r7.getX()
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.b = r0
        L73:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r6.getLayoutManager()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.long_press_panel.ui.EasyHorizontalLinearLayoutManager
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.feed.long_press_panel.ui.EasyHorizontalLinearLayoutManager r1 = (com.ss.android.ugc.aweme.feed.long_press_panel.ui.EasyHorizontalLinearLayoutManager) r1
            if (r1 == 0) goto L44
            r1.a = r3
            goto L44
        L82:
            int r1 = r1.intValue()
            r0 = 5
            if (r1 != r0) goto L73
            int r0 = r7.getActionIndex()
            int r0 = r7.getPointerId(r0)
            r6.a = r0
            float r0 = r7.getX()
            float r0 = r0 + r2
            int r0 = (int) r0
            r6.b = r0
            goto L73
        L9c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lae
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lae
            if (r0 == 0) goto Lba
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lae
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lae
            if (r0 == 0) goto Lba
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lae
            return r5
        Lae:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.lon1.ui.EasyHorizontalScrollRecyclerView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_feed_long_press_panel_ui_EasyHorizontalScrollRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lba:
            return r5
        Lbb:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.ui.EasyHorizontalScrollRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EasyHorizontalScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasyHorizontalScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
    }
}
