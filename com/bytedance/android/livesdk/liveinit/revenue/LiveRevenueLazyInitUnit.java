package com.bytedance.android.livesdk.liveinit.revenue;

import X.C21083217Vr;
import com.bytedance.android.live.layer.livelink.LiveRevLinkLayerService;
import com.bytedance.android.live.revenue.RevenueInitializer;
import com.bytedance.android.live.revlink.impl.RevLinkService;
import com.bytedance.android.livesdk.init.AbsLiveInitUnit;
import com.bytedance.android.livesdk.init.InitThread;
import com.bytedance.android.livesdk.init.LiveInitPoint;
import com.bytedance.android.livesdk.init.LiveInitUnitKey;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;

/* loaded from: classes39.dex */
public final class LiveRevenueLazyInitUnit extends AbsLiveInitUnit {
    public static final LiveRevenueLazyInitUnit INSTANCE = new LiveRevenueLazyInitUnit();
    public static final C21083217Vr serviceInitializer = new C21083217Vr();

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitUnitKey getUnitKey() {
        return LiveInitUnitKey.LiveRevenueLazyInitUnit;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public LiveInitPoint initPoint() {
        return LiveInitPoint.ENTER_ROOM;
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public long postDelayTime() {
        LiveInitAssistant.INSTANCE.getClass();
        return LiveInitAssistant.LJII.LIZLLL.LIZJ();
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public void initialize() {
        RevenueInitializer.INSTANCE.ensureInitialized();
        serviceInitializer.LIZJ();
        new RevLinkService();
        new LiveRevLinkLayerService();
    }

    @Override // com.bytedance.android.livesdk.init.AbsLiveInitUnit
    public InitThread lazyInitThread() {
        LiveInitAssistant.INSTANCE.getClass();
        return getInitThreadWithConfig(LiveInitAssistant.LJII.LIZJ.LJFF());
    }
}
