package com.bytedance.unisus.uniservice.network;

import com.bytedance.unisus.proto.network.NetworkResponse;

/* loaded from: classes30.dex */
public interface UnisusNetworkRequestListener {
    void onRequestComplete(NetworkResponse networkResponse);
}
