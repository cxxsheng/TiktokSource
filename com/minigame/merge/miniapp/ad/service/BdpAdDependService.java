package com.minigame.merge.miniapp.ad.service;

import X.C0J9P;
import X.C1CDR;
import X.C1CDZ;
import android.os.Bundle;
import com.byted.mgl.merge.service.api.ad.AdTrackUrlsHandler;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.minigame.merge.miniapp.ad.model.AdType;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpAdDependService extends IBdpService {
    AdTrackUrlsHandler createAdTrackUrlsHandler();

    C1CDZ createGameAdManager(C1CDR c1cdr);

    Bundle getAdConfig();

    C0J9P getIECLandingPageExecutor();

    List<String> getWebViewRouteHosts();

    void initAdDepend();

    boolean isSupportAd(BdpAppContext bdpAppContext, AdType adType);

    void onAdHostEvent(String str, String str2, long j, long j2, JSONObject jSONObject);
}
