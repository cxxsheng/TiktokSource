package com.bytedance.minigame.merge.app.miniapp.bdpservice.liveplayer;

import android.content.Context;
import com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService;
import com.byted.mgl.merge.service.api.liveplayer.IGameLivePlayerDns;
import com.byted.mgl.merge.service.api.liveplayer.IGameTTLivePlayer;

/* loaded from: classes30.dex */
public class BdpLivePlayerServiceImpl implements BdpGameLivePlayerService {
    @Override // com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService
    public IGameTTLivePlayer createLivePlayer(Context context) {
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService
    public IGameLivePlayerDns getLivePlayerDnsOptimizer(Context context) {
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.liveplayer.BdpGameLivePlayerService
    public boolean isSupportNativeLivePlayer() {
        return false;
    }
}
