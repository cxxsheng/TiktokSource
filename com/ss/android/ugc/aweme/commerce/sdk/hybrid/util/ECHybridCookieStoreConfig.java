package com.ss.android.ugc.aweme.commerce.sdk.hybrid.util;

import X.C589700Mxp;
import X.C617310O3a;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridCookieStoreConfig implements Serializable {
    public static final C617310O3a Companion = new Object() { // from class: X.0O3a
    };
    public static final ECHybridCookieStoreConfig DEFAULT;

    @SerializedName("api_key_to_url_map")
    public Map<String, String> apiKeyToUrlMap;

    @SerializedName("default_provide_cookie_url")
    public String defaultProvideCookieUrl;

    @SerializedName("urls")
    public List<String> urls;

    public final Map<String, String> getApiKeyToUrlMap() {
        return this.apiKeyToUrlMap;
    }

    public final String getDefaultProvideCookieUrl() {
        return this.defaultProvideCookieUrl;
    }

    public final List<String> getUrls() {
        return this.urls;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0O3a] */
    static {
        ECHybridCookieStoreConfig eCHybridCookieStoreConfig = new ECHybridCookieStoreConfig();
        eCHybridCookieStoreConfig.urls = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://.ecombdapi.com/", "https://.snssdk.com/"});
        eCHybridCookieStoreConfig.apiKeyToUrlMap = null;
        eCHybridCookieStoreConfig.defaultProvideCookieUrl = "https://.ecombdapi.com/";
        DEFAULT = eCHybridCookieStoreConfig;
    }

    public final void setApiKeyToUrlMap(Map<String, String> map) {
        this.apiKeyToUrlMap = map;
    }

    public final void setDefaultProvideCookieUrl(String str) {
        this.defaultProvideCookieUrl = str;
    }

    public final void setUrls(List<String> list) {
        this.urls = list;
    }

    public final String getProvideCookieUrl(String apiKey) {
        String str;
        String strLJIIJJI;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Map<String, String> map = this.apiKeyToUrlMap;
        if (map == null || (str = map.get(apiKey)) == null || (strLJIIJJI = C589700Mxp.LJIIJJI(str)) == null) {
            String str2 = this.defaultProvideCookieUrl;
            if (str2 != null) {
                return C589700Mxp.LJIIJJI(str2);
            }
            return null;
        }
        return strLJIIJJI;
    }
}
