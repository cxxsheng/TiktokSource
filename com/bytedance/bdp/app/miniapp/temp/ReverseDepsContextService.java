package com.bytedance.bdp.app.miniapp.temp;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class ReverseDepsContextService extends ContextService<BdpAppContext> {
    public void collectEndOfNotReady(String routeId, String appId, String subReason) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(subReason, "subReason");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReverseDepsContextService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
