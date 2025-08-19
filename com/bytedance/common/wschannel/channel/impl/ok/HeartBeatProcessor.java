package com.bytedance.common.wschannel.channel.impl.ok;

import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.channel.impl.ok.ws.CustomHeartBeatWebSocket;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Response;
import okio.ByteString;

/* loaded from: classes47.dex */
public class HeartBeatProcessor {
    public final Handler mHandler;
    public final HeartBeatListener mListener;
    public CustomHeartBeatWebSocket mWebSocket;
    public long DEFAULT_PING_INTERVAL_MIN = 270000;
    public long mCurBackgroundHeart = 270000;
    public long mSuccessHeart = 270000;
    public AtomicBoolean mWaitingForPong = new AtomicBoolean(false);
    public Runnable mTimeoutCheckRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.HeartBeatProcessor.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            if (HeartBeatProcessor.this.mWaitingForPong.getAndSet(false)) {
                HeartBeatProcessor.this.disConnect();
                HeartBeatListener heartBeatListener = HeartBeatProcessor.this.mListener;
                if (heartBeatListener != null) {
                    heartBeatListener.onHeartBeatTimeout();
                }
            }
        }
    };
    public Runnable mSendHeartBeatRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.channel.impl.ok.HeartBeatProcessor.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            HeartBeatProcessor.this.sendPing();
            HeartBeatProcessor.this.schedule();
        }
    };
    public long mPongTimeout = 5000;

    public interface HeartBeatListener {
        void onHeartBeatTimeout();
    }

    public void onAppStateChanged(boolean z) {
    }

    public long getSuccessHeatBeatInterval() {
        return this.mSuccessHeart;
    }

    private void waitingForPong() {
        this.mWaitingForPong.set(true);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        this.mHandler.postDelayed(this.mTimeoutCheckRunnable, this.mPongTimeout);
    }

    public void disConnect() {
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        QmiHandler.removeCallbacks2(this.mHandler, this.mSendHeartBeatRunnable);
        this.mWaitingForPong.set(false);
    }

    public void schedule() {
        long j = this.DEFAULT_PING_INTERVAL_MIN;
        QmiHandler.removeCallbacks2(this.mHandler, this.mSendHeartBeatRunnable);
        this.mHandler.postDelayed(this.mSendHeartBeatRunnable, j);
    }

    public void sendPing() {
        try {
            CustomHeartBeatWebSocket customHeartBeatWebSocket = this.mWebSocket;
            if (customHeartBeatWebSocket != null) {
                customHeartBeatWebSocket.sendPing();
                waitingForPong();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.HeartBeatProcessor", "sendPing", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setPongTimeout(long j) {
        this.mPongTimeout = j;
    }

    private void updatePingInterval(Response response) {
        String strHeader;
        if (response != null && (strHeader = response.header("Handshake-Options")) != null) {
            for (String str : strHeader.split(";")) {
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split("=");
                    if ("ping-interval".equals(strArrSplit[0])) {
                        try {
                            this.DEFAULT_PING_INTERVAL_MIN = Long.parseLong(strArrSplit[1]) * 1000;
                            return;
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.HeartBeatProcessor", "updatePingInterval", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    public void onOpenSuccess(CustomHeartBeatWebSocket customHeartBeatWebSocket, Response response) {
        this.mWebSocket = customHeartBeatWebSocket;
        updatePingInterval(response);
        schedule();
    }

    public void onReceivePong(CustomHeartBeatWebSocket customHeartBeatWebSocket, ByteString byteString) {
        this.mWaitingForPong.set(false);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
    }

    public HeartBeatProcessor(Handler handler, HeartBeatListener heartBeatListener) {
        this.mHandler = handler;
        this.mListener = heartBeatListener;
    }
}
