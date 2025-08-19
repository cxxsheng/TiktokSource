package com.tt.miniapphost.ad.flow.host;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.ad.callback.BdpGetFlowAdResult;
import com.tt.miniapp.ad.callback.BdpPreloadFlowAdResult;
import com.tt.miniapp.ad.model.AbsFlowAdResult;
import com.tt.miniapp.ad.service.BdpFlowAdService;
import com.tt.miniapphost.ad.flow.domain.model.FlowAdResult;
import com.tt.miniapphost.ad.flow.domain.model.OnFlowAdPreloadResult;
import com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class BdpFlowAdServiceImpl implements BdpFlowAdService {
    @Override // com.tt.miniapp.ad.service.BdpFlowAdService
    public void getFlowAd(BdpAppContext appContext, String adUnitId, Map<String, String> mpParams, String from, final BdpGetFlowAdResult listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(mpParams, "mpParams");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((FlowAdService) appContext.getService(FlowAdService.class)).getAd(appContext.getCurrentActivity(), adUnitId, mpParams, from, new OnFlowAdResult() { // from class: com.tt.miniapphost.ad.flow.host.BdpFlowAdServiceImpl.getFlowAd.1
            @Override // com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult
            public void onSuccess(FlowAdResult res) {
                Intrinsics.checkNotNullParameter(res, "res");
                listener.onSuccess(res);
            }

            @Override // com.bytedance.android.ad.rewarded.api.OnJsEventListener
            public void onEvent(String event, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(event, "event");
                listener.onEvent(event, jSONObject);
            }

            @Override // com.tt.miniapphost.ad.flow.domain.model.OnFlowAdResult
            public void onFail(AbsFlowAdResult.Source source, Integer num, String str) {
                Intrinsics.checkNotNullParameter(source, "source");
                listener.onFail(num, str);
            }
        });
    }

    @Override // com.tt.miniapp.ad.service.BdpFlowAdService
    public void preloadFlowAd(BdpAppContext appContext, String adUnitId, Map<String, String> mpParams, boolean z, String from, final BdpPreloadFlowAdResult listener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(mpParams, "mpParams");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((FlowAdService) appContext.getService(FlowAdService.class)).preloadAd(adUnitId, mpParams, z, from, new OnFlowAdPreloadResult() { // from class: com.tt.miniapphost.ad.flow.host.BdpFlowAdServiceImpl.preloadFlowAd.1
            @Override // com.tt.miniapphost.ad.flow.domain.model.OnFlowAdPreloadResult
            public void onResult(boolean z2, Integer num, String str) {
                listener.onResult(z2, num, str);
            }
        });
    }
}
