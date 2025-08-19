package com.bytedance.minigame.merge.cpapi.apt.api.interactgame.builder;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* loaded from: classes43.dex */
public final class OnCloudDownloadStateChangeApiInvokeParamBuilder {
    public final SandboxJsonObject params = new SandboxJsonObject();

    public static OnCloudDownloadStateChangeApiInvokeParamBuilder create() {
        return new OnCloudDownloadStateChangeApiInvokeParamBuilder();
    }

    public BdpCpApiInvokeParam build() {
        return new BdpCpApiInvokeParam(this.params);
    }

    public OnCloudDownloadStateChangeApiInvokeParamBuilder downloadTaskId(Integer num) {
        this.params.put("downloadTaskId", num);
        return this;
    }

    public OnCloudDownloadStateChangeApiInvokeParamBuilder progress(Integer num) {
        this.params.put("progress", num);
        return this;
    }

    public OnCloudDownloadStateChangeApiInvokeParamBuilder totalBytesExpectedToWrite(Long l) {
        this.params.put("totalBytesExpectedToWrite", l);
        return this;
    }

    public OnCloudDownloadStateChangeApiInvokeParamBuilder totalBytesWritten(Long l) {
        this.params.put("totalBytesWritten", l);
        return this;
    }
}
