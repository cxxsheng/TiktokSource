package com.bytedance.minigame.merge.appbase.api.impl;

import com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService;
import com.bytedance.minigame.merge.appbase.api.OpenApi;

/* loaded from: classes35.dex */
public class BdpOpenApiUrlServiceImpl implements BdpOpenApiUrlService {
    @Override // com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService
    public String getShortcutGuideUrlCN() {
        OpenApi.getInst();
        return "https://tmaportal.snssdk.com/jssdk/h5/add_to_desktop_learn_more/";
    }

    @Override // com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService
    public String getsShortcutGuideUrlI18n() {
        OpenApi.getInst();
        return "https://tmaportal.snssdk.com/jssdk/h5/add_to_desktop_learn_more/";
    }

    @Override // com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService
    public String getCurrentDomain() {
        return OpenApi.getInst().getCurrentDomain();
    }

    @Override // com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService
    public String getLoginUrl() {
        return OpenApi.getInst().getLOGIN_URL();
    }

    @Override // com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService
    public String getMicroApkUrl() {
        return OpenApi.getInst().getMicroApkUrl();
    }

    @Override // com.bytedance.minigame.merge.appbase.api.BdpOpenApiUrlService
    public String getRecentUrl() {
        return OpenApi.getInst().getRECENT_URL();
    }
}
