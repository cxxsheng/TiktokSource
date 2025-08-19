package com.tt.miniapp.event;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ApiInvokeInfoService extends ContextService<BdpAppContext> {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        ApiInvokeDurMetric.INSTANCE.clearApiInvokeInfo(getAppContext());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiInvokeInfoService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
