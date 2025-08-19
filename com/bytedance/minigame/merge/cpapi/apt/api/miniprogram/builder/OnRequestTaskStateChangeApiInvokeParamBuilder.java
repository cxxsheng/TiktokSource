package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class OnRequestTaskStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnRequestTaskStateChangeApiInvokeParamBuilder create() {
        return new OnRequestTaskStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder __nativeBuffers__(JSONArray jSONArray) {
        this.params.put("__nativeBuffers__", jSONArray);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder data(String str) {
        this.params.put("data", str);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder errNo(Integer num) {
        this.params.put("errNo", num);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder errorCode(Integer num) {
        this.params.put("errorCode", num);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder errorType(String str) {
        this.params.put("errorType", str);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder header(JSONObject jSONObject) {
        this.params.put("header", jSONObject);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder isPrefetch(Boolean bool) {
        this.params.put("isPrefetch", bool);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder networkInfo(JSONObject jSONObject) {
        this.params.put("networkInfo", jSONObject);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder prefetchDetail(Integer num) {
        this.params.put("prefetchDetail", num);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder prefetchInfo(JSONObject jSONObject) {
        this.params.put("prefetchInfo", jSONObject);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder profile(JSONObject jSONObject) {
        this.params.put("profile", jSONObject);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder requestTaskId(Integer num) {
        this.params.put("requestTaskId", num);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }

    public OnRequestTaskStateChangeApiInvokeParamBuilder statusCode(Integer num) {
        this.params.put("statusCode", num);
        return this;
    }
}
