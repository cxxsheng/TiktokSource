package com.bytedance.xbridge.cn.gen;

import X.AbstractC21389518gU;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;

/* loaded from: classes26.dex */
public class xbridge2_Creator_get_bounding_rect_to_window {
    public static IDLXBridgeMethod create() {
        return new AbstractC21389518gU() { // from class: X.18gX
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            public final Context getContext() {
                ContextProviderFactory contextProviderFactory;
                Context context;
                XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
                if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
                    return context;
                }
                XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                if (contextProviderFactory3 == null) {
                    return null;
                }
                return (Context) contextProviderFactory3.provideInstance(Context.class);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00f0  */
            /* JADX WARN: Type inference failed for: r1v16, types: [X.18gY, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r12, com.bytedance.ies.xbridge.model.idl.CompletionBlock r13, com.bytedance.ies.xbridge.XBridgePlatformType r14) {
                /*
                    Method dump skipped, instructions count: 281
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21389818gX.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
