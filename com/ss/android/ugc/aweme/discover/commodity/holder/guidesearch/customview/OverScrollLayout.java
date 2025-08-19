package com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.customview;

import X.InterfaceC1180260gi5;
import X.InterfaceC1180350giE;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class OverScrollLayout extends LinearLayout {
    public RecyclerView a;
    public final Rect b;
    public boolean c;
    public float d;
    public InterfaceC1180260gi5 e;
    public InterfaceC1180350giE f;
    public int g;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() >= 0 && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0) instanceof RecyclerView)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            this.a = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        }
    }

    public final void setLayoutListener(InterfaceC1180350giE interfaceC1180350giE) {
        this.f = interfaceC1180350giE;
    }

    public final void setOverScrollListener(InterfaceC1180260gi5 interfaceC1180260gi5) {
        this.e = interfaceC1180260gi5;
    }

    public final void setPosition(int i) {
        this.g = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r1 = r9.getAction()
            r5 = 1
            if (r1 == 0) goto L6b
            r2 = 1050253722(0x3e99999a, float:0.3)
            r0 = 2
            if (r1 == r0) goto L79
            int r0 = r9.getAction()
            r4 = 0
            if (r0 != r5) goto L77
            float r1 = r9.getX()
            float r0 = r8.d
            float r1 = r1 - r0
            int r0 = (int) r1
            float r0 = (float) r0
            float r0 = r0 * r2
            int r1 = (int) r0
            r0 = 80
            if (r1 < r0) goto L70
            r7 = 1
        L29:
            r3 = r7
        L2a:
            boolean r0 = r8.c
            if (r0 == 0) goto L6b
            androidx.recyclerview.widget.RecyclerView r6 = r8.a
            if (r6 == 0) goto L69
            android.view.animation.TranslateAnimation r2 = new android.view.animation.TranslateAnimation
            int r1 = r6.getLeft()
            android.graphics.Rect r0 = r8.b
            int r0 = r0.left
            int r1 = r1 - r0
            float r1 = (float) r1
            r0 = 0
            r2.<init>(r1, r0, r0, r0)
            X.0lzr r0 = new X.0lzr
            r0.<init>()
            r2.setInterpolator(r0)
            r0 = 200(0xc8, double:9.9E-322)
            r2.setDuration(r0)
            if (r7 == 0) goto L59
            X.0hDE r0 = new X.0hDE
            r0.<init>()
            r2.setAnimationListener(r0)
        L59:
            r6.startAnimation(r2)
            android.graphics.Rect r0 = r8.b
            int r3 = r0.left
            int r2 = r0.top
            int r1 = r0.right
            int r0 = r0.bottom
            r6.layout(r3, r2, r1, r0)
        L69:
            r8.c = r4
        L6b:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r0 == 0) goto Lbc
            goto L98
        L70:
            r0 = -80
            if (r1 > r0) goto L77
            r3 = 2
            r7 = 1
            goto L2a
        L77:
            r7 = 0
            goto L29
        L79:
            float r1 = r9.getX()
            float r0 = r8.d
            float r1 = r1 - r0
            int r0 = (int) r1
            float r0 = (float) r0
            float r0 = r0 * r2
            int r6 = (int) r0
            androidx.recyclerview.widget.RecyclerView r4 = r8.a
            if (r4 == 0) goto L6b
            android.graphics.Rect r0 = r8.b
            int r3 = r0.left
            int r3 = r3 + r6
            int r2 = r0.top
            int r1 = r0.right
            int r1 = r1 + r6
            int r0 = r0.bottom
            r4.layout(r3, r2, r1, r0)
            goto L6b
        L98:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Laf
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Laf
            if (r0 == 0) goto Lbb
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Laf
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Laf
            if (r0 == 0) goto Lbb
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)     // Catch: java.lang.Exception -> Laf
            defpackage.v2.LIZJ(r5, r9, r8)     // Catch: java.lang.Exception -> Laf
            return r5
        Laf:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.d.com5.hol.gui3.cus12.OverScrollLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_customview_OverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lbb:
            return r5
        Lbc:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.customview.OverScrollLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.customview.OverScrollLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public OverScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = new Rect();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC1180350giE interfaceC1180350giE = this.f;
        if (interfaceC1180350giE != null) {
            interfaceC1180350giE.LIZIZ(this.g);
        }
        super.onLayout(z, i, i2, i3, i4);
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            this.b.set(recyclerView.getLeft(), recyclerView.getTop(), recyclerView.getRight(), recyclerView.getBottom());
        }
        InterfaceC1180350giE interfaceC1180350giE2 = this.f;
        if (interfaceC1180350giE2 != null) {
            interfaceC1180350giE2.LIZ(this.g);
        }
    }
}
