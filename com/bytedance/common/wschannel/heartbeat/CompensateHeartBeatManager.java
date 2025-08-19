package com.bytedance.common.wschannel.heartbeat;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.channel.impl.ok.ws.CustomHeartBeatWebSocket;
import com.bytedance.common.wschannel.heartbeat.model.AppState;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes49.dex */
public class CompensateHeartBeatManager {
    public AppState currentAppState;
    public Handler mHandler;
    public AtomicBoolean mIsWaitingPong = new AtomicBoolean(false);
    public Runnable mTimeoutCheckRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.CompensateHeartBeatManager.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            OnHeartBeatTimeoutListener onHeartBeatTimeoutListener;
            if (CompensateHeartBeatManager.this.mIsWaitingPong.getAndSet(false) && (onHeartBeatTimeoutListener = CompensateHeartBeatManager.this.timeoutListener) != null) {
                onHeartBeatTimeoutListener.onTimeout();
            }
        }
    };
    public CustomHeartBeatWebSocket mWebSocket;
    public OnHeartBeatTimeoutListener timeoutListener;

    public interface OnHeartBeatTimeoutListener {
        void onTimeout();
    }

    public boolean isWaitingPong() {
        return this.mIsWaitingPong.get();
    }

    public void onReceivePong() {
        this.mIsWaitingPong.set(false);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
    }

    private void waitingForPong() {
        this.mIsWaitingPong.set(true);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        this.mHandler.postDelayed(this.mTimeoutCheckRunnable, 5000L);
    }

    public void setWebSocket(CustomHeartBeatWebSocket customHeartBeatWebSocket) {
        this.mWebSocket = customHeartBeatWebSocket;
    }

    private boolean isBackToFore(AppState appState) {
        if (this.currentAppState == AppState.STATE_BACKGROUND && appState == AppState.STATE_FOREGROUND) {
            return true;
        }
        return false;
    }

    public void updateCurrentAppState(AppState appState) {
        if (!this.mIsWaitingPong.get() && isBackToFore(appState)) {
            try {
                CustomHeartBeatWebSocket customHeartBeatWebSocket = this.mWebSocket;
                if (customHeartBeatWebSocket != null) {
                    customHeartBeatWebSocket.sendPing();
                    waitingForPong();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.heartbeat.CompensateHeartBeatManager", "updateCurrentAppState", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.currentAppState = appState;
    }

    public CompensateHeartBeatManager(OnHeartBeatTimeoutListener onHeartBeatTimeoutListener, Handler handler) {
        this.timeoutListener = onHeartBeatTimeoutListener;
        this.mHandler = handler;
    }
}
