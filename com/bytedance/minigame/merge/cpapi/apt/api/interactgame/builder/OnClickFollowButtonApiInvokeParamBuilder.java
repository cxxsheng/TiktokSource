package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* loaded from: classes4.dex */
public final class OnClickFollowButtonApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnClickFollowButtonApiInvokeParamBuilder create() {
        return new OnClickFollowButtonApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnClickFollowButtonApiInvokeParamBuilder buttonId(String str) {
        this.params.put("buttonId", str);
        return this;
    }

    public OnClickFollowButtonApiInvokeParamBuilder errCode(Integer num) {
        this.params.put("errCode", num);
        return this;
    }

    public OnClickFollowButtonApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }
}
