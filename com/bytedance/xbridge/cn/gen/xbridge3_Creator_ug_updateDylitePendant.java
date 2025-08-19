package com.bytedance.xbridge.cn.gen;

import X.AbstractC1127260fKb;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* loaded from: classes19.dex */
public class xbridge3_Creator_ug_updateDylitePendant {
    public static IDLXBridgeMethod create() {
        return new AbstractC1127260fKb() { // from class: X.0fKa
            /* JADX WARN: Removed duplicated region for block: B:5:0x002e  */
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r8, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r9, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r10) {
                /*
                    r7 = this;
                    X.0fKc r9 = (X.InterfaceC1127270fKc) r9
                    java.lang.String r0 = "bridgeContext"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "callback"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r2 = r9.getPendantData()
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "pendantDataStr="
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r6 = "ug.updateDylitePendant"
                    X.C779860Ubl.LIZJ(r6, r0)
                    r5 = 0
                    if (r2 == 0) goto L2e
                    goto L30
                L2e:
                    r2 = r5
                    goto L3e
                L30:
                    int r0 = r2.length()     // Catch: java.lang.Throwable -> L55
                    if (r0 == 0) goto L2e
                    java.lang.Class<X.0fSl> r0 = X.C1132320fSl.class
                    java.lang.Object r2 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L55
                    X.0fSl r2 = (X.C1132320fSl) r2     // Catch: java.lang.Throwable -> L55
                L3e:
                    com.ss.android.ugc.luckybird.api.ILuckybirdService r0 = com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl.LIZ()     // Catch: java.lang.Throwable -> L55
                    r0.LIZLLL(r2)     // Catch: java.lang.Throwable -> L55
                    com.ss.android.ugc.pendant.ability.GoldPendantService r1 = com.ss.android.ugc.pendant.ability.GoldPendantService.INSTANCE     // Catch: java.lang.Throwable -> L55
                    java.lang.Class<X.0fSA> r0 = X.InterfaceC1131950fSA.class
                    com.ss.android.ugc.pendant.ability.IGoldPendantAbility r0 = r1.query(r0)     // Catch: java.lang.Throwable -> L55
                    X.0fSA r0 = (X.InterfaceC1131950fSA) r0     // Catch: java.lang.Throwable -> L55
                    if (r0 == 0) goto L74
                    r0.LIZLLL(r2)     // Catch: java.lang.Throwable -> L55
                    goto L74
                L55:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.js.idl4.UgUpdateDylitePendantMethod"
                    java.lang.String r0 = "h"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "t="
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C779860Ubl.LIZIZ(r6, r0)
                L74:
                    java.lang.Class<X.0fKd> r0 = X.InterfaceC1127280fKd.class
                    kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r1 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r1 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r1
                    r0 = 2
                    com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r10, r1, r5, r0, r5)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1127250fKa.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
            }
        };
    }
}
