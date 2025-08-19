package com.ss.android.ugc.aweme.commercialize.views;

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

    public final void setScrollOffset(int i) {
        if (this.b != i) {
            this.b = i;
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        super.onViewRemoved(child);
        if (Intrinsics.areEqual(this.c, child)) {
            this.c = null;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.HeaderFrameLayout", "com_ss_android_ugc_aweme_commercialize_views_HeaderFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        super.onViewAdded(child);
        if (this.a != -1 && child.getId() == this.a) {
            if (this.c == null) {
                this.c = child;
                return;
            }
            throw new RuntimeException("dup header");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r0 = "ad_disable_header_touch_event"
            r2 = 0
            boolean r0 = r1.getBooleanValue(r0, r2)
            if (r0 == 0) goto L17
            boolean r0 = super.dispatchTouchEvent(r8)
            return r0
        L17:
            android.view.View r6 = r7.c
            int r0 = r8.getActionMasked()
            r3 = 2
            if (r0 == 0) goto La0
            if (r0 != r3) goto Lb5
            float r0 = r8.getY()
            int r1 = (int) r0
            int r0 = r7.f
            int r4 = r1 - r0
            r7.f = r1
        L2d:
            if (r6 == 0) goto Ld4
            int r0 = r8.getActionMasked()
            if (r0 != r3) goto Ld4
            boolean r0 = r7.getCanScroll()
            if (r0 == 0) goto Ld4
            boolean r0 = r7.i
            r3 = 1
            if (r0 != 0) goto L54
            float r1 = r8.getY()
            int r0 = r7.g
            float r0 = (float) r0
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            r0 = 1101004800(0x41a00000, float:20.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L54
            r7.i = r3
        L54:
            int r0 = r7.b
            int r0 = r0 + r4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            int r0 = r6.getMeasuredHeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r5.compareTo(r4)
            if (r0 >= 0) goto L98
            r5 = r4
        L6e:
            int r1 = r5.intValue()
            boolean r0 = r7.i
            if (r0 == 0) goto Ld4
            boolean r0 = r7.h
            if (r0 == 0) goto Lbc
            int r0 = r7.b
            if (r1 != r0) goto Lb8
            r7.h = r2
            android.view.MotionEvent r0 = android.view.MotionEvent.obtainNoHistory(r8)
            r0.setAction(r2)
            super.dispatchTouchEvent(r0)
            r0.recycle()
            android.view.MotionEvent r0 = android.view.MotionEvent.obtainNoHistory(r8)
            super.dispatchTouchEvent(r0)
            r0.recycle()
            return r3
        L98:
            int r0 = r5.compareTo(r1)
            if (r0 <= 0) goto L6e
            r5 = r1
            goto L6e
        La0:
            float r0 = r8.getY()
            int r0 = (int) r0
            r7.g = r0
            float r0 = r8.getY()
            int r0 = (int) r0
            r7.f = r0
            android.animation.Animator r0 = r7.j
            if (r0 == 0) goto Lb5
            r0.cancel()
        Lb5:
            r4 = 0
            goto L2d
        Lb8:
            r7.setScrollOffset(r1)
            return r3
        Lbc:
            int r0 = r7.b
            if (r1 == r0) goto Ld4
            r7.h = r3
            r7.setScrollOffset(r1)
            android.view.MotionEvent r1 = android.view.MotionEvent.obtainNoHistory(r8)
            r0 = 3
            r1.setAction(r0)
            super.dispatchTouchEvent(r1)
            r1.recycle()
            return r3
        Ld4:
            android.view.MotionEvent r1 = android.view.MotionEvent.obtainNoHistory(r8)
            boolean r0 = super.dispatchTouchEvent(r1)
            r1.recycle()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.views.HeaderFrameLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d = i;
        this.e = i2;
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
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
            if (r0 == 0) goto Lc1
            r0 = r7
            kotlin.collections.IntIterator r0 = (kotlin.collections.IntIterator) r0
            int r0 = r0.nextInt()
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r10, r0)
            int r1 = r5.getVisibility()
            r0 = 8
            if (r1 == r0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            android.widget.FrameLayout$LayoutParams r6 = (android.widget.FrameLayout.LayoutParams) r6
            int r4 = r5.getMeasuredWidth()
            int r3 = r5.getMeasuredHeight()
            int r1 = r6.gravity
            r0 = -1
            if (r1 != r0) goto L56
            r1 = 8388659(0x800033, float:1.1755015E-38)
        L56:
            int r0 = r10.getLayoutDirection()
            int r0 = android.view.Gravity.getAbsoluteGravity(r1, r0)
            r1 = r0 & 7
            r2 = r0 & 112(0x70, float:1.57E-43)
            r0 = 1
            if (r1 == r0) goto Laf
            r0 = 5
            if (r1 == r0) goto Lbb
            int r1 = r6.leftMargin
            int r1 = r1 + r9
        L6b:
            r0 = 16
            if (r2 == r0) goto L9d
            r0 = 80
            if (r2 == r0) goto La9
            int r2 = r6.topMargin
            int r2 = r2 + r8
        L76:
            int r4 = r4 + r1
            int r3 = r3 + r2
            android.view.View r0 = r10.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L8d
            int r6 = r10.b
            int r0 = r5.getMeasuredHeight()
            int r6 = r6 - r0
            int r2 = r2 + r6
        L88:
            int r3 = r3 + r6
        L89:
            r5.layout(r1, r2, r4, r3)
            goto L1f
        L8d:
            android.view.View r0 = r10.c
            if (r0 == 0) goto L89
            int r0 = r10.b
            int r2 = r2 + r0
            boolean r0 = r10.getCanScaleContent()
            if (r0 != 0) goto L89
            int r6 = r10.b
            goto L88
        L9d:
            int r0 = r15 - r8
            int r0 = r0 - r3
            int r2 = r0 / 2
            int r2 = r2 + r8
            int r0 = r6.topMargin
            int r2 = r2 + r0
            int r0 = r6.bottomMargin
            goto Lad
        La9:
            int r2 = r15 - r3
            int r0 = r6.bottomMargin
        Lad:
            int r2 = r2 - r0
            goto L76
        Laf:
            int r0 = r14 - r9
            int r0 = r0 - r4
            int r1 = r0 / 2
            int r1 = r1 + r9
            int r0 = r6.leftMargin
            int r1 = r1 + r0
            int r0 = r6.rightMargin
            goto Lbf
        Lbb:
            int r1 = r14 - r4
            int r0 = r6.rightMargin
        Lbf:
            int r1 = r1 - r0
            goto L6b
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.views.HeaderFrameLayout.onLayout(boolean, int, int, int, int):void");
    }
}
