package com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.setting;

import X.AbstractC499701qK;
import X.C497101pu;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class LiveGetClientSettingMethod extends AbstractC499701qK {
    public final Lazy d = LazyKt__LazyJVMKt.lazy((LiveGetClientSettingMethod$realImpl$2) new Function0<C497101pu>() { // from class: com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.setting.LiveGetClientSettingMethod$realImpl$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C497101pu invoke() {
            return new C497101pu();
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:17:0x0086 A[PHI: r5
      0x0086: PHI (r5v5 java.lang.Object) = (r5v0 java.lang.Object), (r5v6 java.lang.Object) binds: [B:14:0x006a, B:16:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r13, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r14, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r15) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            r12 = this;
            X.01px r14 = (X.InterfaceC497401px) r14
            java.lang.String r0 = "bridgeContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            X.C1514770pPc.LIZ(r13, r15)
            X.C1498740ozl.LIZ(r13)
            kotlin.Lazy r0 = r12.d
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveJsbAbilityContextXBridge3Impl r1 = X.C508101rg.LIZ(r13)
            X.01pv r0 = new X.01pv
            java.lang.String r3 = r14.getKey()
            r14.getType()
            java.lang.String r6 = r14.getPath()
            r0.<init>(r3, r6)
            com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.setting.LiveGetClientSettingMethod$handle$1 r2 = new com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.setting.LiveGetClientSettingMethod$handle$1
            r2.<init>()
            r4.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r8 = 0
            r4 = 1
            if (r3 == 0) goto L49
            int r0 = r3.length()
            if (r0 != 0) goto L5e
        L49:
            if (r6 == 0) goto L51
            int r0 = r6.length()
            if (r0 != 0) goto L5e
        L51:
            X.01pw r1 = new X.01pw
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r1.<init>(r0)
            r2.invoke(r1)
            return
        L5e:
            com.google.gson.Gson r0 = X.C937190aO2.LIZ
            java.lang.Object r5 = X.C937180aO1.LIZLLL(r3)
            if (r6 == 0) goto L9f
            int r0 = r6.length()
            if (r0 == 0) goto L86
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r0 = "\\."
            java.lang.String[] r7 = new java.lang.String[]{r0}
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r0 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            java.lang.Object r5 = X.C497101pu.LIZ(r5, r0, r8)
            if (r6 == 0) goto L9f
        L86:
            int r0 = r6.length()
            if (r0 == 0) goto L9f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r0 = 46
            r1.append(r0)
            r1.append(r6)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L9f:
            com.google.gson.Gson r6 = com.bytedance.android.live.GsonHelper.get()
            boolean r0 = r5 instanceof org.json.JSONObject
            if (r0 == 0) goto Ld9
            org.json.JSONObject r5 = (org.json.JSONObject) r5
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r6, r1, r0)
            com.google.gson.JsonElement r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJsonTree(r6, r0)
        Lb7:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = X.C553001yv.LIZ(r0, r4)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r0 = "data"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            X.01pw r0 = new X.01pw
            r0.<init>(r1)
            r2.invoke(r0)
            return
        Ld9:
            boolean r0 = r5 instanceof org.json.JSONArray
            if (r0 == 0) goto Lf5
            X.01kt r0 = new X.01kt
            r0.<init>()
            java.lang.reflect.Type r1 = r0.getType()
            org.json.JSONArray r5 = (org.json.JSONArray) r5
            java.lang.String r0 = r5.toString()
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r6, r0, r1)
            com.google.gson.JsonElement r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJsonTree(r6, r0)
            goto Lb7
        Lf5:
            boolean r0 = r5 instanceof java.lang.Boolean
            if (r0 == 0) goto L113
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            if (r0 == 0) goto L10a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            com.google.gson.JsonElement r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJsonTree(r6, r0)
            goto Lb7
        L10a:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            com.google.gson.JsonElement r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJsonTree(r6, r0)
            goto Lb7
        L113:
            com.google.gson.JsonElement r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJsonTree(r6, r5)
            goto Lb7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.setting.LiveGetClientSettingMethod.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
