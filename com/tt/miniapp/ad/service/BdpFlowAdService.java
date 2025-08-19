package com.tt.miniapp.ad.service;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.tt.miniapp.ad.callback.BdpGetFlowAdResult;
import com.tt.miniapp.ad.callback.BdpPreloadFlowAdResult;
import java.util.Map;

/* loaded from: classes40.dex */
public interface BdpFlowAdService extends IBdpService {
    void getFlowAd(BdpAppContext bdpAppContext, String str, Map<String, String> map, String str2, BdpGetFlowAdResult bdpGetFlowAdResult);

    void preloadFlowAd(BdpAppContext bdpAppContext, String str, Map<String, String> map, boolean z, String str2, BdpPreloadFlowAdResult bdpPreloadFlowAdResult);
}
