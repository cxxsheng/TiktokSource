package com.bytedance.bdp.cpapi.apt.api.miniappBasic.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OnBannerAdStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject LIZ = new SandboxJsonObject();

    public static OnBannerAdStateChangeApiInvokeParamBuilder create() {
        return new OnBannerAdStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.LIZ);
    }

    public OnBannerAdStateChangeApiInvokeParamBuilder adUnitId(String str) {
        this.LIZ.put("adUnitId", str);
        return this;
    }

    public OnBannerAdStateChangeApiInvokeParamBuilder data(JSONObject jSONObject) {
        this.LIZ.put("data", jSONObject);
        return this;
    }

    public OnBannerAdStateChangeApiInvokeParamBuilder state(String str) {
        this.LIZ.put("state", str);
        return this;
    }
}
