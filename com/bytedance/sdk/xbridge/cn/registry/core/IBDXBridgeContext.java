package com.bytedance.sdk.xbridge.cn.registry.core;

import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;

/* loaded from: classes5.dex */
public interface IBDXBridgeContext extends IBDXContainerContext {
    BaseBridgeCall<?> getBridgeCall();

    String getCallId();
}
