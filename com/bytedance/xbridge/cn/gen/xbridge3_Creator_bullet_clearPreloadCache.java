package com.bytedance.xbridge.cn.gen;

import X.AbstractC20320814Wl;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes37.dex */
public class xbridge3_Creator_bullet_clearPreloadCache {
    public static IDLXBridgeMethod create() {
        return new AbstractC20320814Wl() { // from class: X.14Wm
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                boolean zBooleanValue;
                InterfaceC20321014Wn params = (InterfaceC20321014Wn) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Boolean highPriority = params.getHighPriority();
                if (highPriority != null) {
                    zBooleanValue = highPriority.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                PreloadV2.LIZ.getClass();
                PreloadV2.LIZIZ("bullet.clearPreloadCache", zBooleanValue);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC20321114Wo.class)), null, 2, null);
            }
        };
    }
}
