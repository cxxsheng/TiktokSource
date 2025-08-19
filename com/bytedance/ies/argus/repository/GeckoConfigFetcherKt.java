package com.bytedance.ies.argus.repository;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes26.dex */
public final class GeckoConfigFetcherKt {
    public static final void LIZIZ(ArgusConfigManager argusConfigManager, ArgusConfigType configType) {
        Intrinsics.checkNotNullParameter(argusConfigManager, "<this>");
        Intrinsics.checkNotNullParameter(configType, "configType");
        BuildersKt__Builders_commonKt.launch$default(ArgusConfigManager.LIZJ(), null, null, new GeckoConfigFetcherKt$asyncFetchOfflineConfig$1(configType, argusConfigManager, null), 3, null);
    }

    public static final void LIZ(ArgusConfigManager argusConfigManager, ArgusConfigType configType, boolean z) {
        Intrinsics.checkNotNullParameter(argusConfigManager, "<this>");
        Intrinsics.checkNotNullParameter(configType, "configType");
        argusConfigManager.getClass();
        BuildersKt__Builders_commonKt.launch$default(ArgusConfigManager.LIZJ(), null, null, new GeckoConfigFetcherKt$asyncFetchCdnConfig$1(z, configType, argusConfigManager, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010e A[Catch: Exception -> 0x02bf, TryCatch #0 {Exception -> 0x02bf, blocks: (B:3:0x0060, B:6:0x0073, B:7:0x0076, B:9:0x007d, B:11:0x009e, B:23:0x010e, B:25:0x0112, B:27:0x0116, B:29:0x0121, B:55:0x015f, B:41:0x0140, B:42:0x0143, B:32:0x0126, B:13:0x00a4, B:15:0x00b7, B:16:0x00f6, B:18:0x00fa, B:20:0x0100, B:22:0x0107, B:33:0x012e), top: B:86:0x0060, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014c A[Catch: Exception -> 0x01db, TryCatch #3 {Exception -> 0x01db, blocks: (B:46:0x0147, B:48:0x014c, B:53:0x0159), top: B:91:0x0147 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0152  */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r23v0, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.bytedance.ies.argus.repository.ArgusConfigManager r26, com.bytedance.ies.argus.repository.ArgusConfigType r27, com.bytedance.ies.argus.repository.ArgusGeckoFetchType r28, com.bytedance.ies.argus.api.interfaces.ArgusGeckoResponse r29) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.argus.repository.GeckoConfigFetcherKt.LIZJ(com.bytedance.ies.argus.repository.ArgusConfigManager, com.bytedance.ies.argus.repository.ArgusConfigType, com.bytedance.ies.argus.repository.ArgusGeckoFetchType, com.bytedance.ies.argus.api.interfaces.ArgusGeckoResponse):void");
    }
}
