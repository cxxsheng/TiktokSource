package com.bytedance.sdk.xbridge.cn.protocol.auth;

import X.C1520960pZb;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes26.dex */
public interface Authenticator {
    C1520960pZb doAuth(BaseBridgeCall<?> baseBridgeCall, IDLXBridgeMethod iDLXBridgeMethod);
}
