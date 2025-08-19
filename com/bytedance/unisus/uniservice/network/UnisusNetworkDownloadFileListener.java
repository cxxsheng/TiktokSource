package com.bytedance.unisus.uniservice.network;

import com.bytedance.unisus.proto.network.NetworkError;

/* loaded from: classes30.dex */
public interface UnisusNetworkDownloadFileListener {
    void onDownloadFail(NetworkError networkError);

    void onDownloadProgress(float f);

    void onDownloadStart();

    void onDownloadSuccess();
}
