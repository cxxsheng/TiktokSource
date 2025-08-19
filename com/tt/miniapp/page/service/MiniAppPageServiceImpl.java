package com.tt.miniapp.page.service;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.page.MiniAppPageService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;

/* loaded from: classes43.dex */
public final class MiniAppPageServiceImpl implements MiniAppPageService {
    @Override // com.bytedance.bdp.serviceapi.defaults.page.MiniAppPageService
    public String pagePath(String str) {
        MiniAppViewService miniAppViewService;
        AppbrandViewWindowRoot viewWindowRoot;
        String currentPagePath;
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (!(appContextByAppId instanceof MiniAppContext) || appContextByAppId == null || (miniAppViewService = (MiniAppViewService) appContextByAppId.getService(MiniAppViewService.class)) == null || (viewWindowRoot = miniAppViewService.getViewWindowRoot()) == null || (currentPagePath = viewWindowRoot.getCurrentPagePath()) == null) {
            return null;
        }
        return currentPagePath;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.page.MiniAppPageService
    public String pageUrl(String str) {
        MiniAppViewService miniAppViewService;
        AppbrandViewWindowRoot viewWindowRoot;
        String currentPageUrl;
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
        if (!(appContextByAppId instanceof MiniAppContext) || appContextByAppId == null || (miniAppViewService = (MiniAppViewService) appContextByAppId.getService(MiniAppViewService.class)) == null || (viewWindowRoot = miniAppViewService.getViewWindowRoot()) == null || (currentPageUrl = viewWindowRoot.getCurrentPageUrl()) == null) {
            return null;
        }
        return currentPageUrl;
    }
}
