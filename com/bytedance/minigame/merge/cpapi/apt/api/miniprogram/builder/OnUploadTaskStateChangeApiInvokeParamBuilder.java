package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OnUploadTaskStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnUploadTaskStateChangeApiInvokeParamBuilder create() {
        return new OnUploadTaskStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder data(String str) {
        this.params.put("data", str);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder errNo(Integer num) {
        this.params.put("errNo", num);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder errorCode(Integer num) {
        this.params.put("errorCode", num);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder errorType(String str) {
        this.params.put("errorType", str);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder networkInfo(JSONObject jSONObject) {
        this.params.put("networkInfo", jSONObject);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder profile(JSONObject jSONObject) {
        this.params.put("profile", jSONObject);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder progress(Integer num) {
        this.params.put("progress", num);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder statusCode(Integer num) {
        this.params.put("statusCode", num);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder totalBytesExpectedToSend(Long l) {
        this.params.put("totalBytesExpectedToSend", l);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder totalBytesSent(Long l) {
        this.params.put("totalBytesSent", l);
        return this;
    }

    public OnUploadTaskStateChangeApiInvokeParamBuilder uploadTaskId(Integer num) {
        this.params.put("uploadTaskId", num);
        return this;
    }
}
