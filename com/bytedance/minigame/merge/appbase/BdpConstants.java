package com.bytedance.minigame.merge.appbase;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;

/* loaded from: classes4.dex */
public class BdpConstants {

    public static class OpenApi {
        public static volatile OpenApi sInst;
        public String mCurrentBaseUrl;

        public String getOpenIdUrl() {
            return "https://i.snssdk.com/mgplatform/api/apps/user/openid";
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

        public OpenApi() {
            this.mCurrentBaseUrl = "https://developer.toutiao.com";
            String strReplaceOpenApiDomain = ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).replaceOpenApiDomain();
            this.mCurrentBaseUrl = "https://developer.toutiao.com";
            if (!TextUtils.isEmpty(strReplaceOpenApiDomain)) {
                this.mCurrentBaseUrl = strReplaceOpenApiDomain;
            }
        }
    }
}
