package com.bytedance.xbridge.cn.gen;

import X.C16M1;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes38.dex */
public class xbridge3_Creator_localLife_getGoodsDetailMonitorInfo {
    public static IDLXBridgeMethod create() {
        return new C16M1() { // from class: X.16Lz
            /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r10, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r11, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r12) {
                /*
                    r9 = this;
                    X.16M2 r11 = (X.C16M2) r11
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "callback"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r7 = r11.getIdentifier()
                    java.lang.Class<X.16M0> r0 = X.C16M0.class
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r6 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
                    X.16M0 r6 = (X.C16M0) r6
                    kotlin.collections.ArrayDeque<java.lang.String> r0 = X.C20803116Ly.LIZ
                    java.lang.Class<X.16Ly> r8 = X.C20803116Ly.class
                    monitor-enter(r8)
                    java.lang.String r0 = "sessionId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)     // Catch: java.lang.Throwable -> L91
                    boolean r0 = X.C967140bAL.LIZ()     // Catch: java.lang.Throwable -> L91
                    r5 = 0
                    if (r0 != 0) goto L2f
                    goto L8a
                L2f:
                    X.0zlJ r4 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIIIIZZ()     // Catch: java.lang.Throwable -> L91
                    java.lang.String r3 = "GoodsDetailMonitorInfoManager"
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L91
                    java.lang.String r0 = "***  getOriginSessionInfoById: "
                    r2.append(r0)     // Catch: java.lang.Throwable -> L91
                    java.util.HashMap<java.lang.String, java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object>> r1 = X.C20803116Ly.LIZIZ     // Catch: java.lang.Throwable -> L91
                    java.lang.Object r0 = r1.get(r7)     // Catch: java.lang.Throwable -> L91
                    r2.append(r0)     // Catch: java.lang.Throwable -> L91
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> L91
                    r4.d(r3, r0)     // Catch: java.lang.Throwable -> L91
                    java.lang.Object r0 = r1.get(r7)     // Catch: java.lang.Throwable -> L91
                    java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> L91
                    monitor-exit(r8)
                    if (r0 == 0) goto L8b
                L57:
                    r6.setOriginSessionInfo(r0)
                    java.util.concurrent.ConcurrentHashMap r0 = X.C20803116Ly.LIZIZ(r7)
                    if (r0 != 0) goto L65
                    java.util.HashMap r0 = new java.util.HashMap
                    r0.<init>()
                L65:
                    r6.setOriginQueries(r0)
                    X.0oqd r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJJJL()
                    r0.LJII(r7)
                    java.util.HashMap r0 = new java.util.HashMap
                    r0.<init>()
                    r6.setSessionChangeHistory(r0)
                    java.util.concurrent.ConcurrentHashMap r0 = X.C20803116Ly.LIZ(r7)
                    if (r0 != 0) goto L82
                    java.util.HashMap r0 = new java.util.HashMap
                    r0.<init>()
                L82:
                    r6.setGoodsDetailExtraInfo(r0)
                    r0 = 2
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r12, r6, r5, r0, r5)
                    return
                L8a:
                    monitor-exit(r8)
                L8b:
                    java.util.HashMap r0 = new java.util.HashMap
                    r0.<init>()
                    goto L57
                L91:
                    r0 = move-exception
                    monitor-exit(r8)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20803216Lz.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
