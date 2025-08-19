package com.bytedance.xbridge.cn.gen;

import X.AbstractC1502150p5G;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeInjectLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_setScreenOn {
    public static IDLXBridgeMethod create() {
        return new AbstractC1502150p5G() { // from class: X.0p5F
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean z;
                InterfaceC1502160p5H params = (InterfaceC1502160p5H) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("engine view: ");
                if (bridgeContext.getEngineView() == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                XBridgeInjectLogger.i(str, "start keep screen on", StringBuilderCache.release(sb), String.valueOf(bridgeContext.getContainerID()));
                View engineView = bridgeContext.getEngineView();
                if (engineView != null) {
                    engineView.setKeepScreenOn(params.isOn());
                }
                callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1502170p5I.class)), "keep screen on success");
            }
        };
    }
}
