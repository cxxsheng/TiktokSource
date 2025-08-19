package com.bytedance.xbridge.cn.gen;

import android.content.Context;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge_Creator_preloadMiniApp {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0Kxu
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "preloadMiniApp";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
            public final void setProviderFactory(XContextProviderFactory xContextProviderFactory) {
                setContextProviderFactory(xContextProviderFactory);
                if (xContextProviderFactory != null) {
                    xContextProviderFactory.provideInstance(Context.class);
                }
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                ALog.e("fortune", "preload_mini_plugin");
                params.getString("miniapp_schema");
            }
        };
    }
}
