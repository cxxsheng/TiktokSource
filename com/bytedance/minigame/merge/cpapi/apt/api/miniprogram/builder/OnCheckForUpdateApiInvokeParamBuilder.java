package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnCheckForUpdateApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnCheckForUpdateApiInvokeParamBuilder create() {
        return new OnCheckForUpdateApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnCheckForUpdateApiInvokeParamBuilder hasUpdate(Boolean bool) {
        this.params.put("hasUpdate", bool);
        return this;
    }
}
