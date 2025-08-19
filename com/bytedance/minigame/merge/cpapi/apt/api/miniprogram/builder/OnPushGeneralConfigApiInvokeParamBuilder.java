package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class OnPushGeneralConfigApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnPushGeneralConfigApiInvokeParamBuilder create() {
        return new OnPushGeneralConfigApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnPushGeneralConfigApiInvokeParamBuilder blockList(JSONArray jSONArray) {
        this.params.put("blockList", jSONArray);
        return this;
    }
}
