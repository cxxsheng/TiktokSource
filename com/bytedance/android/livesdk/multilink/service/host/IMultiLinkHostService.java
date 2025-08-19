package com.bytedance.android.livesdk.multilink.service.host;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.multilink.service.host.MultiLinkHostService")
@ServiceDummyLookup("com.bytedance.android.livesdk.multilink.service.host.MultiLinkHostServiceDummy")
/* loaded from: classes8.dex */
public interface IMultiLinkHostService extends IService {
    <T> T getClientABValue(ClientABTestKey<T> clientABTestKey);

    <T> T getClientABValue(ClientABTestKey<T> clientABTestKey, boolean z);

    <T> T getClientABValueByJsonString(ClientABTestKey<String> clientABTestKey, Class<T> cls);
}
