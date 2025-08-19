package com.ss.android.ugc.aweme.teen.commonfeed.pinch;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.pinch.SupportPinchFrameLayout;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SupportPinchFrameLayout extends FrameLayout {
    public View.OnTouchListener a;
    public View.OnTouchListener b;
    public boolean c;
    public boolean d;
    public boolean e;
    public float f;
    public float g;
    public final Rect h;
    public boolean i;
    public FrameLayout j;
    public boolean k;
    public final Lazy l;

    private final TeenFeedStatusVM getFeedStatusActivityVM() {
        return (TeenFeedStatusVM) this.l.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ie7);
        this.j = frameLayout;
        if (frameLayout != null) {
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0k2q
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    SupportPinchFrameLayout supportPinchFrameLayout = this.a;
                    if (!supportPinchFrameLayout.i) {
                        supportPinchFrameLayout.i = true;
                        double d = 14;
                        supportPinchFrameLayout.h.top = i2 - UnitUtils.dp2px(d);
                        this.a.h.bottom = i4 + UnitUtils.dp2px(d);
                        Rect rect = this.a.h;
                        rect.left = i;
                        rect.right = i3;
                    }
                }
            });
        }
    }

    public final void setPinchEnable(boolean z) {
        this.k = z;
    }

    public final void setPinchListener(View.OnTouchListener onTouchListener) {
        this.a = onTouchListener;
    }

    public final void setPinchSeekBarListener(View.OnTouchListener onTouchListener) {
        this.b = onTouchListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.k
            if (r0 != 0) goto L14
            boolean r0 = super.onInterceptTouchEvent(r7)
        L8:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Ld9
            boolean r5 = r0.booleanValue()
            goto Lba
        L14:
            com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM r0 = r6.getFeedStatusActivityVM()
            boolean r0 = com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt.isInCleanMode(r0)
            r6.d = r0
            android.view.View$OnTouchListener r0 = r6.a
            r2 = 0
            if (r0 == 0) goto L96
            boolean r0 = r0.onTouch(r6, r7)
        L27:
            r6.c = r0
            r3 = 1
            if (r0 != 0) goto L5f
            boolean r0 = r6.d
            if (r0 == 0) goto Lb2
            if (r7 == 0) goto Lac
            int r0 = r7.getActionMasked()
            if (r0 != 0) goto L61
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            float r0 = r7.getX()
            r6.f = r0
            float r0 = r7.getY()
            r6.g = r0
            android.graphics.Rect r2 = r6.h
            float r0 = r7.getX()
            int r1 = (int) r0
            float r0 = r7.getY()
            int r0 = (int) r0
            boolean r0 = r2.contains(r1, r0)
            if (r0 == 0) goto Lac
            r6.e = r3
        L5f:
            r0 = 1
            goto L8
        L61:
            int r1 = r7.getActionMasked()
            r0 = 2
            if (r1 != r0) goto L98
            float r1 = r7.getX()
            float r0 = r6.f
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            float r1 = r7.getY()
            float r0 = r6.g
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            float r1 = java.lang.Math.max(r2, r0)
            android.content.Context r0 = r6.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledPagingTouchSlop()
            int r0 = r0 / 4
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lac
            goto L5f
        L96:
            r0 = 0
            goto L27
        L98:
            int r0 = r7.getActionMasked()
            if (r0 == r3) goto La5
            int r1 = r7.getActionMasked()
            r0 = 3
            if (r1 != r0) goto Lac
        La5:
            android.view.ViewParent r0 = r6.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
        Lac:
            boolean r0 = super.onInterceptTouchEvent(r7)
            goto L8
        Lb2:
            X.C1308860k3V.LIZLLL = r2
            boolean r0 = super.onInterceptTouchEvent(r7)
            goto L8
        Lba:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lcc
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lcc
            if (r0 == 0) goto Ld8
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lcc
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lcc
            if (r0 == 0) goto Ld8
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lcc
            return r5
        Lcc:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.te.com12.pin.SupportPinchFrameLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_teen_commonfeed_pinch_SupportPinchFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld8:
            return r5
        Ld9:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.pinch.SupportPinchFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.c
            if (r0 == 0) goto L18
            android.view.View$OnTouchListener r0 = r6.a
            if (r0 == 0) goto Lb
            r0.onTouch(r6, r7)
        Lb:
            r0 = 1
        Lc:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lcf
            boolean r5 = r0.booleanValue()
            goto Lb0
        L18:
            boolean r0 = r6.d
            if (r0 == 0) goto Laa
            boolean r0 = r6.e
            java.lang.String r3 = " y:"
            r2 = 0
            if (r0 == 0) goto L67
            android.graphics.Rect r4 = r6.h
            if (r7 == 0) goto L64
            float r0 = r7.getX()
            int r1 = (int) r0
            float r0 = r7.getY()
            int r0 = (int) r0
        L31:
            boolean r0 = r4.contains(r1, r0)
            if (r0 == 0) goto L67
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onTouchEvent seekBarBounds.contains true x:"
            r1.append(r0)
            if (r7 == 0) goto L62
            float r0 = r7.getX()
            int r0 = (int) r0
        L47:
            r1.append(r0)
            r1.append(r3)
            if (r7 == 0) goto L54
            float r0 = r7.getY()
            int r2 = (int) r0
        L54:
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.view.View$OnTouchListener r0 = r6.b
            if (r0 == 0) goto Lb
            r0.onTouch(r6, r7)
            goto Lb
        L62:
            r0 = 0
            goto L47
        L64:
            r1 = 0
            r0 = 0
            goto L31
        L67:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onTouchEvent seekBarBounds.contains false x:"
            r1.append(r0)
            if (r7 == 0) goto La8
            float r0 = r7.getX()
            int r0 = (int) r0
        L77:
            r1.append(r0)
            r1.append(r3)
            if (r7 == 0) goto La6
            float r0 = r7.getY()
            int r0 = (int) r0
        L84:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.view.View$OnTouchListener r0 = r6.a
            if (r0 == 0) goto L91
            r0.onTouch(r6, r7)
        L91:
            boolean r0 = r6.e
            if (r0 == 0) goto Lb
            if (r7 == 0) goto L9b
            r0 = 3
            r7.setAction(r0)
        L9b:
            android.view.View$OnTouchListener r0 = r6.b
            if (r0 == 0) goto La2
            r0.onTouch(r6, r7)
        La2:
            r6.e = r2
            goto Lb
        La6:
            r0 = 0
            goto L84
        La8:
            r0 = 0
            goto L77
        Laa:
            boolean r0 = super.onTouchEvent(r7)
            goto Lc
        Lb0:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc2
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc2
            if (r0 == 0) goto Lce
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc2
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc2
            if (r0 == 0) goto Lce
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lc2
            return r5
        Lc2:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.te.com12.pin.SupportPinchFrameLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_teen_commonfeed_pinch_SupportPinchFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lce:
            return r5
        Lcf:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.pinch.SupportPinchFrameLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportPinchFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new Rect();
        this.k = true;
        this.l = UiExtKt.LJJI(new ALambdaS859S0100000_28(context, 740));
    }
}
