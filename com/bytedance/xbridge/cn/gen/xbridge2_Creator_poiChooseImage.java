package com.bytedance.xbridge.cn.gen;

import X.AbstractC1493470orG;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;

/* loaded from: classes26.dex */
public class xbridge2_Creator_poiChooseImage {
    public static IDLXBridgeMethod create() {
        return new AbstractC1493470orG() { // from class: X.0orE
            /* JADX WARN: Removed duplicated region for block: B:16:0x0053 A[PHI: r4
              0x0053: PHI (r4v5 android.content.Context) = (r4v2 android.content.Context), (r4v7 android.content.Context) binds: [B:15:0x0051, B:11:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Type inference failed for: r1v7, types: [X.0orF, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod] */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r9, com.bytedance.ies.xbridge.model.idl.CompletionBlock r10, com.bytedance.ies.xbridge.XBridgePlatformType r11) {
                /*
                    r8 = this;
                    X.0orH r9 = (X.InterfaceC1493480orH) r9
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "callback"
                    r2 = r10
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    boolean r0 = X.C1491220ond.LIZ()
                    if (r0 == 0) goto L28
                    X.0orF r1 = new X.0orF
                    r1.<init>()
                    com.bytedance.ies.xbridge.model.context.XContextProviderFactory r0 = r8.getContextProviderFactory()
                    r1.setProviderFactory(r0)
                    r1.handle(r9, r2, r11)
                    return
                L28:
                    com.bytedance.ies.xbridge.model.context.XContextProviderFactory r1 = r8.getContextProviderFactory()
                    r3 = 0
                    if (r1 == 0) goto L43
                    java.lang.Class<com.bytedance.ies.bullet.core.model.context.ContextProviderFactory> r0 = com.bytedance.ies.bullet.core.model.context.ContextProviderFactory.class
                    java.lang.Object r1 = r1.provideInstance(r0)
                    com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = (com.bytedance.ies.bullet.core.model.context.ContextProviderFactory) r1
                    if (r1 == 0) goto L43
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.Object r4 = r1.provideInstance(r0)
                    android.content.Context r4 = (android.content.Context) r4
                    if (r4 != 0) goto L53
                L43:
                    com.bytedance.ies.xbridge.model.context.XContextProviderFactory r1 = r8.getContextProviderFactory()
                    if (r1 == 0) goto L82
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.Object r4 = r1.provideInstance(r0)
                    android.content.Context r4 = (android.content.Context) r4
                    if (r4 == 0) goto L83
                L53:
                    boolean r0 = r4 instanceof android.app.Activity
                    if (r0 == 0) goto L83
                    java.lang.String r0 = r9.getPoiBundleKey()
                    boolean r0 = X.C1020003s3.LIZIZ(r0)
                    if (r0 != 0) goto L72
                    java.lang.String r1 = r9.getPoiBundleKey()
                    java.lang.String r0 = "key"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ss.android.ugc.aweme.poi.model.PoiBundle> r0 = X.C1491380ont.LIZ
                    java.lang.Object r3 = r0.get(r1)
                    com.ss.android.ugc.aweme.poi.model.PoiBundle r3 = (com.ss.android.ugc.aweme.poi.model.PoiBundle) r3
                L72:
                    java.lang.String r2 = r9.getEnterMethod()
                    java.lang.String r1 = r9.getEnterFrom()
                    boolean r0 = r9.getShootReward()
                    X.C20737815yf.LIZ(r4, r3, r2, r1, r0)
                    return
                L82:
                    r4 = r3
                L83:
                    r3 = 0
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "ctx="
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r5 = 0
                    r6 = 4
                    r7 = r5
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r2, r3, r4, r5, r6, r7)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1493450orE.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
