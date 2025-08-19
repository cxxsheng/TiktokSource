package com.bytedance.android.livesdkapi;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.player.newstrategy.PlayerStrategyService")
/* loaded from: classes16.dex */
public interface IPlayerStrategyService extends IService {
    boolean haveInit();

    void start();
}
