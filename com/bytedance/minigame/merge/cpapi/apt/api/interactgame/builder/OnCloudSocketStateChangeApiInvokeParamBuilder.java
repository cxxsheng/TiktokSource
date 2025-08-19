package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OnCloudSocketStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnCloudSocketStateChangeApiInvokeParamBuilder create() {
        return new OnCloudSocketStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnCloudSocketStateChangeApiInvokeParamBuilder __nativeBuffers__(JSONArray jSONArray) {
        this.params.put("__nativeBuffers__", jSONArray);
        return this;
    }

    public OnCloudSocketStateChangeApiInvokeParamBuilder code(Integer num) {
        this.params.put("code", num);
        return this;
    }

    public OnCloudSocketStateChangeApiInvokeParamBuilder data(String str) {
        this.params.put("data", str);
        return this;
    }

    public OnCloudSocketStateChangeApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public OnCloudSocketStateChangeApiInvokeParamBuilder header(JSONObject jSONObject) {
        this.params.put("header", jSONObject);
        return this;
    }

    public OnCloudSocketStateChangeApiInvokeParamBuilder reason(String str) {
        this.params.put(MiPushCommandMessage.KEY_REASON, str);
        return this;
    }

    public OnCloudSocketStateChangeApiInvokeParamBuilder socketTaskId(Integer num) {
        this.params.put("socketTaskId", num);
        return this;
    }

    public OnCloudSocketStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }
}
