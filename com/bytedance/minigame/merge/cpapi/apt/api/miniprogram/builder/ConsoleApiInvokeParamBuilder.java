package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class ConsoleApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static ConsoleApiInvokeParamBuilder create() {
        return new ConsoleApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public ConsoleApiInvokeParamBuilder logs(JSONArray jSONArray) {
        this.params.put("logs", jSONArray);
        return this;
    }
}
