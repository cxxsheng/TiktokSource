package com.tt.miniapphost.ad.mannor;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes43.dex */
public final class LivePlayerTimer {
    public static final Companion Companion = new Companion();
    public long elapsedTime;
    public Handler handler;
    public boolean isTimerRunning;
    public long beforePoint = -1;
    public final LivePlayerTimer$timerRunnable$1 timerRunnable = new Runnable() { // from class: com.tt.miniapphost.ad.mannor.LivePlayerTimer$timerRunnable$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            LivePlayerTimer livePlayerTimer = this.this$0;
            if (livePlayerTimer.isTimerRunning) {
                livePlayerTimer.elapsedTime += 200;
                Handler handler = livePlayerTimer.handler;
                if (handler != null) {
                    handler.postDelayed(this, 200L);
                }
            }
        }
    };

    public final long getElapsedTime() {
        return this.elapsedTime;
    }

    public static final class Companion {
        public final LivePlayerTimer getInstance() {
            return new LivePlayerTimer();
        }
    }

    public final void pauseTimer() {
        this.isTimerRunning = false;
        Handler handler = this.handler;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.timerRunnable);
        }
    }

    public final void savePoint() {
        if (this.isTimerRunning) {
            this.beforePoint = getElapsedTime();
        }
    }

    public final void destroyTimer() {
        this.isTimerRunning = false;
        Handler handler = this.handler;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.timerRunnable);
        }
        this.handler = null;
        this.elapsedTime = 0L;
    }

    public final long getPointDuration() {
        if (this.beforePoint == -1) {
            return 0L;
        }
        long elapsedTime = getElapsedTime() - this.beforePoint;
        this.beforePoint = -1L;
        return elapsedTime;
    }

    public final void startOrResumeTimer() {
        if (!this.isTimerRunning) {
            this.isTimerRunning = true;
            if (this.handler == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LivePlayerTimer_startOrResumeTimer_handler");
                this.handler = transmitHandler;
                this.elapsedTime = 0L;
            }
            Handler handler = this.handler;
            if (handler != null) {
                handler.postDelayed(this.timerRunnable, 200L);
            }
        }
    }
}
