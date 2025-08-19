package com.minigame.merge.miniapp.game.depend;

import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes3.dex */
public interface BdpMiniGameDependService extends IBdpService {
    boolean enableHostStackHotLaunch();

    boolean getAlwaysShowGameCenterGuideTip();

    boolean getForceAddShortcut();

    boolean getSkipRealNameAuth();

    boolean useIntegrateActivityProxy();
}
