package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;

/* loaded from: classes4.dex */
public final class OnAppRouteApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnAppRouteApiInvokeParamBuilder create() {
        return new OnAppRouteApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnAppRouteApiInvokeParamBuilder openType(String str) {
        this.params.put("openType", str);
        return this;
    }

    public OnAppRouteApiInvokeParamBuilder path(String str) {
        this.params.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        return this;
    }

    public OnAppRouteApiInvokeParamBuilder query(String str) {
        this.params.put("query", str);
        return this;
    }

    public OnAppRouteApiInvokeParamBuilder scene(String str) {
        this.params.put(Scene.SCENE_SERVICE, str);
        return this;
    }

    public OnAppRouteApiInvokeParamBuilder shareTicket(String str) {
        this.params.put("shareTicket", str);
        return this;
    }

    public OnAppRouteApiInvokeParamBuilder subScene(String str) {
        this.params.put("subScene", str);
        return this;
    }

    public OnAppRouteApiInvokeParamBuilder webviewId(Integer num) {
        this.params.put("webviewId", num);
        return this;
    }
}
