package com.bytedance.ies.bullet.core;

import X.C1517240pTb;
import com.bytedance.ies.bullet.secure.HybridSecureConfig;
import com.bytedance.ies.bullet.secure.HybridSecureManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletContextKt {
    public static final HybridSecureConfig LIZ(BulletContext bulletContext) {
        Intrinsics.checkNotNullParameter(bulletContext, "<this>");
        Lazy<HybridSecureManager> lazy = HybridSecureManager.LIZJ;
        HybridSecureManager hybridSecureManagerLIZ = C1517240pTb.LIZ();
        String bid = bulletContext.getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        return hybridSecureManagerLIZ.LIZ(bid);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(com.bytedance.ies.bullet.core.BulletContext r6) {
        /*
            java.lang.String r2 = r6.getBid()
            if (r2 == 0) goto L6d
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r1 = r0.instance()
            java.lang.Class<com.bytedance.ies.bullet.core.kit.service.IBridgeService> r0 = com.bytedance.ies.bullet.core.kit.service.IBridgeService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r1 = r1.get(r2, r0)
            boolean r0 = r1 instanceof com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            if (r0 == 0) goto L6d
            com.bytedance.ies.bullet.core.kit.service.BaseBridgeService r1 = (com.bytedance.ies.bullet.core.kit.service.BaseBridgeService) r1
            if (r1 == 0) goto L6d
            boolean r0 = r1.usePiperData()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L6d
            boolean r5 = r0.booleanValue()
        L28:
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r6.getSchemaModelUnion()
            if (r0 == 0) goto L6b
            com.bytedance.ies.bullet.service.schema.ISchemaData r3 = r0.LIZ
            if (r3 == 0) goto L6b
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r2 = new com.bytedance.ies.bullet.service.sdk.param.BooleanParam
            java.lang.String r1 = "use_piper_data"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r2.<init>(r3, r1, r0)
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L6b
            boolean r4 = r0.booleanValue()
        L49:
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "BulletContext.usePiperData: res="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", defaultVal="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.bullet.service.base.api.LogLevel r1 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            java.lang.String r0 = ""
            r3.printLog(r2, r1, r0)
            return r4
        L6b:
            r4 = r5
            goto L49
        L6d:
            r5 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.core.BulletContextKt.LIZIZ(com.bytedance.ies.bullet.core.BulletContext):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[PHI: r5
      0x0071: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean), (r5v3 boolean), (r5v3 boolean) binds: [B:22:0x006e, B:13:0x002e, B:15:0x0032, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(com.bytedance.ies.bullet.core.BulletContext r6) {
        /*
            if (r6 == 0) goto L6d
            java.lang.String r2 = r6.getBid()
            if (r2 == 0) goto L6d
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r1 = r0.instance()
            java.lang.Class<com.bytedance.ies.bullet.core.kit.service.IBridgeService> r0 = com.bytedance.ies.bullet.core.kit.service.IBridgeService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r1 = r1.get(r2, r0)
            boolean r0 = r1 instanceof com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            if (r0 == 0) goto L6d
            com.bytedance.ies.bullet.core.kit.service.BaseBridgeService r1 = (com.bytedance.ies.bullet.core.kit.service.BaseBridgeService) r1
            if (r1 == 0) goto L6d
            boolean r0 = r1.useXBridge3()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L6d
            boolean r5 = r0.booleanValue()
        L2a:
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r6.getSchemaModelUnion()
            if (r0 == 0) goto L71
            com.bytedance.ies.bullet.service.schema.ISchemaData r3 = r0.LIZ
            if (r3 == 0) goto L71
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r2 = new com.bytedance.ies.bullet.service.sdk.param.BooleanParam
            java.lang.String r1 = "use_xbridge3"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r2.<init>(r3, r1, r0)
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L71
            boolean r4 = r0.booleanValue()
        L4b:
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "BulletContext.useXBride3: res="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", defaultVal="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.bullet.service.base.api.LogLevel r1 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            java.lang.String r0 = ""
            r3.printLog(r2, r1, r0)
            return r4
        L6d:
            r5 = 0
            if (r6 == 0) goto L71
            goto L2a
        L71:
            r4 = r5
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.core.BulletContextKt.LIZJ(com.bytedance.ies.bullet.core.BulletContext):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[PHI: r5
      0x0071: PHI (r5v1 boolean) = (r5v0 boolean), (r5v3 boolean), (r5v3 boolean), (r5v3 boolean) binds: [B:22:0x006e, B:13:0x002e, B:15:0x0032, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean useWebXBridge3(com.bytedance.ies.bullet.core.BulletContext r6) {
        /*
            if (r6 == 0) goto L6d
            java.lang.String r2 = r6.getBid()
            if (r2 == 0) goto L6d
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r1 = r0.instance()
            java.lang.Class<com.bytedance.ies.bullet.core.kit.service.IBridgeService> r0 = com.bytedance.ies.bullet.core.kit.service.IBridgeService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r1 = r1.get(r2, r0)
            boolean r0 = r1 instanceof com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            if (r0 == 0) goto L6d
            com.bytedance.ies.bullet.core.kit.service.BaseBridgeService r1 = (com.bytedance.ies.bullet.core.kit.service.BaseBridgeService) r1
            if (r1 == 0) goto L6d
            boolean r0 = r1.useWebXBridge3()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L6d
            boolean r5 = r0.booleanValue()
        L2a:
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r6.getSchemaModelUnion()
            if (r0 == 0) goto L71
            com.bytedance.ies.bullet.service.schema.ISchemaData r3 = r0.LIZ
            if (r3 == 0) goto L71
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r2 = new com.bytedance.ies.bullet.service.sdk.param.BooleanParam
            java.lang.String r1 = "use_xbridge3"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r2.<init>(r3, r1, r0)
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L71
            boolean r4 = r0.booleanValue()
        L4b:
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "BulletContext.useXBride3: res="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", defaultVal="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.bullet.service.base.api.LogLevel r1 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            java.lang.String r0 = ""
            r3.printLog(r2, r1, r0)
            return r4
        L6d:
            r5 = 1
            if (r6 == 0) goto L71
            goto L2a
        L71:
            r4 = r5
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.core.BulletContextKt.useWebXBridge3(com.bytedance.ies.bullet.core.BulletContext):boolean");
    }
}
