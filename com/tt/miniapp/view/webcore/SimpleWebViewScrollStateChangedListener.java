package com.tt.miniapp.view.webcore;

import android.os.Handler;
import android.os.SystemClock;
import android.view.VelocityTracker;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes31.dex */
public abstract class SimpleWebViewScrollStateChangedListener {
    public final Handler mHandler;
    public long mLastFlingingTime;
    public long mLastScrollTime;
    public Runnable mRunnable;
    public long mStartScrollTime;
    public int mState;
    public VelocityTracker mVelocityTracker;

    public abstract void onStartFling();

    public abstract void onStartScroll();

    public abstract void onStopFling(long j);

    public abstract void onStopScroll(long j);

    public SimpleWebViewScrollStateChangedListener() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SimpleWebViewScrollStateChangedListener_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.view.VelocityTracker r0 = r3.mVelocityTracker
            if (r0 != 0) goto Lf
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r3.mVelocityTracker = r0
        Lf:
            android.view.VelocityTracker r0 = r3.mVelocityTracker
            if (r0 == 0) goto L16
            r0.addMovement(r4)
        L16:
            int r2 = r4.getAction()
            r1 = 1
            if (r2 == r1) goto L21
            r0 = 3
            if (r2 == r0) goto L21
        L20:
            return
        L21:
            int r0 = r3.mState
            if (r0 != r1) goto L5f
            android.view.VelocityTracker r2 = r3.mVelocityTracker
            if (r2 == 0) goto L30
            r1 = 100
            r0 = 1148846080(0x447a0000, float:1000.0)
            r2.computeCurrentVelocity(r1, r0)
        L30:
            android.view.VelocityTracker r0 = r3.mVelocityTracker
            r2 = 0
            if (r0 == 0) goto L67
            float r0 = r0.getXVelocity()
        L39:
            float r0 = java.lang.Math.abs(r0)
            r1 = 1140457472(0x43fa0000, float:500.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L53
            android.view.VelocityTracker r0 = r3.mVelocityTracker
            if (r0 == 0) goto L4b
            float r2 = r0.getYVelocity()
        L4b:
            float r0 = java.lang.Math.abs(r2)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L5f
        L53:
            r0 = 2
            r3.mState = r0
            long r0 = android.os.SystemClock.elapsedRealtime()
            r3.mLastFlingingTime = r0
            r3.onStartFling()
        L5f:
            android.view.VelocityTracker r0 = r3.mVelocityTracker
            if (r0 == 0) goto L20
            r0.clear()
            return
        L67:
            r0 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.webcore.SimpleWebViewScrollStateChangedListener.handleTouchEvent(android.view.MotionEvent):void");
    }

    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        this.mLastScrollTime = SystemClock.elapsedRealtime();
        Runnable runnable = this.mRunnable;
        if (runnable == null) {
            runnable = new Runnable() { // from class: com.tt.miniapp.view.webcore.SimpleWebViewScrollStateChangedListener.onScrollChanged.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SimpleWebViewScrollStateChangedListener simpleWebViewScrollStateChangedListener = SimpleWebViewScrollStateChangedListener.this;
                    if (simpleWebViewScrollStateChangedListener.mState == 2) {
                        simpleWebViewScrollStateChangedListener.onStopFling(SystemClock.elapsedRealtime() - SimpleWebViewScrollStateChangedListener.this.mLastFlingingTime);
                    }
                    SimpleWebViewScrollStateChangedListener simpleWebViewScrollStateChangedListener2 = SimpleWebViewScrollStateChangedListener.this;
                    simpleWebViewScrollStateChangedListener2.onStopScroll(simpleWebViewScrollStateChangedListener2.mLastScrollTime - simpleWebViewScrollStateChangedListener2.mStartScrollTime);
                    SimpleWebViewScrollStateChangedListener simpleWebViewScrollStateChangedListener3 = SimpleWebViewScrollStateChangedListener.this;
                    simpleWebViewScrollStateChangedListener3.mState = 0;
                    simpleWebViewScrollStateChangedListener3.mStartScrollTime = 0L;
                    simpleWebViewScrollStateChangedListener3.mLastScrollTime = 0L;
                    simpleWebViewScrollStateChangedListener3.mLastFlingingTime = 0L;
                }
            };
            this.mRunnable = runnable;
        }
        QmiHandler.removeCallbacks2(this.mHandler, runnable);
        if (this.mState == 0) {
            this.mState = 1;
            this.mStartScrollTime = SystemClock.elapsedRealtime();
            onStartScroll();
        }
        this.mHandler.postDelayed(runnable, 200L);
    }
}
