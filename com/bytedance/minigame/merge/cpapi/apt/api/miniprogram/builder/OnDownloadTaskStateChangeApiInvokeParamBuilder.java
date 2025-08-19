package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OnDownloadTaskStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnDownloadTaskStateChangeApiInvokeParamBuilder create() {
        return new OnDownloadTaskStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder downloadTaskId(Integer num) {
        this.params.put("downloadTaskId", num);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder errNo(Integer num) {
        this.params.put("errNo", num);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder errorCode(Integer num) {
        this.params.put("errorCode", num);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder errorType(String str) {
        this.params.put("errorType", str);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder filePath(String str) {
        this.params.put("filePath", str);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder header(JSONObject jSONObject) {
        this.params.put("header", jSONObject);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder networkInfo(JSONObject jSONObject) {
        this.params.put("networkInfo", jSONObject);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder profile(JSONObject jSONObject) {
        this.params.put("profile", jSONObject);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder progress(Integer num) {
        this.params.put("progress", num);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder statusCode(Integer num) {
        this.params.put("statusCode", num);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder tempFilePath(String str) {
        this.params.put("tempFilePath", str);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder totalBytesExpectedToWrite(Long l) {
        this.params.put("totalBytesExpectedToWrite", l);
        return this;
    }

    public OnDownloadTaskStateChangeApiInvokeParamBuilder totalBytesWritten(Long l) {
        this.params.put("totalBytesWritten", l);
        return this;
    }
}
