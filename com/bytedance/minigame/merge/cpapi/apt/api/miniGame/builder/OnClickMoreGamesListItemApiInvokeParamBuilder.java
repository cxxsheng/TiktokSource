package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* loaded from: classes4.dex */
public final class OnClickMoreGamesListItemApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnClickMoreGamesListItemApiInvokeParamBuilder create() {
        return new OnClickMoreGamesListItemApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnClickMoreGamesListItemApiInvokeParamBuilder errCode(Integer num) {
        this.params.put("errCode", num);
        return this;
    }

    public OnClickMoreGamesListItemApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public OnClickMoreGamesListItemApiInvokeParamBuilder from(String str) {
        this.params.put("from", str);
        return this;
    }
}
