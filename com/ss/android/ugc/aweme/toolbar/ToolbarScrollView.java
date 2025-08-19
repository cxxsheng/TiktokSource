package com.ss.android.ugc.aweme.toolbar;

import X.C04AB;
import X.C0XNL;
import X.CountDownTimerC1395210mIm;
import X.InterfaceC1395200mIl;
import X.InterfaceC1395250mIq;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordSideBar;
import com.ss.android.ugc.aweme.toolbar.ToolbarScrollView;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ToolbarScrollView extends ScrollView {
    public int a;
    public InterfaceC1395250mIq b;
    public InterfaceC1395200mIl c;
    public float d;
    public final int e;
    public int f;
    public boolean g;
    public final CountDownTimerC1395210mIm h;

    public final boolean getForceToolbarContentDescUnder() {
        return this.g;
    }

    public final int getMaxHeight() {
        return this.f;
    }

    public final void setForceToolbarContentDescUnder(boolean z) {
        this.g = z;
    }

    public final void setOnScrollChanged(InterfaceC1395250mIq interfaceC1395250mIq) {
        this.b = interfaceC1395250mIq;
    }

    public final void setMaxHeight(int i) {
        this.f = i;
        invalidate();
    }

    public final void setOnScrollStopListener(InterfaceC1395200mIl listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (JatoBoostLancet.isEnable("dispatchScrollViewTouchEvent")) {
            PlayerJatoHelper.onViewScroll();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (((Boolean) StudioCreateCameraSpecificationsRecordSideBar.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return super.canScrollVertically(i);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0mIm] */
    public ToolbarScrollView(Context context) {
        super(context);
        this.a = 1;
        C04AB.LIZ(getContext(), 65.0f);
        this.e = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f = -1;
        this.h = new CountDownTimer() { // from class: X.0mIm
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    ToolbarScrollView toolbarScrollView = this.LIZ;
                    toolbarScrollView.a = 1;
                    InterfaceC1395200mIl interfaceC1395200mIl = toolbarScrollView.c;
                    if (interfaceC1395200mIl != null) {
                        interfaceC1395200mIl.onScrollStop();
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                super(100L, 1L);
            }
        };
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Integer numValueOf;
        boolean zOnInterceptTouchEvent = true;
        if (motionEvent != null && motionEvent.getPointerCount() == 1 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0)) != null && getMeasuredHeight() == viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                this.d = motionEvent.getY();
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            } else if (numValueOf.intValue() != 2 || Math.abs(motionEvent.getY() - this.d) <= this.e) {
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            }
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.to.ToolbarScrollView", "com_ss_android_ugc_aweme_toolbar_ToolbarScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r6 = super.onTouchEvent(r8)
            if (r6 == 0) goto L1a
            int r1 = r8.getAction()
            r2 = 2
            if (r1 == 0) goto L75
            r5 = 1
            if (r1 == r5) goto L6a
            if (r1 == r2) goto L25
            r0 = 3
            if (r1 == r0) goto L6a
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            if (r0 == 0) goto La2
            boolean r5 = r0.booleanValue()
            goto L83
        L25:
            X.0mIm r0 = r7.h
            r0.cancel()
            r7.a = r2
            float r4 = r8.getY()
            float r0 = r7.d
            float r4 = r4 - r0
            r3 = 0
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 >= 0) goto L4f
            float r1 = java.lang.Math.abs(r4)
            int r0 = r7.e
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4f
            X.0mIq r1 = r7.b
            if (r1 == 0) goto L1a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.LIZIZ(r0)
            goto L1a
        L4f:
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 <= 0) goto L1a
            float r1 = java.lang.Math.abs(r4)
            int r0 = r7.e
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L1a
            X.0mIq r1 = r7.b
            if (r1 == 0) goto L1a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.LIZIZ(r0)
            goto L1a
        L6a:
            X.0mIm r0 = r7.h
            if (r0 == 0) goto L71
            com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r0)
        L71:
            r0.start()
            goto L1a
        L75:
            float r0 = r8.getY()
            r7.d = r0
            X.0mIm r0 = r7.h
            r0.cancel()
            r7.a = r2
            goto L1a
        L83:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L95
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L95
            if (r0 == 0) goto La1
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L95
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L95
            if (r0 == 0) goto La1
            defpackage.v2.LIZJ(r5, r8, r7)     // Catch: java.lang.Exception -> L95
            return r5
        L95:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.to.ToolbarScrollView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_toolbar_ToolbarScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La1:
            return r5
        La2:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.ToolbarScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.f;
        if (i3 > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE));
        } else {
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0mIm] */
    public ToolbarScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 1;
        C04AB.LIZ(getContext(), 65.0f);
        this.e = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f = -1;
        this.h = new CountDownTimer() { // from class: X.0mIm
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    ToolbarScrollView toolbarScrollView = this.LIZ;
                    toolbarScrollView.a = 1;
                    InterfaceC1395200mIl interfaceC1395200mIl = toolbarScrollView.c;
                    if (interfaceC1395200mIl != null) {
                        interfaceC1395200mIl.onScrollStop();
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                super(100L, 1L);
            }
        };
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        cancel();
        if (this.a != 2) {
            this.a = 2;
        }
        CountDownTimerC1395210mIm countDownTimerC1395210mIm = this.h;
        if (countDownTimerC1395210mIm != null) {
            CallbackContextCarrier.captureAndSet(countDownTimerC1395210mIm);
        }
        countDownTimerC1395210mIm.start();
        InterfaceC1395250mIq interfaceC1395250mIq = this.b;
        if (interfaceC1395250mIq != null) {
            interfaceC1395250mIq.LIZ();
        }
    }
}
