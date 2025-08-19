package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OnRtcEngineStateChangeApiInvokeParamBuilder {
    public SandboxJsonObject params = new SandboxJsonObject();

    public final BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public final OnRtcEngineStateChangeApiInvokeParamBuilder create() {
        return new OnRtcEngineStateChangeApiInvokeParamBuilder();
    }

    public final OnRtcEngineStateChangeApiInvokeParamBuilder data(JSONObject jSONObject) {
        this.params.put("data", jSONObject);
        return this;
    }

    public final OnRtcEngineStateChangeApiInvokeParamBuilder type(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.params.put("type", type);
        return this;
    }
}
