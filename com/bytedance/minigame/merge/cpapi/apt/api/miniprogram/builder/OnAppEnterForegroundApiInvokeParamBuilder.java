package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.scene.Scene;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OnAppEnterForegroundApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnAppEnterForegroundApiInvokeParamBuilder create() {
        return new OnAppEnterForegroundApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnAppEnterForegroundApiInvokeParamBuilder launchFrom(String str) {
        this.params.put("launch_from", str);
        return this;
    }

    public OnAppEnterForegroundApiInvokeParamBuilder location(String str) {
        this.params.put("location", str);
        return this;
    }

    public OnAppEnterForegroundApiInvokeParamBuilder query(String str) {
        this.params.put("query", str);
        return this;
    }

    public OnAppEnterForegroundApiInvokeParamBuilder refererInfo(JSONObject jSONObject) {
        this.params.put("refererInfo", jSONObject);
        return this;
    }

    public OnAppEnterForegroundApiInvokeParamBuilder scene(String str) {
        this.params.put(Scene.SCENE_SERVICE, str);
        return this;
    }

    public OnAppEnterForegroundApiInvokeParamBuilder shareTicket(String str) {
        this.params.put("shareTicket", str);
        return this;
    }

    public OnAppEnterForegroundApiInvokeParamBuilder subScene(String str) {
        this.params.put("subScene", str);
        return this;
    }
}
