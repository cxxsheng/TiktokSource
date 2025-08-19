package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes43.dex */
public final class OnCloudUploadStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnCloudUploadStateChangeApiInvokeParamBuilder create() {
        return new OnCloudUploadStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnCloudUploadStateChangeApiInvokeParamBuilder progress(Integer num) {
        this.params.put("progress", num);
        return this;
    }

    public OnCloudUploadStateChangeApiInvokeParamBuilder totalBytesExpectedToSend(Long l) {
        this.params.put("totalBytesExpectedToSend", l);
        return this;
    }

    public OnCloudUploadStateChangeApiInvokeParamBuilder totalBytesSent(Long l) {
        this.params.put("totalBytesSent", l);
        return this;
    }

    public OnCloudUploadStateChangeApiInvokeParamBuilder uploadTaskId(Integer num) {
        this.params.put("uploadTaskId", num);
        return this;
    }
}
