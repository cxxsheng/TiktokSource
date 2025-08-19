package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OnAppLaunchApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnAppLaunchApiInvokeParamBuilder create() {
        return new OnAppLaunchApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnAppLaunchApiInvokeParamBuilder aweme_uid(String str) {
        this.params.put("aweme_uid", str);
        return this;
    }

    public OnAppLaunchApiInvokeParamBuilder extra(String str) {
        this.params.put(MiPushMessage.KEY_EXTRA, str);
        return this;
    }

    public OnAppLaunchApiInvokeParamBuilder group_id(String str) {
        this.params.put("group_id", str);
        return this;
    }

    public OnAppLaunchApiInvokeParamBuilder originStartPage(String str) {
        this.params.put("originStartPage", str);
        return this;
    }

    public OnAppLaunchApiInvokeParamBuilder path(String str) {
        this.params.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        return this;
    }

    public OnAppLaunchApiInvokeParamBuilder query(String str) {
        this.params.put("query", str);
        return this;
    }

    public OnAppLaunchApiInvokeParamBuilder refererInfo(JSONObject jSONObject) {
        this.params.put("refererInfo", jSONObject);
        return this;
    }

    public OnAppLaunchApiInvokeParamBuilder scene(String str) {
        this.params.put(Scene.SCENE_SERVICE, str);
        return this;
    }

    public OnAppLaunchApiInvokeParamBuilder shareTicket(String str) {
        this.params.put("shareTicket", str);
        return this;
    }

    public OnAppLaunchApiInvokeParamBuilder subScene(String str) {
        this.params.put("subScene", str);
        return this;
    }
}
