package com.tt.miniapp.game;

import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpAppXMiniGameViewServiceImpl implements IBdpAppXMiniGameViewService {
    @Override // com.tt.miniapp.game.IBdpAppXMiniGameViewService
    public LaunchInfo getMiniAppXLaunchInfo() {
        return MiniAppLaunchInfoPool.getMiniAppAppXLaunchInfo()[0];
    }

    @Override // com.tt.miniapp.game.IBdpAppXMiniGameViewService
    public LaunchInfo getMiniAppBindLaunchInfo(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return MiniAppLaunchInfoPool.getBindLaunchInfo(appId);
    }
}
