package com.bytedance.minigame.merge.appbase.service.protocol.gameclub;

import X.C479010Ijg;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class GameClubService extends ContextService<BdpAppContext> {
    public abstract Chain<NetResult<C479010Ijg>> getGameClubData();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameClubService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
