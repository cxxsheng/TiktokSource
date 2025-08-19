package com.bytedance.caijing.sdk.infra.base.api.bytesync;

/* loaded from: classes37.dex */
public interface IByteSyncHandler {
    String bizTag();

    void onDataUpdate(ByteSyncData byteSyncData);
}
