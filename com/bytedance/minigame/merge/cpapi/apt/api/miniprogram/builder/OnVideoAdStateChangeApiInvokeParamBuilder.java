package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OnVideoAdStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnVideoAdStateChangeApiInvokeParamBuilder create() {
        return new OnVideoAdStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnVideoAdStateChangeApiInvokeParamBuilder adUnitId(String str) {
        this.params.put("adUnitId", str);
        return this;
    }

    public OnVideoAdStateChangeApiInvokeParamBuilder data(JSONObject jSONObject) {
        this.params.put("data", jSONObject);
        return this;
    }

    public OnVideoAdStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }
}
