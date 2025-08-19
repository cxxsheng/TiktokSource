package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes4.dex */
public final class OnBgAudioStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnBgAudioStateChangeApiInvokeParamBuilder create() {
        return new OnBgAudioStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnBgAudioStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }
}
