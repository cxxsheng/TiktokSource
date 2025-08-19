package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.storage;

import X.AbstractC1498230oyw;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class LiveGetStorageMethod extends AbstractC1498230oyw {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(74));

    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r12, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r13) {
        /*
            r10 = this;
            X.0oyx r12 = (X.InterfaceC1498240oyx) r12
            java.lang.String r0 = "bridgeContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            X.C1514770pPc.LIZ(r11, r13)
            X.C1498740ozl.LIZ(r11)
            kotlin.Lazy r0 = r10.d
            java.lang.Object r1 = r0.getValue()
            com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl r9 = X.C508101rg.LIZ(r11)
            X.0oyv r0 = new X.0oyv
            java.lang.String r8 = r12.getFileName()
            java.lang.String r7 = r12.getKey()
            r12.getType()
            r0.<init>(r8, r7)
            kotlin.jvm.internal.ALambdaS915S0100000_31 r5 = new kotlin.jvm.internal.ALambdaS915S0100000_31
            r0 = 49
            r5.<init>(r13, r0)
            r1.getClass()
            java.lang.String r6 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r6)
            java.lang.String r4 = "getSharedPreferences(...)"
            r3 = 0
            java.lang.String r2 = "js_kv_methods_20191113"
            java.lang.String r1 = ""
            if (r8 == 0) goto L6d
            if (r7 == 0) goto L87
            com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r0 = r9.LIZ
            android.app.Activity r0 = r0.getOwnerActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r6)
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r0, r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.lang.String r1 = r0.getString(r7, r1)
        L62:
            if (r1 == 0) goto L87
            X.0oyq r0 = new X.0oyq
            r0.<init>(r1)
            r5.invoke(r0)
            return
        L6d:
            if (r7 == 0) goto L87
            com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r0 = r9.LIZ
            android.app.Activity r0 = r0.getOwnerActivity()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r6)
            android.content.SharedPreferences r0 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r0, r2, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.lang.String r1 = r0.getString(r7, r1)
            goto L62
        L87:
            X.0oys r0 = new X.AbstractC1498180oyr() { // from class: X.0oys
                static {
                    /*
                        X.0oys r0 = new X.0oys
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0oys) X.0oys.LIZIZ X.0oys
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1498190oys.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 0
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1498190oys.<init>():void");
                }
            }
            r5.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.storage.LiveGetStorageMethod.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
