package com.bytedance.minigame.merge.app.miniapp.temp;

import com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameReverseDepsContextServiceImpl extends ReverseDepsContextService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameReverseDepsContextServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService
    public void collectEndOfNotReady(String routeId, String appId, String subReason) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(subReason, "subReason");
        ((GameTimeline) getAppContext().getService(GameTimeline.class)).collectEndOfNotReady(routeId, appId, subReason);
    }
}
