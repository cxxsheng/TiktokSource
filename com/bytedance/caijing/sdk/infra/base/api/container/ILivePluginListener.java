package com.bytedance.caijing.sdk.infra.base.api.container;

/* loaded from: classes47.dex */
public interface ILivePluginListener {
    void onDownloadProgressUpdate(int i);

    void onFail(int i);

    void onSuccess();
}
