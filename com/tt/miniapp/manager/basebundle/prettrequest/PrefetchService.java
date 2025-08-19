package com.tt.miniapp.manager.basebundle.prettrequest;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PrefetchService extends ContextService<BdpAppContext> {
    public boolean isPrefetched;

    public final boolean isPrefetched() {
        return this.isPrefetched;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null) {
            PrefetchCache.runtime.removePrefetchResponse(appId);
        }
        this.isPrefetched = false;
    }

    public final void setPrefetched(boolean z) {
        this.isPrefetched = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrefetchService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
