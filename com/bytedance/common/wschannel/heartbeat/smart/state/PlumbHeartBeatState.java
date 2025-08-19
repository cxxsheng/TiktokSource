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
public class PlumbHeartBeatState implements ISmartHeartBeatState {
    public int currentIntervalFailCount;
    public long currentPingInterval;
    public Handler mHandler;
    public SmartHeartBeatStateMachine machine;
    public SmartHeartBeatMeta meta;
    public HeartBeatReactListener reactListener;
    public AtomicBoolean mWaitingForPong = new AtomicBoolean(false);
    public Runnable mTimeoutCheckRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.smart.state.PlumbHeartBeatState.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            if (PlumbHeartBeatState.this.mWaitingForPong.getAndSet(false)) {
                PlumbHeartBeatState.this.disConnect();
                PlumbHeartBeatState plumbHeartBeatState = PlumbHeartBeatState.this;
                int i = plumbHeartBeatState.currentIntervalFailCount + 1;
                plumbHeartBeatState.currentIntervalFailCount = i;
                if (i >= plumbHeartBeatState.meta.getMaxPingFailCount()) {
                    PlumbHeartBeatState plumbHeartBeatState2 = PlumbHeartBeatState.this;
                    plumbHeartBeatState2.meta.setPlumbPingInterval(plumbHeartBeatState2.currentPingInterval);
                    PlumbHeartBeatState plumbHeartBeatState3 = PlumbHeartBeatState.this;
                    plumbHeartBeatState3.currentPingInterval = plumbHeartBeatState3.meta.getMinPingInterval() + PlumbHeartBeatState.this.meta.getPingStep();
                    PlumbHeartBeatState.this.machine.onStableState();
                }
                HeartBeatReactListener heartBeatReactListener = PlumbHeartBeatState.this.reactListener;
                if (heartBeatReactListener != null) {
                    heartBeatReactListener.onHeartBeatTimeout();
                }
            }
        }
    };
    public Runnable mSendHeartBeatRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.smart.state.PlumbHeartBeatState.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            HeartBeatReactListener heartBeatReactListener = PlumbHeartBeatState.this.reactListener;
            if (heartBeatReactListener != null) {
                heartBeatReactListener.onSendPing();
            }
        }
    };

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onPingSendSuccess() {
        waitingForPong();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.smart.state.ISmartHeartBeatState
    public StateType provideType() {
        return StateType.PLUMB;
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onDisconnected() {
        disConnect();
        this.machine.onIdleState();
    }

    private void schedule() {
        long j = this.currentPingInterval;
        this.meta.setCurrentPingInterval(j);
        QmiHandler.removeCallbacks2(this.mHandler, this.mSendHeartBeatRunnable);
        this.mHandler.postDelayed(this.mSendHeartBeatRunnable, j);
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

    @Override // com.bytedance.common.wschannel.heartbeat.smart.state.ISmartHeartBeatState
    public void onEnterThisState() {
        this.currentPingInterval = this.meta.getMinPingInterval() + this.meta.getPingStep();
        schedule();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onReceivePong() {
        this.mWaitingForPong.set(false);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        this.currentIntervalFailCount = 0;
        if (this.currentPingInterval <= this.meta.getMaxPingInterval() - this.meta.getPingStep()) {
            this.currentPingInterval += this.meta.getPingStep();
            schedule();
            return;
        }
        this.currentPingInterval = this.meta.getMaxPingInterval();
        SmartHeartBeatMeta smartHeartBeatMeta = this.meta;
        smartHeartBeatMeta.setPlumbPingInterval(smartHeartBeatMeta.getMaxPingInterval());
        disConnect();
        this.machine.onStableState();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onConnected(Response response) {
        schedule();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onAppStateUpdate(AppState appState) {
        if (appState == AppState.STATE_FOREGROUND) {
            disConnect();
            this.currentPingInterval = this.meta.getMinPingInterval() + this.meta.getPingStep();
            this.machine.onActiveState();
        }
    }

    public PlumbHeartBeatState(HeartBeatReactListener heartBeatReactListener, SmartHeartBeatStateMachine smartHeartBeatStateMachine, SmartHeartBeatMeta smartHeartBeatMeta, Handler handler) {
        this.reactListener = heartBeatReactListener;
        this.machine = smartHeartBeatStateMachine;
        this.meta = smartHeartBeatMeta;
        this.mHandler = handler;
        this.currentPingInterval = smartHeartBeatMeta.getMinPingInterval() + smartHeartBeatMeta.getPingStep();
    }
}
