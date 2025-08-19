package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* loaded from: classes30.dex */
public final class AddAudioTrackStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static AddAudioTrackStateChangeApiInvokeParamBuilder create() {
        return new AddAudioTrackStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public AddAudioTrackStateChangeApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public AddAudioTrackStateChangeApiInvokeParamBuilder progress(Integer num) {
        this.params.put("progress", num);
        return this;
    }

    public AddAudioTrackStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }

    public AddAudioTrackStateChangeApiInvokeParamBuilder videoDuration(Integer num) {
        this.params.put("videoDuration", num);
        return this;
    }

    public AddAudioTrackStateChangeApiInvokeParamBuilder videoPath(String str) {
        this.params.put("videoPath", str);
        return this;
    }
}
