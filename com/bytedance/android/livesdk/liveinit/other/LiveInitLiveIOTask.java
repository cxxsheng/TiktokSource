package com.bytedance.android.livesdk.liveinit.other;

import X.InterfaceC442770HHs;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.InitThread;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;

/* loaded from: classes39.dex */
public final class LiveInitLiveIOTask extends AbsLiveInitUnit {
    public static final LiveInitLiveIOTask INSTANCE = new LiveInitLiveIOTask();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveInitLiveIOTask;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.ENTER_ROOM;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public long postDelayTime() {
        LiveInitAssistant.INSTANCE.getClass();
        return LiveInitAssistant.LJII.LIZLLL.LIZ();
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        InterfaceC442770HHs interfaceC442770HHsDnsOptimizer = LivePlayer.playerService().dnsOptimizer();
        if (interfaceC442770HHsDnsOptimizer != null) {
            interfaceC442770HHsDnsOptimizer.sync();
            interfaceC442770HHsDnsOptimizer.LIZJ();
        }
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public InitThread lazyInitThread() {
        LiveInitAssistant.INSTANCE.getClass();
        return getInitThreadWithConfig(LiveInitAssistant.LJII.LIZJ.LIZLLL());
    }
}
