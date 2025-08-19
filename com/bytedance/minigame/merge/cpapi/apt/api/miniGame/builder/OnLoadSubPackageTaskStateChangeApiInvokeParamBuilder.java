package com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.tt.miniapp.audio.background.BgAudioManagerClient;

/* loaded from: classes4.dex */
public final class OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder create() {
        return new OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder errMsg(String str) {
        this.params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        return this;
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder errorType(String str) {
        this.params.put("errorType", str);
        return this;
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder loadTaskId(Integer num) {
        this.params.put("loadTaskId", num);
        return this;
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder name(String str) {
        this.params.put("name", str);
        return this;
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder progress(Integer num) {
        this.params.put("progress", num);
        return this;
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder state(String str) {
        this.params.put("state", str);
        return this;
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder totalBytesExpectedToWrite(Long l) {
        this.params.put("totalBytesExpectedToWrite", l);
        return this;
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder totalBytesWritten(Long l) {
        this.params.put("totalBytesWritten", l);
        return this;
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder errNo(int i) {
        this.params.put("errNo", Integer.valueOf(i));
        return this;
    }

    public OnLoadSubPackageTaskStateChangeApiInvokeParamBuilder errorCode(int i) {
        this.params.put("errorCode", Integer.valueOf(i));
        return this;
    }
}
