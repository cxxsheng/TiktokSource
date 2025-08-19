package com.bytedance.ies.bullet.base.bridge;

import X.C1505690pAy;
import X.C1505700pAz;
import X.C1505720pB1;
import X.C1505730pB2;
import X.C1505740pB3;
import X.C1505750pB4;
import X.C1505760pB5;
import X.C1505770pB6;
import X.InterfaceC1505790pB8;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class IDLBridgeTransformer {
    public static final IDLBridgeTransformer INSTANCE = new IDLBridgeTransformer();

    public final IDLXBridgeMethod StateBridge2IDLXBridgeMethod(InterfaceC1505790pB8 method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (method instanceof StatefulMethod) {
            return new C1505740pB3(method);
        }
        return new C1505770pB6(method);
    }

    public final IDLXBridgeMethod bulletBridge2IDLXBridgeMethod(IBridgeMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (method instanceof StatefulMethod) {
            return new C1505750pB4(method);
        }
        return new C1505760pB5(method);
    }

    public final IDLXBridgeMethod originXBridge2Xbridge3(XBridgeMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (method instanceof StatefulMethod) {
            return new C1505730pB2(method);
        }
        return new C1505700pAz(method);
    }

    public final IDLXBridgeMethod xbridge2ToXBridge3(com.bytedance.ies.xbridge.IDLXBridgeMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (method instanceof StatefulMethod) {
            return new C1505720pB1(method);
        }
        return new C1505690pAy(method);
    }
}
