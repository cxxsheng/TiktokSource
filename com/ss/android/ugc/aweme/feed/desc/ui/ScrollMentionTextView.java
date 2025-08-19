package com.ss.android.ugc.aweme.feed.desc.ui;

import X.C0E4J;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C818160VwR;
import X.InterfaceC839960WqV;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Scroller;
import android.widget.TextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.MentionTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public class ScrollMentionTextView extends MentionTextView {
    public float A;
    public final Lazy B;
    public boolean C;
    public boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9839t;
    public boolean u;
    public boolean v;
    public final Lazy w;
    public Scroller x;
    public final Lazy y;
    public boolean z;

    public final InterfaceC839960WqV getListener() {
        return null;
    }

    public final void setListener(InterfaceC839960WqV interfaceC839960WqV) {
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView
    public final boolean skipHook() {
        return true;
    }

    public final boolean getClearTextFutureAfterSetText() {
        return this.C;
    }

    public final boolean getContentScrollToEnd() {
        return this.u;
    }

    public final boolean getLastLineFadeEnable() {
        return this.z;
    }

    public final boolean getTopFadeEnableAfterScroll() {
        return this.v;
    }

    @Override // android.view.View
    public final void requestLayout() {
        super.requestLayout();
    }

    private final int[] getFadeColors() {
        return (int[]) this.B.getValue();
    }

    private final GestureDetector getGestureDetector() {
        return (GestureDetector) this.y.getValue();
    }

    private final int getScaledTouchSlop() {
        return ((Number) this.w.getValue()).intValue();
    }

    public final void setClearTextFutureAfterSetText(boolean z) {
        this.C = z;
    }

    @Override // android.widget.TextView
    public void setHeight(int i) {
        super.setHeight(i);
    }

    public final void setLastLineFadeEnable(boolean z) {
        this.z = z;
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        super.setLines(i);
    }

    public final void setTopFadeEnableAfterScroll(boolean z) {
        this.v = z;
    }

    public final void setCanFling(boolean z) {
        this.f9839t = z;
        if (z) {
            if (this.x == null) {
                this.x = new Scroller(getContext());
            }
            setScroller(this.x);
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper() && (this instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (onClickListener == null) {
            LJJIII(this, onClickListener);
        } else {
            LJJIII(this, new ACListenerS16S0200000_2(this, onClickListener, 517));
        }
    }

    public ScrollMentionTextView(Context context) {
        super(context);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 211));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 388));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 387));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    @Override // com.ss.android.ugc.aweme.views.MentionTextView, com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r21) {
        /*
            r20 = this;
            java.lang.String r0 = "canvas"
            r3 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = com.ss.android.ugc.aweme.lancet.PerformanceLancet.isBenchmarkPerformanceExperimentEnable()
            r10 = 1
            r9 = 0
            r4 = r20
            if (r0 == 0) goto L1b
            boolean r0 = com.ss.android.ugc.aweme.lancet.PerformanceLancet.isBenchmarkPerformancePoor()
            if (r0 == 0) goto L21
        L17:
            super.onDraw(r3)
            return
        L1b:
            int r1 = X.C464000I1j.LIZIZ
            r0 = -1
            if (r1 != r0) goto L21
            goto L17
        L21:
            int r0 = r4.getMeasuredHeight()
            float r1 = (float) r0
            float r0 = r4.A
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L2e
            r4.A = r1
        L2e:
            float r1 = r4.A
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r4)
            float r0 = (float) r0
            float r1 = r1 + r0
            r4.A = r1
            int r0 = r4.getLineHeight()
            float r6 = (float) r0
            float r0 = r4.A
            float r6 = r6 / r0
            boolean r0 = r4.z
            r8 = 1065353216(0x3f800000, float:1.0)
            r7 = 2
            r1 = 3
            r5 = 0
            r12 = 0
            if (r0 == 0) goto Lb4
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r4)
            boolean r0 = r4.canScrollVertically(r0)
            if (r0 == 0) goto Lb4
            float[] r0 = new float[r1]
            r0[r9] = r12
            r0[r10] = r6
            r0[r7] = r8
            float r13 = r4.A
            int[] r16 = r4.getFadeColors()
            android.graphics.LinearGradient r11 = new android.graphics.LinearGradient
            android.graphics.Shader$TileMode r18 = android.graphics.Shader.TileMode.CLAMP
            r14 = r12
            r15 = r12
            r17 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
        L6d:
            boolean r0 = r4.v
            if (r0 == 0) goto L99
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r4)
            if (r0 <= 0) goto L99
            float[] r2 = new float[r1]
            r2[r9] = r12
            r2[r10] = r6
            r2[r7] = r8
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r4)
            float r1 = (float) r0
            float r0 = r4.A
            int[] r17 = r4.getFadeColors()
            android.graphics.LinearGradient r5 = new android.graphics.LinearGradient
            android.graphics.Shader$TileMode r19 = android.graphics.Shader.TileMode.CLAMP
            r13 = r12
            r14 = r1
            r15 = r12
            r16 = r0
            r18 = r2
            r12 = r5
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
        L99:
            android.text.TextPaint r2 = r4.getPaint()
            if (r5 == 0) goto Lb0
            if (r11 == 0) goto Lb2
            android.graphics.ComposeShader r1 = new android.graphics.ComposeShader
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            r1.<init>(r5, r11, r0)
            r11 = r1
        La9:
            r2.setShader(r11)
            super.onDraw(r3)
            return
        Lb0:
            if (r11 != 0) goto La9
        Lb2:
            r11 = r5
            goto La9
        Lb4:
            r11 = r5
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    @Override // com.ss.android.ugc.aweme.views.MentionTextView, X.C1210990hVe, com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r2 = 0
            if (r7 == 0) goto L22
            boolean r1 = super.onTouchEvent(r7)
            boolean r0 = r6.i
            if (r0 == 0) goto L92
            int r1 = r7.getAction()
            r3 = 1
            if (r1 == 0) goto L79
            if (r1 == r3) goto L55
            r0 = 2
            if (r1 == r0) goto L2d
            r0 = 3
            if (r1 == r0) goto L55
        L1a:
            android.view.GestureDetector r0 = r6.getGestureDetector()
            r0.onTouchEvent(r7)
            r2 = 1
        L22:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Lba
            boolean r5 = r0.booleanValue()
            goto L96
        L2d:
            boolean r0 = r6.r
            if (r0 != 0) goto L48
            float r1 = r7.getY()
            float r0 = r6.s
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            int r0 = r6.getScaledTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L46
            r2 = 1
        L46:
            r6.r = r2
        L48:
            r7.getY()
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L1a
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L1a
        L55:
            android.text.Layout r0 = r6.getLayout()
            if (r0 == 0) goto L77
            int r1 = r0.getHeight()
            int r0 = r6.getHeight()
            int r1 = r1 - r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r6)
            if (r1 >= r0) goto L77
            r0 = 1
        L6b:
            r6.u = r0
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L1a
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L1a
        L77:
            r0 = 0
            goto L6b
        L79:
            float r0 = r7.getY()
            r6.s = r0
            r6.r = r2
            android.widget.Scroller r0 = r6.x
            if (r0 == 0) goto L88
            r0.abortAnimation()
        L88:
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L1a
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L1a
        L92:
            r6.r = r2
            r2 = r1
            goto L22
        L96:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lad
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lad
            if (r0 == 0) goto Lb9
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lad
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lad
            if (r0 == 0) goto Lb9
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> Lad
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lad
            return r5
        Lad:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.des2.ui.ScrollMentionTextView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_feed_desc_ui_ScrollMentionTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lb9:
            return r5
        Lba:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        if (this.C) {
            setTextFuture(null);
        }
    }

    public ScrollMentionTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS835S0100000_4(this, 211));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 388));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 387));
    }

    public static void LJJIII(MentionTextView mentionTextView, View.OnClickListener onClickListener) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(mentionTextView, onClickListener);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(mentionTextView, onClickListener);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(onClickListener);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }
}
