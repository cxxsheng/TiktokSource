package com.bytedance.xbridge.cn.gen;

import X.AbstractC519470KIs;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_setLocalCache {
    public static IDLXBridgeMethod create() {
        return new AbstractC519470KIs() { // from class: X.0KIt
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC519490KIu params = (InterfaceC519490KIu) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key=");
                sb.append(params.getKey());
                sb.append(", data=");
                sb.append(params.getData());
                ALog.i("ug.setLocalCache", StringBuilderCache.release(sb));
                InterfaceC518780KGb.LIZ.getClass();
                InterfaceC518780KGb interfaceC518780KGbLIZ = C1126810fJs.LIZ();
                if (interfaceC518780KGbLIZ != null) {
                    ((UgLocalCacheService) interfaceC518780KGbLIZ).LIZIZ(params.getKey(), params.getData());
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC519500KIv.class)), null, 2, null);
            }
        };
    }
}
