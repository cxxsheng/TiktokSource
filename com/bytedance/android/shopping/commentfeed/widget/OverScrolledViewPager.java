package com.bytedance.android.shopping.commentfeed.widget;

import X.C0DX5;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;

/* loaded from: classes53.dex */
public final class OverScrolledViewPager extends VerticalViewPager {
    public boolean b1;
    public boolean g1;
    public final Rect p1;
    public C0DX5 u1;
    public float v1;
    public int x1;
    public final int y1;

    public final void setOnRefreshListener(C0DX5 c0dx5) {
        this.u1 = c0dx5;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c9  */
    @Override // com.bytedance.android.shopping.commentfeed.widget.VerticalViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.getAction()
            r3 = 0
            r5 = 1
            if (r0 == r5) goto L60
            r2 = 2
            if (r0 != r2) goto L9a
            float r0 = r6.v1
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L1c
            float r0 = r7.getY()
            r6.v1 = r0
        L1c:
            float r1 = r6.v1
            float r0 = r7.getY()
            float r1 = r1 - r0
            int r4 = (int) r1
            int r4 = r4 / r2
            r6.x1 = r4
            boolean r0 = r6.b1
            if (r0 == 0) goto L2d
            if (r4 <= 0) goto L33
        L2d:
            boolean r0 = r6.g1
            if (r0 == 0) goto L9a
            if (r4 < 0) goto L9a
        L33:
            android.graphics.Rect r0 = r6.p1
            int r3 = r0.left
            int r2 = -r4
            int r1 = r0.right
            int r0 = r0.bottom
            int r0 = r0 - r4
            r6.layout(r3, r2, r1, r0)
            boolean r0 = r6.g1
            if (r0 == 0) goto L55
            int r0 = r6.x1
            int r1 = java.lang.Math.abs(r0)
            int r0 = r6.y1
            if (r1 <= r0) goto L55
            X.0DX5 r0 = r6.u1
            if (r0 == 0) goto L55
            r0.LIZ()
        L55:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            if (r0 == 0) goto Lc9
            boolean r5 = r0.booleanValue()
            goto Laa
        L60:
            boolean r0 = r6.b1
            if (r0 != 0) goto L68
            boolean r0 = r6.g1
            if (r0 == 0) goto L9a
        L68:
            int r1 = r6.x1
            int r0 = r6.y1
            if (r1 <= r0) goto L9f
            X.0DX5 r0 = r6.u1
            if (r0 == 0) goto L75
            r0.onLoadMore()
        L75:
            r6.v1 = r3
            android.view.animation.TranslateAnimation r2 = new android.view.animation.TranslateAnimation
            float r1 = r6.getY()
            android.graphics.Rect r0 = r6.p1
            int r0 = r0.top
            float r0 = (float) r0
            r2.<init>(r3, r3, r1, r0)
            r0 = 200(0xc8, double:9.9E-322)
            r2.setDuration(r0)
            r6.startAnimation(r2)
            android.graphics.Rect r0 = r6.p1
            int r3 = r0.left
            int r2 = r0.top
            int r1 = r0.right
            int r0 = r0.bottom
            r6.layout(r3, r2, r1, r0)
        L9a:
            boolean r5 = super.onTouchEvent(r7)
            goto L55
        L9f:
            int r0 = -r0
            if (r1 >= r0) goto L75
            X.0DX5 r0 = r6.u1
            if (r0 == 0) goto L75
            r0.onRefresh()
            goto L75
        Laa:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lbc
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto Lc8
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lbc
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lbc
            if (r0 == 0) goto Lc8
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lbc
            return r5
        Lbc:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.com49.w.OverScrolledViewPager"
            java.lang.String r0 = "com_bytedance_android_shopping_commentfeed_widget_OverScrolledViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lc8:
            return r5
        Lc9:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentfeed.widget.OverScrolledViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public OverScrolledViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b1 = true;
        this.p1 = new Rect();
        this.y1 = DimensUtilKt.getDp(30);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    @Override // com.bytedance.android.shopping.commentfeed.widget.VerticalViewPager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(int r6, float r7, int r8) {
        /*
            r5 = this;
            androidx.viewpager.widget.PagerAdapter r0 = r5.getAdapter()
            r3 = 0
            if (r0 == 0) goto L60
            androidx.viewpager.widget.PagerAdapter r0 = r5.getAdapter()
            int r0 = r0.getCount()
            if (r0 == 0) goto L60
            r2 = 0
            r1 = 1
            if (r6 != 0) goto L47
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 != 0) goto L47
            if (r8 != 0) goto L47
            r5.b1 = r1
        L1d:
            android.graphics.Rect r0 = r5.p1
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2e
            android.graphics.Rect r0 = r5.p1
            int r1 = r0.left
            int r0 = r0.right
            int r1 = r1 - r0
            if (r1 != 0) goto L43
        L2e:
            android.graphics.Rect r4 = r5.p1
            int r3 = r5.getLeft()
            int r2 = r5.getTop()
            int r1 = r5.getRight()
            int r0 = r5.getBottom()
            r4.set(r3, r2, r1, r0)
        L43:
            super.LJIIJ(r6, r7, r8)
            return
        L47:
            androidx.viewpager.widget.PagerAdapter r0 = r5.getAdapter()
            int r0 = r0.getCount()
            int r0 = r0 - r1
            if (r6 != r0) goto L5b
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 != 0) goto L5b
            if (r8 != 0) goto L5b
            r5.g1 = r1
            goto L1d
        L5b:
            r5.b1 = r3
            r5.g1 = r3
            goto L1d
        L60:
            r5.b1 = r3
            r5.g1 = r3
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.commentfeed.widget.OverScrolledViewPager.LJIIJ(int, float, int):void");
    }
}
