package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OnGameLiveStateChangedApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnGameLiveStateChangedApiInvokeParamBuilder create() {
        return new OnGameLiveStateChangedApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnGameLiveStateChangedApiInvokeParamBuilder data(JSONObject jSONObject) {
        this.params.put("data", jSONObject);
        return this;
    }

    public OnGameLiveStateChangedApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }
}
