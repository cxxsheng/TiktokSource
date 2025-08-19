package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* loaded from: classes30.dex */
public final class OnRecorderStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnRecorderStateChangeApiInvokeParamBuilder create() {
        return new OnRecorderStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnRecorderStateChangeApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public OnRecorderStateChangeApiInvokeParamBuilder frameBuffer(String str) {
        this.params.put("frameBuffer", str);
        return this;
    }

    public OnRecorderStateChangeApiInvokeParamBuilder isLastFrame(Boolean bool) {
        this.params.put("isLastFrame", bool);
        return this;
    }

    public OnRecorderStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }

    public OnRecorderStateChangeApiInvokeParamBuilder tempFilePath(String str) {
        this.params.put("tempFilePath", str);
        return this;
    }
}
