package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnClickInteractiveButtonApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnClickInteractiveButtonApiInvokeParamBuilder create() {
        return new OnClickInteractiveButtonApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnClickInteractiveButtonApiInvokeParamBuilder buttonId(Integer num) {
        this.params.put("buttonId", num);
        return this;
    }
}
