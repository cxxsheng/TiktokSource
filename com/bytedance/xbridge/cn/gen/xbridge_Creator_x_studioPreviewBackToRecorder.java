package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge_Creator_x_studioPreviewBackToRecorder {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0ou2
            public final String a = "x.studioPreviewBackToRecorder";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) provideContext(ContextProviderFactory.class);
                if (contextProviderFactory == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "ContextProviderFactory not found", null, 8, null);
                    return;
                }
                InterfaceC687550QrG interfaceC687550QrG = (InterfaceC687550QrG) contextProviderFactory.provideInstance(InterfaceC687550QrG.class);
                if (interfaceC687550QrG == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "CameraApiComponent not found", null, 8, null);
                } else {
                    interfaceC687550QrG.CO0(C1496380ovx.LIZ("bpea-camera_tools_dynamic_preview_to_record"), true);
                    XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                }
            }
        };
    }
}
