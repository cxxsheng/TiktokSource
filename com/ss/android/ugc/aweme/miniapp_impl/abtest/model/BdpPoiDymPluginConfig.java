package com.ss.android.ugc.aweme.miniapp_impl.abtest.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpPoiDymPluginConfig {

    @SerializedName("app_config")
    public BdpPoiDymPluginAppConfig appConfig;

    @SerializedName("app_ids")
    public List<String> appIds = new ArrayList();

    public final BdpPoiDymPluginAppConfig getAppConfig() {
        return this.appConfig;
    }

    public final List<String> getAppIds() {
        return this.appIds;
    }

    public final void setAppConfig(BdpPoiDymPluginAppConfig bdpPoiDymPluginAppConfig) {
        this.appConfig = bdpPoiDymPluginAppConfig;
    }

    public final void setAppIds(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.appIds = list;
    }
}
