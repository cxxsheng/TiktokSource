package com.bytedance.ies.bullet.prefetchv2;

import X.InterfaceC1530320poh;

/* loaded from: classes26.dex */
public final class InternalConfigLoader implements InterfaceC1530320poh {
    public static final InternalConfigLoader LIZ = new InternalConfigLoader();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.ies.bullet.prefetchv2.PrefetchConfig LIZIZ(final android.net.Uri r18, final java.lang.String r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.prefetchv2.InternalConfigLoader.LIZIZ(android.net.Uri, java.lang.String):com.bytedance.ies.bullet.prefetchv2.PrefetchConfig");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.bullet.prefetchv2.PrefetchConfig LIZ(final android.net.Uri r4, final java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            java.lang.String r0 = "pageUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "targetBid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.ies.bullet.core.BulletEnv$Companion r0 = com.bytedance.ies.bullet.core.BulletEnv.Companion
            com.bytedance.ies.bullet.core.BulletEnv r0 = r0.getInstance()
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L27
            java.lang.String r0 = "__dev"
            java.lang.String r1 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r4, r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L27
            com.bytedance.ies.bullet.prefetchv2.PrefetchConfig r0 = LIZIZ(r4, r5)
            return r0
        L27:
            if (r6 == 0) goto L34
            com.bytedance.ies.bullet.prefetchv2.ConfigCache r0 = com.bytedance.ies.bullet.prefetchv2.ConfigCache.INSTANCE
            r0.getClass()
            com.bytedance.ies.bullet.prefetchv2.PrefetchConfig r2 = com.bytedance.ies.bullet.prefetchv2.ConfigCache.LIZ(r6)
            if (r2 != 0) goto L3a
        L34:
            com.bytedance.ies.bullet.prefetchv2.ConfigCache r0 = com.bytedance.ies.bullet.prefetchv2.ConfigCache.INSTANCE
            com.bytedance.ies.bullet.prefetchv2.PrefetchConfig r2 = r0.getBySchemaUri(r4)
        L3a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "configCache: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1530300pof.LIZ(r0)
            if (r2 == 0) goto L68
            java.lang.String r0 = "memory"
            r2.LIZIZ = r0
            kotlin.jvm.internal.ALambdaS207S1100000_31 r1 = new kotlin.jvm.internal.ALambdaS207S1100000_31
            r0 = 15
            r1.<init>(r2, r6, r0)
            X.C1532070prW.LIZ(r1)
            com.bytedance.ies.bullet.prefetchv2.PrefetchV2 r1 = com.bytedance.ies.bullet.prefetchv2.PrefetchV2.INSTANCE
            X.0pog r0 = new X.0pog
            r0.<init>()
            r1.executeInWorker$anniex_release(r0)
            return r2
        L68:
            com.bytedance.ies.bullet.prefetchv2.PrefetchConfig r0 = LIZIZ(r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.prefetchv2.InternalConfigLoader.LIZ(android.net.Uri, java.lang.String, java.lang.String):com.bytedance.ies.bullet.prefetchv2.PrefetchConfig");
    }
}
