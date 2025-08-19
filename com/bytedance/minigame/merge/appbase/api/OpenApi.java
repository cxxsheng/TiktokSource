package com.bytedance.minigame.merge.appbase.api;

/* loaded from: classes35.dex */
public class OpenApi {
    public static volatile OpenApi sInst;
    public String mCurrentBaseUrl = "https://developer.toutiao.com";

    public String getLOGIN_URL() {
        return "https://minigame.zijieapi.com/mgplatform/api/apps/v2/login?appid=";
    }

    public String getMicroApkUrl() {
        return "https://minigame.zijieapi.com/mgplatform/api/apps/desktop_app/get_desktop_app";
    }

    public String getOpenIdUrl() {
        return "https://minigame.zijieapi.com/mgplatform/api/apps/user/openid";
    }

    public String getRECENT_URL() {
        return "https://minigame.zijieapi.com/mgplatform/api/apps/history";
    }

    public String getCurrentDomain() {
        return this.mCurrentBaseUrl;
    }

    public static OpenApi getInst() {
        if (sInst == null) {
            synchronized (OpenApi.class) {
                if (sInst == null) {
                    sInst = new OpenApi();
                }
            }
        }
        return sInst;
    }
}
