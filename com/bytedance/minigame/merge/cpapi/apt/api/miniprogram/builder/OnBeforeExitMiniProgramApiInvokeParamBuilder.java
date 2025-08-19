package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnBeforeExitMiniProgramApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnBeforeExitMiniProgramApiInvokeParamBuilder create() {
        return new OnBeforeExitMiniProgramApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnBeforeExitMiniProgramApiInvokeParamBuilder from(Integer num) {
        this.params.put("from", num);
        return this;
    }

    public OnBeforeExitMiniProgramApiInvokeParamBuilder fromMsg(String str) {
        this.params.put("fromMsg", str);
        return this;
    }
}
