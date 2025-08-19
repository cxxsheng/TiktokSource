package com.bytedance.android.livesdk.multilink.service.host;

import com.bytedance.android.live.base.abtest.ClientABTestKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkHostServiceDummy implements IMultiLinkHostService {
    @Override // com.bytedance.android.livesdk.multilink.service.host.IMultiLinkHostService
    public <T> T getClientABValue(ClientABTestKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.bytedance.android.livesdk.multilink.service.host.IMultiLinkHostService
    public <T> T getClientABValue(ClientABTestKey<T> key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.bytedance.android.livesdk.multilink.service.host.IMultiLinkHostService
    public <T> T getClientABValueByJsonString(ClientABTestKey<String> key, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return null;
    }
}
