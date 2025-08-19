package com.bytedance.common.wschannel.heartbeat.smart.state;

import android.os.Handler;
import com.bytedance.common.wschannel.heartbeat.HeartBeatReactListener;
import com.bytedance.common.wschannel.heartbeat.model.AppState;
import com.bytedance.common.wschannel.heartbeat.smart.SmartHeartBeatMeta;
import com.bytedance.common.wschannel.heartbeat.smart.SmartHeartBeatStateMachine;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Response;

/* loaded from: classes49.dex */
public class StableHeartBeatState implements ISmartHeartBeatState {
    public final Handler mHandler;
    public SmartHeartBeatStateMachine machine;
    public SmartHeartBeatMeta meta;
    public long plumbPingInterval;
    public HeartBeatReactListener reactListener;
    public int totalFailCount;
    public AtomicBoolean mWaitingForPong = new AtomicBoolean(false);
    public Runnable mTimeoutCheckRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.smart.state.StableHeartBeatState.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            if (StableHeartBeatState.this.mWaitingForPong.getAndSet(false)) {
                StableHeartBeatState.this.disConnect();
                StableHeartBeatState stableHeartBeatState = StableHeartBeatState.this;
                stableHeartBeatState.totalFailCount++;
                stableHeartBeatState.meta.getMaxPingFailCount();
                HeartBeatReactListener heartBeatReactListener = StableHeartBeatState.this.reactListener;
                if (heartBeatReactListener != null) {
                    heartBeatReactListener.onHeartBeatTimeout();
                }
            }
        }
    };
    public Runnable mSendHeartBeatRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.smart.state.StableHeartBeatState.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            StableHeartBeatState stableHeartBeatState = StableHeartBeatState.this;
            if (stableHeartBeatState.reactListener != null) {
                stableHeartBeatState.schedule();
                StableHeartBeatState.this.reactListener.onSendPing();
            }
        }
    };

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onPingSendSuccess() {
        waitingForPong();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.smart.state.ISmartHeartBeatState
    public StateType provideType() {
        return StateType.STABLE;
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onDisconnected() {
        disConnect();
        this.machine.onIdleState();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onReceivePong() {
        this.totalFailCount = 0;
        this.mWaitingForPong.set(false);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
    }

    private void waitingForPong() {
        this.mWaitingForPong.set(true);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        this.mHandler.postDelayed(this.mTimeoutCheckRunnable, this.meta.getPingTimeOut());
    }

    public void disConnect() {
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        QmiHandler.removeCallbacks2(this.mHandler, this.mSendHeartBeatRunnable);
        this.mWaitingForPong.set(false);
    }

    public void schedule() {
        long j = this.plumbPingInterval;
        this.meta.setCurrentPingInterval(j);
        QmiHandler.removeCallbacks2(this.mHandler, this.mSendHeartBeatRunnable);
        this.mHandler.postDelayed(this.mSendHeartBeatRunnable, j);
    }

    @Override // com.bytedance.common.wschannel.heartbeat.smart.state.ISmartHeartBeatState
    public void onEnterThisState() {
        if (this.totalFailCount >= this.meta.getMaxPingFailCount()) {
            this.totalFailCount = 0;
            this.machine.onPlumbState();
        } else {
            this.plumbPingInterval = this.meta.getPlumbPingInterval() - this.meta.getSuccessStep();
            schedule();
        }
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onConnected(Response response) {
        schedule();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onAppStateUpdate(AppState appState) {
        if (appState == AppState.STATE_FOREGROUND) {
            this.machine.onActiveState();
            disConnect();
        }
    }

    public StableHeartBeatState(HeartBeatReactListener heartBeatReactListener, SmartHeartBeatStateMachine smartHeartBeatStateMachine, SmartHeartBeatMeta smartHeartBeatMeta, Handler handler) {
        this.reactListener = heartBeatReactListener;
        this.machine = smartHeartBeatStateMachine;
        this.meta = smartHeartBeatMeta;
        this.mHandler = handler;
    }
}
