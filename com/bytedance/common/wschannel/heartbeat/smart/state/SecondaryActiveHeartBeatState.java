package com.bytedance.common.wschannel.heartbeat.smart.state;

import android.os.Handler;
import com.bytedance.common.wschannel.heartbeat.HeartBeatReactListener;
import com.bytedance.common.wschannel.heartbeat.model.AppState;
import com.bytedance.common.wschannel.heartbeat.smart.SmartHeartBeatMeta;
import com.bytedance.common.wschannel.heartbeat.smart.SmartHeartBeatStateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Response;

/* loaded from: classes49.dex */
public class SecondaryActiveHeartBeatState implements ISmartHeartBeatState {
    public AppState currentAppState;
    public final Handler mHandler;
    public SmartHeartBeatStateMachine machine;
    public SmartHeartBeatMeta meta;
    public HeartBeatReactListener reactListener;
    public int totalSuccessCount;
    public AtomicBoolean mWaitingForPong = new AtomicBoolean(false);
    public Runnable mTimeoutCheckRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.smart.state.SecondaryActiveHeartBeatState.1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            if (SecondaryActiveHeartBeatState.this.mWaitingForPong.getAndSet(false)) {
                SecondaryActiveHeartBeatState.this.disConnect();
                SecondaryActiveHeartBeatState secondaryActiveHeartBeatState = SecondaryActiveHeartBeatState.this;
                HeartBeatReactListener heartBeatReactListener = secondaryActiveHeartBeatState.reactListener;
                if (heartBeatReactListener != null) {
                    secondaryActiveHeartBeatState.totalSuccessCount = 0;
                    heartBeatReactListener.onHeartBeatTimeout();
                }
            }
        }
    };
    public Runnable mSendHeartBeatRunnable = new Runnable() { // from class: com.bytedance.common.wschannel.heartbeat.smart.state.SecondaryActiveHeartBeatState.2
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            SecondaryActiveHeartBeatState secondaryActiveHeartBeatState = SecondaryActiveHeartBeatState.this;
            if (secondaryActiveHeartBeatState.reactListener != null) {
                secondaryActiveHeartBeatState.schedule();
                SecondaryActiveHeartBeatState.this.reactListener.onSendPing();
            }
        }
    };

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onPingSendSuccess() {
        waitingForPong();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.smart.state.ISmartHeartBeatState
    public StateType provideType() {
        return StateType.SECONDARY_ACTIVE;
    }

    @Override // com.bytedance.common.wschannel.heartbeat.smart.state.ISmartHeartBeatState
    public void onEnterThisState() {
        this.totalSuccessCount = 0;
        schedule();
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onDisconnected() {
        disConnect();
        this.machine.onIdleState();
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
        this.meta.setCurrentPingInterval(minPingInterval);
        QmiHandler.removeCallbacks2(this.mHandler, this.mSendHeartBeatRunnable);
        this.mHandler.postDelayed(this.mSendHeartBeatRunnable, minPingInterval);
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onReceivePong() {
        this.mWaitingForPong.set(false);
        QmiHandler.removeCallbacks2(this.mHandler, this.mTimeoutCheckRunnable);
        int i = this.totalSuccessCount + 1;
        this.totalSuccessCount = i;
        if (i >= this.meta.getNetStableTestCount()) {
            AppState appState = this.currentAppState;
            if (appState == AppState.STATE_BACKGROUND) {
                if (this.meta.getPreviousState() == StateType.STABLE) {
                    this.machine.onStableState();
                } else {
                    this.machine.onPlumbState();
                }
            } else if (appState == AppState.STATE_FOREGROUND) {
                this.machine.onActiveState();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error app state: ");
                sb.append(this.currentAppState);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            disConnect();
        }
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onAppStateUpdate(AppState appState) {
        this.currentAppState = appState;
    }

    @Override // com.bytedance.common.wschannel.heartbeat.IHeartBeatPolicy
    public void onConnected(Response response) {
        this.totalSuccessCount = 0;
        schedule();
    }

    public SecondaryActiveHeartBeatState(HeartBeatReactListener heartBeatReactListener, SmartHeartBeatStateMachine smartHeartBeatStateMachine, SmartHeartBeatMeta smartHeartBeatMeta, Handler handler) {
        this.reactListener = heartBeatReactListener;
        this.machine = smartHeartBeatStateMachine;
        this.meta = smartHeartBeatMeta;
        this.mHandler = handler;
    }
}
