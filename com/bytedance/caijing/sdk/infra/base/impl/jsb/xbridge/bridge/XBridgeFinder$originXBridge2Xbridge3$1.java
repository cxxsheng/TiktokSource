package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge;

import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XBridgeFinder;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;

/* loaded from: classes26.dex */
public final class XBridgeFinder$originXBridge2Xbridge3$1 extends XBridgeFinder.OriginXBridge2XBridge3 implements StatefulMethod {
    public final /* synthetic */ XBridgeMethod b;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        this.b.release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XBridgeFinder$originXBridge2Xbridge3$1(XBridgeMethod xBridgeMethod) {
        super(xBridgeMethod);
        this.b = xBridgeMethod;
    }
}
