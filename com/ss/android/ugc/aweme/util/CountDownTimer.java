package com.ss.android.ugc.aweme.util;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;

/* loaded from: classes20.dex */
public class CountDownTimer implements WeakHandler.IHandler {
    public boolean mCancelled;
    public CountDownTimerListener mCountDownTimerListener;
    public final long mCountdownInterval;
    public boolean mFinished;
    public Handler mHandler;
    public final long mMillisInFuture;
    public long mMillisLeftPaused;
    public boolean mPaused;
    public boolean mRunning;
    public long mStopTimeInFuture;

    public interface CountDownTimerListener {
        void onFinish();

        void onStart();

        void onTick(long j);
    }

    public long getMillisLeftPaused() {
        return this.mMillisLeftPaused;
    }

    public synchronized boolean isCancelled() {
        return this.mCancelled;
    }

    public synchronized boolean isFinished() {
        return this.mFinished;
    }

    public synchronized boolean isPaused() {
        return this.mPaused;
    }

    public synchronized boolean isRunning() {
        return this.mRunning;
    }

    public final synchronized void cancel() {
        this.mCancelled = true;
        this.mRunning = false;
        this.mPaused = false;
        QmiHandler.removeMessages2(this.mHandler, 1);
    }

    public synchronized void pause() {
        if (this.mRunning) {
            this.mPaused = true;
            QmiHandler.removeMessages2(this.mHandler, 1);
            this.mMillisLeftPaused = this.mStopTimeInFuture - SystemClock.elapsedRealtime();
        }
    }

    public synchronized void resume() {
        if (this.mPaused) {
            this.mPaused = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.mMillisLeftPaused;
            this.mStopTimeInFuture = jElapsedRealtime + j;
            long j2 = this.mMillisInFuture - j;
            long j3 = this.mCountdownInterval;
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(1), j3 - (j2 % j3));
        }
    }

    public final synchronized CountDownTimer start() {
        this.mPaused = false;
        this.mCancelled = false;
        this.mFinished = false;
        this.mRunning = true;
        if (this.mMillisInFuture <= 0) {
            this.mFinished = true;
            this.mRunning = false;
            CountDownTimerListener countDownTimerListener = this.mCountDownTimerListener;
            if (countDownTimerListener != null) {
                countDownTimerListener.onFinish();
            }
            return this;
        }
        CountDownTimerListener countDownTimerListener2 = this.mCountDownTimerListener;
        if (countDownTimerListener2 != null) {
            countDownTimerListener2.onStart();
        }
        this.mStopTimeInFuture = SystemClock.elapsedRealtime() + this.mMillisInFuture;
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    public void setCountDownTimerListener(CountDownTimerListener countDownTimerListener) {
        this.mCountDownTimerListener = countDownTimerListener;
        if (this.mFinished && countDownTimerListener != null) {
            countDownTimerListener.onFinish();
        }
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
                    CountDownTimerListener countDownTimerListener = this.mCountDownTimerListener;
                    if (countDownTimerListener != null) {
                        countDownTimerListener.onFinish();
                    }
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    CountDownTimerListener countDownTimerListener2 = this.mCountDownTimerListener;
                    if (countDownTimerListener2 != null) {
                        countDownTimerListener2.onTick(jElapsedRealtime);
                    }
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    long j2 = this.mCountdownInterval;
                    if (jElapsedRealtime < j2) {
                        long j3 = jElapsedRealtime - jElapsedRealtime3;
                        if (j3 >= 0) {
                            j = j3;
                        }
                    } else {
                        long j4 = j2 - jElapsedRealtime3;
                        while (j4 < 0) {
                            j4 += this.mCountdownInterval;
                        }
                        j = j4;
                    }
                    Handler handler = this.mHandler;
                    handler.sendMessageDelayed(handler.obtainMessage(1), j);
                }
            }
        }
    }

    public CountDownTimer(long j, long j2, CountDownTimerListener countDownTimerListener) {
        this.mMillisInFuture = j;
        this.mCountdownInterval = j2;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "CountDownTimer_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mCountDownTimerListener = countDownTimerListener;
    }
}
