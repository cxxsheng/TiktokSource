package com.tt.miniapp.util;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CountDownTimer implements WeakHandler.IHandler {
    public final int MSG;
    public final long countdownInterval;
    public final CountDownTimerListener listener;
    public boolean mCancelled;
    public boolean mFinished;
    public Handler mHandler;
    public long mMillisLeftPaused;
    public boolean mPaused;
    public boolean mRunning;
    public long mStopTimeInFuture;
    public final long millisInFuture;

    public interface CountDownTimerListener {
        void onFinish();

        void onStart();

        void onTick(long j);
    }

    public final CountDownTimerListener getListener() {
        return this.listener;
    }

    public final synchronized boolean isCancelled() {
        return this.mCancelled;
    }

    public final synchronized boolean isFinished() {
        return this.mFinished;
    }

    public final synchronized boolean isPaused() {
        return this.mPaused;
    }

    public final synchronized boolean isRunning() {
        return this.mRunning;
    }

    public final synchronized void cancel() {
        this.mCancelled = true;
        this.mRunning = false;
        this.mPaused = false;
        QmiHandler.removeMessages2(this.mHandler, this.MSG);
    }

    public final synchronized void pause() {
        if (this.mRunning) {
            this.mPaused = true;
            QmiHandler.removeMessages2(this.mHandler, this.MSG);
            this.mMillisLeftPaused = this.mStopTimeInFuture - SystemClock.elapsedRealtime();
        }
    }

    public final synchronized void resume() {
        if (this.mPaused) {
            this.mPaused = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.mMillisLeftPaused;
            this.mStopTimeInFuture = jElapsedRealtime + j;
            long j2 = this.millisInFuture - j;
            long j3 = this.countdownInterval;
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(this.MSG), j3 - (j2 % j3));
        }
    }

    public final synchronized CountDownTimer start() {
        this.mPaused = false;
        this.mCancelled = false;
        this.mFinished = false;
        this.mRunning = true;
        if (this.millisInFuture <= 0) {
            this.mFinished = true;
            this.mRunning = false;
            this.listener.onFinish();
            return this;
        }
        this.listener.onStart();
        this.mStopTimeInFuture = SystemClock.elapsedRealtime() + this.millisInFuture;
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(this.MSG));
        return this;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        synchronized (this) {
            if (!this.mCancelled && !this.mPaused) {
                long jElapsedRealtime = this.mStopTimeInFuture - SystemClock.elapsedRealtime();
                long j = 0;
                if (jElapsedRealtime <= 0) {
                    this.mFinished = true;
                    this.mRunning = false;
                    this.listener.onFinish();
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.listener.onTick(jElapsedRealtime);
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    long j2 = this.countdownInterval;
                    if (jElapsedRealtime < j2) {
                        long j3 = jElapsedRealtime - jElapsedRealtime3;
                        if (j3 >= 0) {
                            j = j3;
                        }
                    } else {
                        long j4 = j2 - jElapsedRealtime3;
                        while (j4 < 0) {
                            j4 += this.countdownInterval;
                        }
                        j = j4;
                    }
                    Handler handler = this.mHandler;
                    handler.sendMessageDelayed(handler.obtainMessage(this.MSG), j);
                }
            }
        }
    }

    public CountDownTimer(long j, long j2, CountDownTimerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.millisInFuture = j;
        this.countdownInterval = j2;
        this.listener = listener;
        this.MSG = 1;
        com.bytedance.common.utility.collection.WeakHandler weakHandler = new com.bytedance.common.utility.collection.WeakHandler(this);
        QmiHandler.setName2(weakHandler, "CountDownTimer_<init>");
        this.mHandler = weakHandler;
    }
}
