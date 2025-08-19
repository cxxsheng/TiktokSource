package com.tt.miniapp.util;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes30.dex */
public class CountDownHelper {
    public Handler Handler;
    public ICountDownListener mCountDownListener;
    public Object mCountDownTimer;
    public long mLastRunningMS;

    public interface ICountDownListener {
        void onFinish();

        void onTick(long j);
    }

    public void pause() {
        this.Handler.post(new Runnable() { // from class: com.tt.miniapp.util.CountDownHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Object obj = CountDownHelper.this.mCountDownTimer;
                if (obj != null) {
                    ((android.os.CountDownTimer) obj).cancel();
                }
            }
        });
    }

    public void resume() {
        this.Handler.post(new Runnable() { // from class: com.tt.miniapp.util.CountDownHelper.3
            public CallbackRunnable _d_p;

            public static android.os.CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(android.os.CountDownTimer countDownTimer) {
                if (countDownTimer != null) {
                    CallbackContextCarrier.captureAndSet(countDownTimer);
                }
                return countDownTimer.start();
            }

            @Override // java.lang.Runnable
            public void run() {
                CountDownHelper countDownHelper = CountDownHelper.this;
                countDownHelper.updateTimer(countDownHelper.mLastRunningMS);
                Object obj = CountDownHelper.this.mCountDownTimer;
                if (obj != null) {
                    android_os_CountDownTimer_fork_by_transmit_start((android.os.CountDownTimer) obj);
                }
            }
        });
    }

    public void stop() {
        this.Handler.post(new Runnable() { // from class: com.tt.miniapp.util.CountDownHelper.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Object obj = CountDownHelper.this.mCountDownTimer;
                if (obj != null) {
                    ((android.os.CountDownTimer) obj).cancel();
                }
            }
        });
    }

    public CountDownHelper() {
        BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(bdpHandler, "CountDownHelper_<init>_Handler");
        this.Handler = bdpHandler;
    }

    public void setListener(ICountDownListener iCountDownListener) {
        this.mCountDownListener = iCountDownListener;
    }

    public void start(final long j) {
        this.Handler.post(new Runnable() { // from class: com.tt.miniapp.util.CountDownHelper.1
            public CallbackRunnable _d_p;

            public static android.os.CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(android.os.CountDownTimer countDownTimer) {
                if (countDownTimer != null) {
                    CallbackContextCarrier.captureAndSet(countDownTimer);
                }
                return countDownTimer.start();
            }

            @Override // java.lang.Runnable
            public void run() {
                CountDownHelper.this.updateTimer(j);
                Object obj = CountDownHelper.this.mCountDownTimer;
                if (obj != null) {
                    android_os_CountDownTimer_fork_by_transmit_start((android.os.CountDownTimer) obj);
                }
            }
        });
    }

    public void updateTimer(long j) {
        this.mCountDownTimer = new android.os.CountDownTimer(j, 100L) { // from class: com.tt.miniapp.util.CountDownHelper.5
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_util_CountDownHelper$5_fork_by_transmit_onFinish();
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_tt_miniapp_util_CountDownHelper$5_fork_by_transmit_onFinish() {
                ICountDownListener iCountDownListener = CountDownHelper.this.mCountDownListener;
                if (iCountDownListener != null) {
                    iCountDownListener.onFinish();
                }
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                CountDownHelper countDownHelper = CountDownHelper.this;
                countDownHelper.mLastRunningMS = j2;
                countDownHelper.mCountDownListener.onTick(j2);
            }
        };
    }
}
