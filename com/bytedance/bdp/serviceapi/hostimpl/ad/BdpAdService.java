package com.bytedance.bdp.serviceapi.hostimpl.ad;

import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes35.dex */
public interface BdpAdService extends IBdpService {
    AdSiteDxppManager createAdSiteDxppManager();

    AdSiteOpenHandler createAdSiteOpenHandler();

    AdTrackUrlsHandler createAdTrackUrlsHandler();
}
