package com.bytedance.minigame.merge.appbase.service.protocol.ui;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class PullDownRefreshService extends ContextService<BdpAppContext> {
    public abstract void startPullDownRefresh(ResultCallback resultCallback);

    public abstract void stopPullDownRefresh(ResultCallback resultCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullDownRefreshService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
