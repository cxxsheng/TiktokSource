package com.bytedance.bdp.appbase.api.impl;

import X.C495150JNe;
import com.bytedance.bdp.appbase.api.BdpOpenApiUrlService;
import com.bytedance.bdp.appbase.api.OpenApi;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class BdpOpenApiUrlServiceImpl implements BdpOpenApiUrlService {
    @Override // com.bytedance.bdp.appbase.api.BdpOpenApiUrlService
    public String getCurrentDomain() {
        return OpenApi.getInst().LIZ;
    }

    @Override // com.bytedance.bdp.appbase.api.BdpOpenApiUrlService
    public String getShortcutGuideUrlCN() {
        OpenApi.getInst();
        return "https://tmaportal.snssdk.com/jssdk/h5/add_to_desktop_learn_more/";
    }

    @Override // com.bytedance.bdp.appbase.api.BdpOpenApiUrlService
    public String getsShortcutGuideUrlI18n() {
        OpenApi.getInst();
        return "https://tmaportal.snssdk.com/jssdk/h5/add_to_desktop_learn_more/";
    }

    @Override // com.bytedance.bdp.appbase.api.BdpOpenApiUrlService
    public String getLoginUrl() {
        OpenApi inst = OpenApi.getInst();
        inst.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(inst.LIZ);
        sb.append("/api/apps/v2/login?appid=");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.bdp.appbase.api.BdpOpenApiUrlService
    public String getMicroApkUrl() {
        OpenApi inst = OpenApi.getInst();
        inst.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(inst.LIZ);
        sb.append("/api/apps/desktop_app/get_desktop_app");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.bdp.appbase.api.BdpOpenApiUrlService
    public String getRecentUrl() {
        OpenApi inst = OpenApi.getInst();
        inst.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(inst.LIZ);
        sb.append("/api/apps/history");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.bdp.appbase.api.BdpOpenApiUrlService
    public String getUserLocationUrl() {
        if (C495150JNe.LIZ == null) {
            synchronized (OpenApi.class) {
                if (C495150JNe.LIZ == null) {
                    C495150JNe.LIZ = new C495150JNe();
                }
            }
        }
        C495150JNe.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://developer.toutiao.com");
        sb.append("/api/apps/location/user");
        return StringBuilderCache.release(sb);
    }
}
