package com.minigame.merge.miniapp.business.gameclub;

import X.C479010Ijg;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.appbase.service.protocol.gameclub.GameClubService;
import com.minigame.merge.miniapp.gameclub.GameClubRequester;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GameClubServiceImpl extends GameClubService {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.gameclub.GameClubService
    public Chain<NetResult<C479010Ijg>> getGameClubData() {
        return new GameClubRequester(getAppContext()).LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameClubServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
