package com.bytedance.bdp.app.miniapp.temp;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppReverseDepsContextServiceImpl extends ReverseDepsContextService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppReverseDepsContextServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService
    public void collectEndOfNotReady(String routeId, String appId, String subReason) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(subReason, "subReason");
        ((PageTimeline) getAppContext().getService(PageTimeline.class)).collectEndOfNotReady(routeId, appId, subReason);
    }
}
