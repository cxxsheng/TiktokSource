package com.bytedance.xbridge.cn.gen;

import X.C02TZ;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.JvmStatic;

/* loaded from: classes.dex */
public final class xbridge3_Creator_isFileExistsAtPath {
    public static final xbridge3_Creator_isFileExistsAtPath INSTANCE = new xbridge3_Creator_isFileExistsAtPath();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new C02TZ() { // from class: X.02TY
            /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r16, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r17, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r18) {
                /*
                    r15 = this;
                    r1 = r17
                    X.02Tb r1 = (X.InterfaceC635202Tb) r1
                    java.lang.String r0 = "bridgeContext"
                    r2 = r16
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    java.lang.String r0 = "callback"
                    r9 = r18
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    org.json.JSONArray r5 = new org.json.JSONArray
                    r5.<init>()
                    java.util.Map r1 = r1.getFilePaths()     // Catch: java.lang.Throwable -> L8e
                    java.lang.String r0 = "paths"
                    java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L8e
                    boolean r0 = r1 instanceof java.util.ArrayList     // Catch: java.lang.Throwable -> L8e
                    r4 = 0
                    if (r0 == 0) goto L30
                    java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L8e
                    goto L31
                L30:
                    r1 = r4
                L31:
                    r8 = 0
                    r7 = 1
                    if (r1 == 0) goto L6c
                    java.util.Iterator r6 = r1.iterator()     // Catch: java.lang.Throwable -> L8e
                L39:
                    boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L8e
                    if (r0 == 0) goto L6c
                    java.lang.Object r3 = r6.next()     // Catch: java.lang.Throwable -> L8e
                    boolean r0 = r3 instanceof java.lang.String     // Catch: java.lang.Throwable -> L8e
                    if (r0 == 0) goto L39
                    r2 = r3
                    java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L8e
                    if (r2 == 0) goto L69
                    boolean r0 = kotlin.text.StringsKt.isBlank(r2)     // Catch: java.lang.Throwable -> L8e
                    if (r0 != 0) goto L69
                    java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L8e
                    r1.<init>(r2)     // Catch: java.lang.Throwable -> L8e
                    boolean r0 = r1.isFile()     // Catch: java.lang.Throwable -> L8e
                    if (r0 == 0) goto L69
                    boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L8e
                    if (r0 == 0) goto L69
                    java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L8e
                L65:
                    r5.put(r3)     // Catch: java.lang.Throwable -> L8e
                    goto L39
                L69:
                    java.lang.String r3 = ""
                    goto L65
                L6c:
                    java.lang.Class<X.02Ta> r0 = X.InterfaceC635102Ta.class
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r3 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)     // Catch: java.lang.Throwable -> L8e
                    r2 = r3
                    X.02Ta r2 = (X.InterfaceC635102Ta) r2     // Catch: java.lang.Throwable -> L8e
                    kotlin.Pair[] r1 = new kotlin.Pair[r7]     // Catch: java.lang.Throwable -> L8e
                    java.lang.String r0 = "result"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r5)     // Catch: java.lang.Throwable -> L8e
                    r1[r8] = r0     // Catch: java.lang.Throwable -> L8e
                    java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)     // Catch: java.lang.Throwable -> L8e
                    r2.setExistsResult(r0)     // Catch: java.lang.Throwable -> L8e
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r3 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r3     // Catch: java.lang.Throwable -> L8e
                    r0 = 2
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r9, r3, r4, r0, r4)     // Catch: java.lang.Throwable -> L8e
                    return
                L8e:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.xis"
                    java.lang.String r2 = "h"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    r10 = 0
                    java.lang.String r11 = "Throwable"
                    r12 = 0
                    r13 = 4
                    r14 = r12
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r9, r10, r11, r12, r13, r14)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C02TY.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
