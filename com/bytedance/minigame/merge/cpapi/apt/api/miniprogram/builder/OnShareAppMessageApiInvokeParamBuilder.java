package com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class OnShareAppMessageApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnShareAppMessageApiInvokeParamBuilder create() {
        return new OnShareAppMessageApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnShareAppMessageApiInvokeParamBuilder channel(String str) {
        this.params.put("channel", str);
        return this;
    }

    public OnShareAppMessageApiInvokeParamBuilder extra(JSONObject jSONObject) {
        this.params.put(MiPushMessage.KEY_EXTRA, jSONObject);
        return this;
    }

    public OnShareAppMessageApiInvokeParamBuilder from(String str) {
        this.params.put("from", str);
        return this;
    }

    public OnShareAppMessageApiInvokeParamBuilder target(JSONObject jSONObject) {
        this.params.put("target", jSONObject);
        return this;
    }

    public OnShareAppMessageApiInvokeParamBuilder webViewUrl(String str) {
        this.params.put("webViewUrl", str);
        return this;
    }
}
