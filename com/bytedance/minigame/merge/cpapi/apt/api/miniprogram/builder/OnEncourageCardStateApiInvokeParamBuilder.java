package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnEncourageCardStateApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnEncourageCardStateApiInvokeParamBuilder create() {
        return new OnEncourageCardStateApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnEncourageCardStateApiInvokeParamBuilder followCount(Integer num) {
        this.params.put("followCount", num);
        return this;
    }

    public OnEncourageCardStateApiInvokeParamBuilder followState(Integer num) {
        this.params.put("followState", num);
        return this;
    }
}
