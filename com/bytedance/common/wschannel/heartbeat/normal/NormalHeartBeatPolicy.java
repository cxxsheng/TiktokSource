package com.bytedance.common.wschannel.heartbeat.normal;

import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.heartbeat.BaseHeartBeatPolicy;
import com.bytedance.common.wschannel.heartbeat.HeartBeatReactListener;
import com.bytedance.common.wschannel.heartbeat.model.AppState;
import com.bytedance.common.wschannel.heartbeat.monitor.HeartBeatMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Response;

/* loaded from: classes49.dex */
public class NormalHeartBeatPolicy extends BaseHeartBeatPolicy<NormalHeartBeatMeta> {
    public Handler mHandler;
    public HeartBeatReactListener mReactListener;
    public Runnable mSendHeartBeatRunnable;
    public Runnable mTimeoutCheckRunnable;
    public AtomicBoolean mWaitingForPong;

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onAppStateUpdate(AppState appState) {
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onDisconnected() {
        disConnect();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onPingSendSuccess() {
        waitingForPong();
    }

    private void waitingForPong() {
        this.mWaitingForPong.set(true);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        this.mHandler.postDelayed(this.mTimeoutCheckRunnable, ((NormalHeartBeatMeta) this.mMeta).getTimeout());
    }

    public void disConnect() {
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        QmiHandler.removeCallbacks2(this.mHandler, this.mSendHeartBeatRunnable);
        this.mWaitingForPong.set(false);
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onReceivePong() {
        this.mWaitingForPong.set(false);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        HeartBeatMonitor.getInstance().onPingSuccess();
    }

    public void schedule() {
        long pingInterval = ((NormalHeartBeatMeta) this.mMeta).getPingInterval();
        QmiHandler.removeCallbacks2(this.mHandler, this.mSendHeartBeatRunnable);
        this.mHandler.postDelayed(this.mSendHeartBeatRunnable, pingInterval);
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onConnected(Response response) {
        updatePingInterval(response);
        schedule();
    }

    public NormalHeartBeatPolicy(NormalHeartBeatMeta normalHeartBeatMeta) {
        super(normalHeartBeatMeta);
        this.mWaitingForPong = new AtomicBoolean(false);
        this.mTimeoutCheckRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.normal.NormalHeartBeatPolicy.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (NormalHeartBeatPolicy.this.mWaitingForPong.getAndSet(false)) {
                    NormalHeartBeatPolicy.this.disConnect();
                    HeartBeatReactListener heartBeatReactListener = NormalHeartBeatPolicy.this.mReactListener;
                    if (heartBeatReactListener != null) {
                        heartBeatReactListener.onHeartBeatTimeout();
                        HeartBeatMonitor.getInstance().onPingTimeout();
                    }
                }
            }
        };
        this.mSendHeartBeatRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.normal.NormalHeartBeatPolicy.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                NormalHeartBeatPolicy normalHeartBeatPolicy = NormalHeartBeatPolicy.this;
                if (normalHeartBeatPolicy.mReactListener != null) {
                    normalHeartBeatPolicy.schedule();
                    NormalHeartBeatPolicy.this.mReactListener.onSendPing();
                }
            }
        };
    }

    private void updatePingInterval(Response response) {
        if (((NormalHeartBeatMeta) this.mMeta).getPingInterval() != -1) {
            return;
        }
        if (response == null) {
            ((NormalHeartBeatMeta) this.mMeta).setPingInterval(270000L);
            return;
        }
        String strHeader = response.header("Handshake-Options");
        if (strHeader != null) {
            String[] strArrSplit = strHeader.split(";");
            int length = strArrSplit.length;
            long j = -1;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str = strArrSplit[i];
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit2 = str.split("=");
                    if ("ping-interval".equals(strArrSplit2[0])) {
                        try {
                            j = Long.parseLong(strArrSplit2[1]) * 1000;
                            break;
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.heartbeat.nor.NormalHeartBeatPolicy", "updatePingInterval", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            j = 270000;
                        }
                    } else {
                        continue;
                    }
                }
                i++;
            }
            if (j != -1) {
                ((NormalHeartBeatMeta) this.mMeta).setPingInterval(j);
                return;
            }
        }
        ((NormalHeartBeatMeta) this.mMeta).setPingInterval(270000L);
    }

    @Override // com.bytedance.common.wschannel.heartbeat.BaseHeartBeatPolicy
    public void init(HeartBeatReactListener heartBeatReactListener, Handler handler) {
        this.mReactListener = heartBeatReactListener;
        this.mHandler = handler;
    }
}
