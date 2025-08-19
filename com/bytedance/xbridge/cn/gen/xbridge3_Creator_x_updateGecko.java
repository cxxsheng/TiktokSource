package com.bytedance.xbridge.cn.gen;

import X.AbstractC1500070p1u;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public class xbridge3_Creator_x_updateGecko {
    public static IDLXBridgeMethod create() {
        return new AbstractC1500070p1u() { // from class: X.0p1r
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [X.0p1t] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                InterfaceC1500050p1s params = (InterfaceC1500050p1s) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String channel = params.getChannel();
                String accessKey = params.getAccessKey();
                boolean enableDownloadAutoRetry = params.getEnableDownloadAutoRetry();
                XBaseRuntime.INSTANCE.getClass();
                if (XBaseRuntime.LIZ().LIZIZ(accessKey, channel, new InterfaceC1019160cWF() { // from class: X.0p1t
                    @Override // X.InterfaceC1019160cWF
                    public final void LIZ() {
                        CompletionBlock<InterfaceC1500080p1v> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1500080p1v.class));
                        ((InterfaceC1500080p1v) xBaseModelCreateXModel).setStatusCode(0);
                        completionBlock.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "skipUpdate for local version is already up-to-date");
                    }

                    @Override // X.InterfaceC1019160cWF
                    public final void LIZIZ() {
                        CompletionBlock<InterfaceC1500080p1v> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1500080p1v.class));
                        ((InterfaceC1500080p1v) xBaseModelCreateXModel).setStatusCode(2);
                        completionBlock.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "abortUpdate for requested channel is not in lazy channels or doesn't exist with host accesskey");
                    }
                }, enableDownloadAutoRetry) == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "updateGecko failed, accessKey maybe not register", null, 4, null);
                }
            }
        };
    }
}
