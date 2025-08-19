package com.bytedance.bdp.appbase.api;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class OpenApi {
    public static volatile OpenApi LIZIZ;
    public final String LIZ = "https://developer.toutiao.com";

    public static OpenApi getInst() {
        if (LIZIZ == null) {
            synchronized (OpenApi.class) {
                if (LIZIZ == null) {
                    LIZIZ = new OpenApi();
                }
            }
        }
        return LIZIZ;
    }

    public String getOpenIdUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("/api/apps/user/openid");
        return StringBuilderCache.release(sb);
    }
}
