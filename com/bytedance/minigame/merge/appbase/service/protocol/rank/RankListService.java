package com.bytedance.minigame.merge.appbase.service.protocol.rank;

import X.C1C2J;
import X.C1C2K;
import X.C1C2L;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class RankListService extends ContextService<BdpAppContext> {
    public abstract void rankListGetData(C1C2J c1c2j, RankListDataCallback rankListDataCallback);

    public abstract void rankListGetList(C1C2L c1c2l, RankListDataCallback rankListDataCallback);

    public abstract void setRankData(C1C2K c1c2k, RankListDataCallback rankListDataCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RankListService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
