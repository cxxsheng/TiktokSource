package com.bytedance.xbridge.cn.gen;

import X.C0KGV;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_ug_getLocalCache {
    public static IDLXBridgeMethod create() {
        return new C0KGV() { // from class: X.0KGZ
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String strLIZ;
                C0KGW params = (C0KGW) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("key=");
                sb.append(params.getKey());
                ALog.i("ug.getLocalCache", StringBuilderCache.release(sb));
                InterfaceC518780KGb.LIZ.getClass();
                InterfaceC518780KGb interfaceC518780KGbLIZ = C1126810fJs.LIZ();
                if (interfaceC518780KGbLIZ != null) {
                    strLIZ = ((UgLocalCacheService) interfaceC518780KGbLIZ).LIZ(params.getKey());
                } else {
                    strLIZ = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cacheData=");
                sb2.append(strLIZ);
                ALog.i("ug.getLocalCache", StringBuilderCache.release(sb2));
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KGX.class));
                C0KGX c0kgx = (C0KGX) xBaseModelCreateXModel;
                if (strLIZ == null) {
                    strLIZ = "";
                }
                c0kgx.setData(strLIZ);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
    }
}
