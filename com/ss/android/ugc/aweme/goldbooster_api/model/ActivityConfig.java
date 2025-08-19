package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes.dex */
public final class ActivityConfig {

    @SerializedName("proxy_config")
    public final List<ProxyConfig> proxyConfig;

    @SerializedName("tab_config")
    public final List<TabConfig> tabConfigs;

    public final List<ProxyConfig> getProxyConfig() {
        return this.proxyConfig;
    }

    public final List<TabConfig> getTabConfigs() {
        return this.tabConfigs;
    }

    public ActivityConfig() {
        this(null, null);
    }

    public ActivityConfig(List<TabConfig> list, List<ProxyConfig> list2) {
        this.tabConfigs = list;
        this.proxyConfig = list2;
    }
}
