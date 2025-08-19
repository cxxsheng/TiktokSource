package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OnGameBannerStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnGameBannerStateChangeApiInvokeParamBuilder create() {
        return new OnGameBannerStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnGameBannerStateChangeApiInvokeParamBuilder bannerId(Integer num) {
        this.params.put("bannerId", num);
        return this;
    }

    public OnGameBannerStateChangeApiInvokeParamBuilder data(JSONObject jSONObject) {
        this.params.put("data", jSONObject);
        return this;
    }

    public OnGameBannerStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }
}
