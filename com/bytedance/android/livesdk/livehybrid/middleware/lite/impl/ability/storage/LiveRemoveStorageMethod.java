package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.storage;

import X.C0KEQ;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class LiveRemoveStorageMethod extends C0KEQ {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(9));

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0079, code lost:
    
        if (X.C538860Ky1.LIZ(r0).remove(r3).commit() != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x005a, code lost:
    
        if (X.C538860Ky1.LIZ(r0).clear().commit() != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x005c, code lost:
    
        r1.invoke(X.C0KEV.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0061, code lost:
    
        return;
     */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r7, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r8, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r9) {
        /*
            r6 = this;
            X.0KES r8 = (X.C0KES) r8
            java.lang.String r0 = "bridgeContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.C1514770pPc.LIZ(r7, r9)
            X.C1498740ozl.LIZ(r7)
            kotlin.Lazy r0 = r6.d
            java.lang.Object r5 = r0.getValue()
            com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl r4 = X.C508101rg.LIZ(r7)
            X.0KEX r0 = new X.0KEX
            java.lang.String r3 = r8.getKey()
            java.lang.String r2 = r8.getType()
            r0.<init>(r3, r2)
            kotlin.jvm.internal.ALambdaS896S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS896S0100000_12
            r0 = 45
            r1.<init>(r9, r0)
            r5.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "all"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L62
            com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r0 = r4.LIZ
            android.app.Activity r0 = r0.getOwnerActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.content.SharedPreferences$Editor r0 = X.C538860Ky1.LIZ(r0)
            android.content.SharedPreferences$Editor r0 = r0.clear()
            boolean r0 = r0.commit()
            if (r0 == 0) goto L7c
        L5c:
            X.0KEV r0 = X.C0KEV.LIZIZ
            r1.invoke(r0)
            return
        L62:
            if (r3 == 0) goto L7c
            com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r0 = r4.LIZ
            android.app.Activity r0 = r0.getOwnerActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.content.SharedPreferences$Editor r0 = X.C538860Ky1.LIZ(r0)
            android.content.SharedPreferences$Editor r0 = r0.remove(r3)
            boolean r0 = r0.commit()
            if (r0 == 0) goto L7c
            goto L5c
        L7c:
            X.0KEU r0 = new X.C0KET() { // from class: X.0KEU
                static {
                    /*
                        X.0KEU r0 = new X.0KEU
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0KEU) X.0KEU.LIZIZ X.0KEU
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0KEU.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 0
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0KEU.<init>():void");
                }
            }
            r1.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.storage.LiveRemoveStorageMethod.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
