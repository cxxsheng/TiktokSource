package com.bytedance.common.wschannel.heartbeat.smart;

import android.os.Handler;
import com.bytedance.common.wschannel.heartbeat.HeartBeatReactListener;
import com.bytedance.common.wschannel.heartbeat.smart.state.ActiveHeartBeatState;
import com.bytedance.common.wschannel.heartbeat.smart.state.ISmartHeartBeatState;
import com.bytedance.common.wschannel.heartbeat.smart.state.IdleHeartBeatState;
import com.bytedance.common.wschannel.heartbeat.smart.state.PlumbHeartBeatState;
import com.bytedance.common.wschannel.heartbeat.smart.state.SecondaryActiveHeartBeatState;
import com.bytedance.common.wschannel.heartbeat.smart.state.StableHeartBeatState;

/* loaded from: classes49.dex */
public class SmartHeartBeatStateMachine {
    public ISmartHeartBeatState activeState;
    public ISmartHeartBeatState idleState;
    public ISmartHeartBeatState plumbState;
    public SmartHeartBeatPolicy policy;
    public ISmartHeartBeatState secondaryActiveState;
    public ISmartHeartBeatState stableState;

    public void onActiveState() {
        this.policy.setState(this.activeState);
    }

    public void onIdleState() {
        this.policy.setState(this.idleState);
    }

    public void onPlumbState() {
        this.policy.setState(this.plumbState);
    }

    public void onSecondaryActiveState() {
        this.policy.setState(this.secondaryActiveState);
    }

    public void onStableState() {
        this.policy.setState(this.stableState);
    }

    public void init(HeartBeatReactListener heartBeatReactListener, SmartHeartBeatPolicy smartHeartBeatPolicy, SmartHeartBeatMeta smartHeartBeatMeta, Handler handler) {
        this.policy = smartHeartBeatPolicy;
        this.activeState = new ActiveHeartBeatState(heartBeatReactListener, this, smartHeartBeatMeta, handler);
        this.secondaryActiveState = new SecondaryActiveHeartBeatState(heartBeatReactListener, this, smartHeartBeatMeta, handler);
        this.plumbState = new PlumbHeartBeatState(heartBeatReactListener, this, smartHeartBeatMeta, handler);
        this.stableState = new StableHeartBeatState(heartBeatReactListener, this, smartHeartBeatMeta, handler);
        this.idleState = new IdleHeartBeatState(this);
        onIdleState();
    }
}
