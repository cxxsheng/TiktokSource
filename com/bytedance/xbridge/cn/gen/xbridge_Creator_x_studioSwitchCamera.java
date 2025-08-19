package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge_Creator_x_studioSwitchCamera {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0ou1
            public final String a = "x.studioSwitchCamera";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                C685620Qo9 c685620Qo9LIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "ContextProviderFactory not found", null, 8, null);
                    return;
                }
                C0R1H c0r1h = (C0R1H) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
                if (c0r1h == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "CameraApiComponent not found", null, 8, null);
                    return;
                }
                if (c0r1h.getCameraFacing() == 1) {
                    c685620Qo9LIZ = C685620Qo9.LIZIZ();
                } else {
                    c685620Qo9LIZ = C685620Qo9.LIZ();
                }
                Intrinsics.checkNotNull(c685620Qo9LIZ);
                c0r1h.Db1(c685620Qo9LIZ, C1496380ovx.LIZ("bpea-camera_tools_commerce_record_switch"), null);
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}
