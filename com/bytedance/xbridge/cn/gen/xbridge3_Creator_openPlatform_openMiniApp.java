package com.bytedance.xbridge.cn.gen;

import X.AbstractC19817712Yy;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes35.dex */
public class xbridge3_Creator_openPlatform_openMiniApp {
    public static IDLXBridgeMethod create() {
        return new AbstractC19817712Yy() { // from class: X.12Yw
            /* JADX WARN: Removed duplicated region for block: B:32:0x0096 A[PHI: r2
              0x0096: PHI (r2v3 java.lang.String) = (r2v1 java.lang.String), (r2v4 java.lang.String), (r2v4 java.lang.String) binds: [B:30:0x0093, B:16:0x005e, B:18:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r12, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r13) {
                /*
                    r10 = this;
                    r3 = r12
                    X.12Yz r3 = (X.InterfaceC19817812Yz) r3
                    java.lang.String r0 = "bridgeContext"
                    r2 = r11
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    java.lang.String r0 = "callback"
                    r4 = r13
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    kotlin.jvm.internal.ALambdaS158S0400000_39 r6 = new kotlin.jvm.internal.ALambdaS158S0400000_39
                    r5 = 11
                    r1 = r10
                    r0 = r6
                    r0.<init>(r1, r2, r3, r4, r5)
                    java.lang.Class<com.bytedance.ies.bullet.core.model.context.ContextProviderFactory> r0 = com.bytedance.ies.bullet.core.model.context.ContextProviderFactory.class
                    java.lang.Object r1 = r2.getService(r0)
                    com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = (com.bytedance.ies.bullet.core.model.context.ContextProviderFactory) r1
                    r3 = 0
                    if (r1 == 0) goto L98
                    java.lang.Class<com.bytedance.ies.bullet.core.container.IBulletContainer> r0 = com.bytedance.ies.bullet.core.container.IBulletContainer.class
                    java.lang.Object r0 = r1.provideInstance(r0)
                    com.bytedance.ies.bullet.core.container.IBulletContainer r0 = (com.bytedance.ies.bullet.core.container.IBulletContainer) r0
                    if (r0 == 0) goto L98
                    android.net.Uri r0 = r0.getCurrentUri()
                    if (r0 == 0) goto L98
                    java.lang.String r4 = r0.toString()
                L3c:
                    if (r1 == 0) goto L92
                    java.lang.Class<com.bytedance.ies.bullet.core.BulletContext> r0 = com.bytedance.ies.bullet.core.BulletContext.class
                    java.lang.Object r0 = r1.provideInstance(r0)
                    com.bytedance.ies.bullet.core.BulletContext r0 = (com.bytedance.ies.bullet.core.BulletContext) r0
                    if (r0 == 0) goto L92
                    java.lang.String r2 = r0.getBid()
                L4c:
                    java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider> r0 = com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider.class
                    java.lang.Object r5 = r1.provideInstance(r0)
                    com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider r5 = (com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider) r5
                    if (r5 != 0) goto L6e
                    java.lang.Class<com.bytedance.ies.bullet.ui.common.BulletContainerView> r0 = com.bytedance.ies.bullet.ui.common.BulletContainerView.class
                    java.lang.Object r0 = r1.provideInstance(r0)
                    com.bytedance.ies.bullet.ui.common.BulletCardView r0 = (com.bytedance.ies.bullet.ui.common.BulletCardView) r0
                    if (r0 == 0) goto L96
                    com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = r0.getProviderFactory()
                    if (r1 == 0) goto L96
                    java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider> r0 = com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider.class
                    java.lang.Object r5 = r1.provideInstance(r0)
                    com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider r5 = (com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider) r5
                L6e:
                    java.lang.String r0 = "cjpay"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 == 0) goto L9a
                    java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService> r0 = com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService.class
                    com.bytedance.caijing.sdk.infra.base.core.di.ICJService r3 = com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt.getCJService(r0)
                    com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService r3 = (com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService) r3
                    if (r3 == 0) goto L9a
                    if (r4 == 0) goto L9a
                    boolean r0 = kotlin.text.StringsKt.isBlank(r4)
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L9a
                    r7 = 0
                    r8 = 8
                    r9 = r7
                    com.bytedance.caijing.sdk.infra.base.api.trip.ICJTripService.DefaultImpls.blockJSBInvoke$default(r3, r4, r5, r6, r7, r8, r9)
                    return
                L92:
                    r2 = r3
                    if (r1 == 0) goto L96
                    goto L4c
                L96:
                    r5 = r3
                    goto L6e
                L98:
                    r4 = r3
                    goto L3c
                L9a:
                    r6.invoke()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19817512Yw.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
