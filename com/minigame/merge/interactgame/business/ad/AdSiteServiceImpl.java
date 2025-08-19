package com.minigame.merge.interactgame.business.ad;

import com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdTrackUrlsHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AdSiteServiceImpl extends AdSiteService {
    @Override // com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService
    public AdTrackUrlsHandler createAdTrackUrlsHandler() {
        return null;
    }

    @Override // com.bytedance.bdp.appbase.adsite.contextservice.AdSiteService
    public void onOpenAdLandPageLinks() {
        ((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSiteServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
