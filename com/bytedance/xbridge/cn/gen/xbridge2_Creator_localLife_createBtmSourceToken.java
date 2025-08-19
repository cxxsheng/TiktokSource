package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493220oqr;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;

/* loaded from: classes26.dex */
public class xbridge2_Creator_localLife_createBtmSourceToken {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493220oqr() { // from class: X.0oqp
            /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r10, com.bytedance.ies.xbridge.model.idl.CompletionBlock r11, com.bytedance.ies.xbridge.XBridgePlatformType r12) {
                /*
                    r9 = this;
                    X.0oqq r10 = (X.InterfaceC1493210oqq) r10
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "callback"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    com.bytedance.ies.xbridge.model.context.XContextProviderFactory r1 = r9.getContextProviderFactory()
                    r5 = 0
                    if (r1 == 0) goto L5d
                    com.bytedance.android.btm.bridge.HybridContainerContextManager r0 = com.bytedance.android.btm.bridge.HybridContainerContextManager.INSTANCE
                    android.view.View r2 = r0.obtainView(r1)
                L1e:
                    java.lang.String r3 = r10.getBtm()
                    java.util.Map r4 = r10.getBcm()
                    java.lang.Boolean r1 = r10.getUseVirtualToken()
                    java.lang.Boolean r0 = r10.getEnableOptPrefetch()
                    if (r2 == 0) goto L44
                    if (r1 == 0) goto L5b
                    boolean r6 = r1.booleanValue()
                L36:
                    if (r0 == 0) goto L59
                    boolean r7 = r0.booleanValue()
                L3c:
                    r8 = 36
                    java.lang.String r2 = X.C1008860cFd.LIZLLL(r2, r3, r4, r5, r6, r7, r8)
                    if (r2 != 0) goto L46
                L44:
                    java.lang.String r2 = ""
                L46:
                    java.lang.Class<X.0oqs> r0 = X.InterfaceC1493230oqs.class
                    com.bytedance.ies.xbridge.model.idl.XBaseModel r1 = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel(r0)
                    r0 = r1
                    X.0oqs r0 = (X.InterfaceC1493230oqs) r0
                    r0.setToken(r2)
                    com.bytedance.ies.xbridge.model.idl.XBaseResultModel r1 = (com.bytedance.ies.xbridge.model.idl.XBaseResultModel) r1
                    r0 = 2
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r11, r1, r5, r0, r5)
                    return
                L59:
                    r7 = 0
                    goto L3c
                L5b:
                    r6 = 0
                    goto L36
                L5d:
                    r2 = r5
                    goto L1e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1493200oqp.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
