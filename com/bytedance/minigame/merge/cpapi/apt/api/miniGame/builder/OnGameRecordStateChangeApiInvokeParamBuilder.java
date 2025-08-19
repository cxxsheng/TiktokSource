package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

/* loaded from: classes30.dex */
public final class OnGameRecordStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnGameRecordStateChangeApiInvokeParamBuilder create() {
        return new OnGameRecordStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnGameRecordStateChangeApiInvokeParamBuilder height(Float f) {
        this.params.put("height", f);
        return this;
    }

    public OnGameRecordStateChangeApiInvokeParamBuilder reason(String str) {
        this.params.put(MiPushCommandMessage.KEY_REASON, str);
        return this;
    }

    public OnGameRecordStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }

    public OnGameRecordStateChangeApiInvokeParamBuilder videoPath(String str) {
        this.params.put("videoPath", str);
        return this;
    }

    public OnGameRecordStateChangeApiInvokeParamBuilder width(Float f) {
        this.params.put("width", f);
        return this;
    }
}
