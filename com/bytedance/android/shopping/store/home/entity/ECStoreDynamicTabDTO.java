package com.bytedance.android.shopping.store.home.entity;

import X.C598140NRh;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECStoreDynamicTabDTO implements Serializable {
    public static final C598140NRh Companion = new C598140NRh();

    @SerializedName("bundle_url")
    public String bundleUrl;

    @SerializedName("config")
    public ECStoreDynamicTabConfig config;

    @SerializedName("tab_data")
    public ECStoreDynamicTabData data;

    @SerializedName("log_extra")
    public Map<String, String> logExtra;

    @SerializedName("tmp_id")
    public String tmpId;

    public final String getBundleUrl() {
        return this.bundleUrl;
    }

    public final ECStoreDynamicTabConfig getConfig() {
        return this.config;
    }

    public final ECStoreDynamicTabData getData() {
        return this.data;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final String getTmpId() {
        return this.tmpId;
    }

    public final void setBundleUrl(String str) {
        this.bundleUrl = str;
    }

    public final void setConfig(ECStoreDynamicTabConfig eCStoreDynamicTabConfig) {
        this.config = eCStoreDynamicTabConfig;
    }

    public final void setData(ECStoreDynamicTabData eCStoreDynamicTabData) {
        this.data = eCStoreDynamicTabData;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }

    public final void setTmpId(String str) {
        this.tmpId = str;
    }
}
