package com.bytedance.xbridge.cn.gen;

import X.AbstractC529501v8;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes.dex */
public class xbridge3_Creator_pia_rendering_execute {
    public static IDLXBridgeMethod create() {
        return new AbstractC529501v8() { // from class: X.01vC
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v0, types: [X.01v7] */
            /* JADX WARN: Type inference failed for: r7v0, types: [X.01vB] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                String bid;
                BulletContext bulletContext;
                InterfaceC529701vA params = (InterfaceC529701vA) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String url = params.getUrl();
                if (url == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, null, null, 6, null);
                    return;
                }
                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) bridgeContext.getService(ContextProviderFactory.class);
                if (contextProviderFactory == null || (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) == null || (bid = bulletContext.getBid()) == null) {
                    bid = "default_bid";
                }
                Map<String, Object> context = params.getContext();
                ?? r6 = new InterfaceC1508420pFN() { // from class: X.01v7
                    @Override // X.InterfaceC1508420pFN
                    public final void accept(Object obj) {
                        CompletionBlock<InterfaceC529301v6> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC529301v6.class));
                        ((InterfaceC529301v6) xBaseModelCreateXModel).setResult((Map) obj);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                };
                ?? r7 = new InterfaceC1508420pFN() { // from class: X.01vB
                    @Override // X.InterfaceC1508420pFN
                    public final void accept(Object obj) {
                        PiaMethod.Error error = (PiaMethod.Error) obj;
                        CompletionBlock<InterfaceC529301v6> completionBlock = callback;
                        int code = error.getCode();
                        String message = error.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, code, message, null, 4, null);
                    }
                };
                InterfaceC530001vD interfaceC530001vD = (InterfaceC530001vD) C525001uP.LIZ(InterfaceC530001vD.class);
                if (interfaceC530001vD == 0) {
                    r7.accept(new PiaMethod.Error("IPiaRenderingService isn't implemented"));
                    return;
                }
                String strLIZJ = C1526030phm.LIZJ(bid);
                if (context == null) {
                    context = new HashMap<>();
                }
                interfaceC530001vD.LIZIZ(url, strLIZJ, context, r6, r7);
            }
        };
    }
}
