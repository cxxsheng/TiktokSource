package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.dynamic.commerce.core.EffectMessageController;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge_Creator_x_studioVideoRecord {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0ou6
            public final String a = "x.studioVideoRecord";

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
                InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) contextProviderFactory.provideInstance(InterfaceC692890Qzs.class);
                if (interfaceC692890Qzs == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "RecordControlApi not found", null, 8, null);
                    return;
                }
                EffectMessageController effectMessageController = (EffectMessageController) contextProviderFactory.provideInstance(EffectMessageController.class);
                if (effectMessageController == null) {
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, "EffectMessageController not found", null, 8, null);
                    return;
                }
                if (params.getBoolean("isEffectResourceReady")) {
                    if (params.getBoolean("isRecording")) {
                        interfaceC692890Qzs.h01(true);
                        effectMessageController.LJ.LIZJ(46, 0L, 0L, "");
                    } else {
                        interfaceC692890Qzs.a81(new C0R50("dynamic-record.studioVideoRecord"));
                    }
                }
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}
