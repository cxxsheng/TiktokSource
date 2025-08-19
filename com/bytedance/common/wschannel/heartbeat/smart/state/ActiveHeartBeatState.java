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
public class ActiveHeartBeatState implements ISmartHeartBeatState {
    public final Handler mHandler;
    public SmartHeartBeatStateMachine machine;
    public SmartHeartBeatMeta meta;
    public HeartBeatReactListener reactListener;
    public AtomicBoolean mWaitingForPong = new AtomicBoolean(false);
    public Runnable mTimeoutCheckRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.smart.state.ActiveHeartBeatState.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            if (ActiveHeartBeatState.this.mWaitingForPong.getAndSet(false)) {
                ActiveHeartBeatState.this.disConnect();
                HeartBeatReactListener heartBeatReactListener = ActiveHeartBeatState.this.reactListener;
                if (heartBeatReactListener != null) {
                    heartBeatReactListener.onHeartBeatTimeout();
                }
            }
        }
    };
    public Runnable mSendHeartBeatRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.smart.state.ActiveHeartBeatState.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            ActiveHeartBeatState activeHeartBeatState = ActiveHeartBeatState.this;
            if (activeHeartBeatState.reactListener != null) {
                activeHeartBeatState.schedule();
                ActiveHeartBeatState.this.reactListener.onSendPing();
            }
        }
    };

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onPingSendSuccess() {
        waitingForPong();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.smart.state.ISmartHeartBeatState
    public StateType provideType() {
        return StateType.ACTIVE;
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onDisconnected() {
        disConnect();
        this.machine.onIdleState();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.smart.state.ISmartHeartBeatState
    public void onEnterThisState() {
        SmartHeartBeatMeta smartHeartBeatMeta = this.meta;
        smartHeartBeatMeta.setCurrentPingInterval(smartHeartBeatMeta.getMinPingInterval());
        schedule();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onReceivePong() {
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
        long minPingInterval = this.meta.getMinPingInterval();
        QmiHandler.removeCallbacks2(this.mHandler, this.mSendHeartBeatRunnable);
        this.mHandler.postDelayed(this.mSendHeartBeatRunnable, minPingInterval);
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onConnected(Response response) {
        schedule();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onAppStateUpdate(AppState appState) {
        if (appState == AppState.STATE_BACKGROUND) {
            this.machine.onSecondaryActiveState();
            disConnect();
        }
    }

    public ActiveHeartBeatState(HeartBeatReactListener heartBeatReactListener, SmartHeartBeatStateMachine smartHeartBeatStateMachine, SmartHeartBeatMeta smartHeartBeatMeta, Handler handler) {
        this.reactListener = heartBeatReactListener;
        this.machine = smartHeartBeatStateMachine;
        this.meta = smartHeartBeatMeta;
        this.mHandler = handler;
    }
}
