package com.bytedance.ies.security.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("seclink_preload")
/* loaded from: classes.dex */
public final class SeclinkPreload {

    @Group(isDefault = true)
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SeclinkPreload$value$2) new Function0<List<? extends String>>() { // from class: com.bytedance.ies.security.settings.SeclinkPreload$value$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[PHI: r2
          0x0033: PHI (r2v4 java.lang.String[]) = (r2v5 java.lang.String[]), (r2v7 java.lang.String[]) binds: [B:9:0x002c, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.util.List<? extends java.lang.String> invoke() {
            /*
                r7 = this;
                java.lang.String r0 = "ab_repo_cold_boot"
                X.01Uv r6 = X.C385001Uv.LJ(r0)
                java.lang.String[] r5 = com.bytedance.ies.security.settings.SeclinkPreload.LIZ
                java.lang.String r0 = "ExpGroup1"
                boolean r0 = com.ss.android.ugc.aweme.ab_launch_snapshot.core.ABLSController.LIZ(r0)
                if (r0 != 0) goto L35
                X.02EL r2 = X.C02EL.LJFF()
                boolean r0 = r6.LIZIZ
                r0 = r0 ^ 1
                java.lang.String r1 = "seclink_preload"
                java.lang.String[] r2 = r2.LJIIJJI(r1, r0)
                if (r2 != 0) goto L33
                X.02EL r0 = X.C02EL.LJFF()
                boolean r0 = r0.LJIILL(r1)
                if (r0 != 0) goto L2e
                r2 = r5
            L2c:
                if (r2 != 0) goto L33
            L2e:
                java.util.List r0 = kotlin.collections.ArraysKt.toList(r5)
                return r0
            L33:
                r5 = r2
                goto L2e
            L35:
                boolean r0 = r6.LIZIZ
                java.lang.String r4 = "com/bytedance/ies/security/settings/SeclinkPreload"
                if (r0 == 0) goto L42
                com.bytedance.keva.Keva r0 = r6.LIZ
                java.lang.String[] r2 = r0.getStringArray(r4, r5)
                goto L2c
            L42:
                java.util.Map<java.lang.String, java.lang.String[]> r3 = X.C385001Uv.LJIIJ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = r6.LIZJ
                r1.append(r0)
                r1.append(r4)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3
                java.lang.Object r0 = r3.get(r0)
                if (r0 == 0) goto L73
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = r6.LIZJ
                r1.append(r0)
                r1.append(r4)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.Object r2 = r3.get(r0)
                java.lang.Object[] r2 = (java.lang.Object[]) r2
                goto L2c
            L73:
                com.bytedance.keva.Keva r0 = r6.LIZ
                java.lang.String[] r2 = r0.getStringArray(r4, r5)
                if (r2 == 0) goto L2e
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = r6.LIZJ
                r1.append(r0)
                r1.append(r4)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r3.put(r0, r2)
                goto L2c
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.security.settings.SeclinkPreload$value$2.invoke():java.lang.Object");
        }
    });
}
