package com.bytedance.ies.android.rifle.views;

import X.C0XNL;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class HeaderFrameLayout extends FrameLayout {
    public int a;
    public int b;
    public View c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public Animator j;

    public boolean getCanScaleContent() {
        return true;
    }

    public boolean getCanScroll() {
        return false;
    }

    public final View getHeader() {
        return this.c;
    }

    public final int getHeaderId() {
        return this.a;
    }

    public final int getScrollOffset() {
        return this.b;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (Intrinsics.areEqual(this.c, view)) {
            this.c = null;
        }
    }

    public final void setScrollOffset(int i) {
        if (this.b != i) {
            this.b = i;
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.a != -1 && view.getId() == this.a) {
            if (this.c == null) {
                this.c = view;
                return;
            }
            throw new RuntimeException("dup header");
        }
    }

    public final void setHeaderId(int i) {
        if (this.a != i) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (!Intrinsics.areEqual(this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) {
                this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                requestLayout();
            }
            this.a = i;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.vie3.HeaderFrameLayout", "com_bytedance_ies_android_rifle_views_HeaderFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.rifle.views.HeaderFrameLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public HeaderFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d = i;
        this.e = i2;
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        /*
            r10 = this;
            int r9 = r10.getPaddingLeft()
            int r8 = r10.getPaddingTop()
            int r0 = r10.getPaddingRight()
            int r14 = r14 - r0
            int r0 = r10.getPaddingBottom()
            int r15 = r15 - r0
            r1 = 0
            int r0 = r10.getChildCount()
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r1, r0)
            java.util.Iterator r7 = r0.iterator()
        L1f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lc8
            r0 = r7
            kotlin.collections.IntIterator r0 = (kotlin.collections.IntIterator) r0
            int r0 = r0.nextInt()
            android.view.View r5 = r10.getChildAt(r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r0)
            int r1 = r5.getVisibility()
            r0 = 8
            if (r1 == r0) goto L1f
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            if (r6 == 0) goto Lc0
            android.widget.FrameLayout$LayoutParams r6 = (android.widget.FrameLayout.LayoutParams) r6
            int r4 = r5.getMeasuredWidth()
            int r3 = r5.getMeasuredHeight()
            int r1 = r6.gravity
            r0 = -1
            if (r1 != r0) goto L55
            r1 = 8388659(0x800033, float:1.1755015E-38)
        L55:
            int r0 = r10.getLayoutDirection()
            int r0 = android.view.Gravity.getAbsoluteGravity(r1, r0)
            r1 = r0 & 7
            r2 = r0 & 112(0x70, float:1.57E-43)
            r0 = 1
            if (r1 == r0) goto Lae
            r0 = 5
            if (r1 == r0) goto Lba
            int r1 = r6.leftMargin
            int r1 = r1 + r9
        L6a:
            r0 = 16
            if (r2 == r0) goto L9c
            r0 = 80
            if (r2 == r0) goto La8
            int r2 = r6.topMargin
            int r2 = r2 + r8
        L75:
            int r4 = r4 + r1
            int r3 = r3 + r2
            android.view.View r0 = r10.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L8c
            int r6 = r10.b
            int r0 = r5.getMeasuredHeight()
            int r6 = r6 - r0
            int r2 = r2 + r6
        L87:
            int r3 = r3 + r6
        L88:
            r5.layout(r1, r2, r4, r3)
            goto L1f
        L8c:
            android.view.View r0 = r10.c
            if (r0 == 0) goto L88
            int r0 = r10.b
            int r2 = r2 + r0
            boolean r0 = r10.getCanScaleContent()
            if (r0 != 0) goto L88
            int r6 = r10.b
            goto L87
        L9c:
            int r0 = r15 - r8
            int r0 = r0 - r3
            int r2 = r0 / 2
            int r2 = r2 + r8
            int r0 = r6.topMargin
            int r2 = r2 + r0
            int r0 = r6.bottomMargin
            goto Lac
        La8:
            int r2 = r15 - r3
            int r0 = r6.bottomMargin
        Lac:
            int r2 = r2 - r0
            goto L75
        Lae:
            int r0 = r14 - r9
            int r0 = r0 - r4
            int r1 = r0 / 2
            int r1 = r1 + r9
            int r0 = r6.leftMargin
            int r1 = r1 + r0
            int r0 = r6.rightMargin
            goto Lbe
        Lba:
            int r1 = r14 - r4
            int r0 = r6.rightMargin
        Lbe:
            int r1 = r1 - r0
            goto L6a
        Lc0:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"
            r1.<init>(r0)
            throw r1
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.android.rifle.views.HeaderFrameLayout.onLayout(boolean, int, int, int, int):void");
    }
}
