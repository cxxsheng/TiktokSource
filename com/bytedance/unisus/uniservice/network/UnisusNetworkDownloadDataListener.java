package com.bytedance.unisus.uniservice.network;

import com.bytedance.unisus.proto.network.NetworkError;

/* loaded from: classes30.dex */
public interface UnisusNetworkDownloadDataListener {

    public static final class DefaultImpls {
    }

    void onDownloadDataArrived(byte[] bArr, int i, int i2);

    void onDownloadFail(NetworkError networkError);

    void onDownloadStart();

    void onDownloadSuccess();
}
