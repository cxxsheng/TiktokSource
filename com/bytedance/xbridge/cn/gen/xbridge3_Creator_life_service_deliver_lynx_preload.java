package com.bytedance.xbridge.cn.gen;

import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import defpackage.h0;

/* loaded from: classes5.dex */
public class xbridge3_Creator_life_service_deliver_lynx_preload {
    public static IDLXBridgeMethod create() {
        return new h0() { // from class: X.0oqX
            /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[PHI: r0
              0x0041: PHI (r0v4 java.util.List<java.lang.String>) = (r0v3 java.util.List<java.lang.String>), (r0v18 java.util.List<java.lang.String>) binds: [B:3:0x001b, B:11:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r12, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r13) {
                /*
                    r10 = this;
                    X.0fAm r12 = (X.InterfaceC1121170fAm) r12
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "callback"
                    r4 = r13
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    android.app.Activity r3 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
                    java.util.List r0 = r12.getSchemas()
                    r7 = 0
                    if (r0 != 0) goto L41
                    java.lang.String[] r0 = X.C16PJ.LIZ
                    com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
                    java.lang.Class<X.16PI> r1 = X.C16PI.class
                    java.lang.String r0 = "poi_trade_setting"
                    java.lang.Object r0 = r2.getValueSafely(r0, r1, r7)
                    X.16PI r0 = (X.C16PI) r0
                    if (r0 == 0) goto L64
                    X.0b9f r0 = r0.LIZLLL()
                    if (r0 == 0) goto L64
                    java.lang.String[] r0 = r0.LIZ()
                    if (r0 == 0) goto L64
                    java.util.List r0 = kotlin.collections.ArraysKt.toList(r0)
                    if (r0 == 0) goto L64
                L41:
                    java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r0)
                L45:
                    if (r3 == 0) goto L66
                    if (r0 == 0) goto L66
                    boolean r0 = r0.isEmpty()
                    if (r0 != 0) goto L66
                    com.ss.android.ugc.aweme.poi.service.IGoodsDetailService r1 = com.ss.android.ugc.aweme.trade.goods.GoodsDetailServiceImpl.LJFF()
                    com.ss.android.ugc.aweme.poi.bean.PoiBizCode r0 = com.ss.android.ugc.aweme.poi.bean.PoiBizCode.DELIVER
                    java.lang.String r0 = r0.bizCode
                    r1.LIZLLL(r3, r0, r7)
                    X.0JfE r1 = new X.0JfE
                    r1.<init>()
                    r0 = 2
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r4, r1, r7, r0, r7)
                    return
                L64:
                    r0 = r7
                    goto L45
                L66:
                    r5 = -2
                    java.lang.String r6 = "no valid activity"
                    r8 = 4
                    r9 = r7
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r4, r5, r6, r7, r8, r9)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1493020oqX.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
