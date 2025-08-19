package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class OnSocketTaskStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnSocketTaskStateChangeApiInvokeParamBuilder create() {
        return new OnSocketTaskStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder __nativeBuffers__(JSONArray jSONArray) {
        this.params.put("__nativeBuffers__", jSONArray);
        return this;
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder code(Integer num) {
        this.params.put("code", num);
        return this;
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder data(String str) {
        this.params.put("data", str);
        return this;
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder header(Object obj) {
        this.params.put("header", obj);
        return this;
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder protocolType(String str) {
        this.params.put("protocolType", str);
        return this;
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder reason(String str) {
        this.params.put(MiPushCommandMessage.KEY_REASON, str);
        return this;
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder socketTaskId(Integer num) {
        this.params.put("socketTaskId", num);
        return this;
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder socketType(String str) {
        this.params.put("socketType", str);
        return this;
    }

    public OnSocketTaskStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }
}
