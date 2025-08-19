package com.bytedance.sdk.xbridge.cn;

import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbsBridgeLifecycleHandler {
    public void onCallbackEnd(BaseBridgeCall<?> call, Object obj) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    public boolean onHandleStart(BaseBridgeCall<Object> call, IBDXBridgeContext context, BridgeResultCallback<Object> callback) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    public void onSendEvent(String name, Object obj, IBDXContainerContext context) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
