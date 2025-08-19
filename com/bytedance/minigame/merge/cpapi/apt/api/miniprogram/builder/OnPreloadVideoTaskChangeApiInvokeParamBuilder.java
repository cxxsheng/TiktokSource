package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* loaded from: classes43.dex */
public final class OnPreloadVideoTaskChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnPreloadVideoTaskChangeApiInvokeParamBuilder create() {
        return new OnPreloadVideoTaskChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnPreloadVideoTaskChangeApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public OnPreloadVideoTaskChangeApiInvokeParamBuilder errNo(Integer num) {
        this.params.put("errNo", num);
        return this;
    }

    public OnPreloadVideoTaskChangeApiInvokeParamBuilder preloadId(Integer num) {
        this.params.put("preloadId", num);
        return this;
    }

    public OnPreloadVideoTaskChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }
}
