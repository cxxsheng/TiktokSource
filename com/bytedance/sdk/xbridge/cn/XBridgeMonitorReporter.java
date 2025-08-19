package com.bytedance.sdk.xbridge.cn;

import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;

/* loaded from: classes26.dex */
public interface XBridgeMonitorReporter {
    void report(BaseBridgeCall<?> baseBridgeCall, IBDXBridgeContext iBDXBridgeContext);
}
