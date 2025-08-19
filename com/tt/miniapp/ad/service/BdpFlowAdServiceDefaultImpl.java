package com.tt.miniapp.ad.service;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.ad.callback.BdpGetFlowAdResult;
import com.tt.miniapp.ad.callback.BdpPreloadFlowAdResult;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BdpFlowAdServiceDefaultImpl implements BdpFlowAdService {
    @Override // com.tt.miniapp.ad.service.BdpFlowAdService
    public void getFlowAd(BdpAppContext appContext, String adUnitId, Map<String, String> mpParams, String from, BdpGetFlowAdResult listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(mpParams, "mpParams");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onFail(4, "not implemented");
    }

    @Override // com.tt.miniapp.ad.service.BdpFlowAdService
    public void preloadFlowAd(BdpAppContext appContext, String adUnitId, Map<String, String> mpParams, boolean z, String from, BdpPreloadFlowAdResult listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(mpParams, "mpParams");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.onResult(false, 4, "not implemented");
    }
}
