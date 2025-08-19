package com.ss.android.ugc.aweme.feed.widget.entertip;

import X.C1EWD;
import X.C410370FwG;
import X.C920460Zx3;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AutoEnterFreqControlUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(875));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(874));

    public static String LIZLLL(VHPreviewContext vHPreviewContext, Aweme aweme) {
        String str;
        List<String> listLIZJ = LiveAutoEnterUtils.LIZ(vHPreviewContext, aweme).LIZJ();
        if (listLIZJ == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) == null) {
            return "";
        }
        return str;
    }

    public static C920460Zx3 LIZJ(VHPreviewContext vHPreviewContext, Aweme aweme) {
        if (!(!C410370FwG.LIZ((List) LiveAutoEnterUtils.LIZJ.getValue()))) {
            return (C920460Zx3) LIZ.getValue();
        }
        C920460Zx3 c920460Zx3LIZLLL = LiveAutoEnterUtils.LIZ(vHPreviewContext, aweme).LIZLLL();
        if (c920460Zx3LIZLLL == null) {
            return new C920460Zx3();
        }
        return c920460Zx3LIZLLL;
    }

    public static void LIZIZ(String kevaExtra, String message) {
        Intrinsics.checkNotNullParameter(kevaExtra, "kevaExtra");
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear trigger record by ");
        sb.append(message);
        C1EWD.LIZJ(3, "AutoEnterFreqControlUtils", StringBuilderCache.release(sb));
        Lazy lazy = LIZIZ;
        Keva keva = (Keva) lazy.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("auto_enter_freq_trigger_count");
        sb2.append(kevaExtra);
        keva.storeInt(StringBuilderCache.release(sb2), 0);
        Keva keva2 = (Keva) lazy.getValue();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("auto_enter_last_freq_trigger_time");
        sb3.append(kevaExtra);
        keva2.storeLong(StringBuilderCache.release(sb3), 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c4 A[PHI: r4 r6
      0x00c4: PHI (r4v3 long) = (r4v2 long), (r4v4 long) binds: [B:14:0x00c1, B:10:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x00c4: PHI (r6v4 long) = (r6v3 long), (r6v5 long) binds: [B:14:0x00c1, B:10:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r10, com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            X.0Zx3 r7 = LIZJ(r10, r11)
            boolean r0 = r7.LIZLLL()
            r8 = 1
            if (r0 != 0) goto Lc
            return r8
        Lc:
            java.lang.String r3 = LIZLLL(r10, r11)
            kotlin.Lazy r6 = com.ss.android.ugc.aweme.feed.widget.entertip.AutoEnterFreqControlUtils.LIZIZ
            java.lang.Object r2 = r6.getValue()
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "auto_enter_freq_trigger_count"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            int r10 = r2.getInt(r1, r0)
            r9 = 1000(0x3e8, float:1.401E-42)
            r4 = 0
            if (r10 == 0) goto Lc6
            java.lang.String r2 = "auto_enter_last_freq_trigger_time"
            if (r10 == r8) goto L9c
            java.lang.Object r1 = r6.getValue()
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            long r4 = r1.getLong(r0, r4)
            long r6 = r7.LIZ()
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = (long) r9
            long r2 = r2 / r0
            long r2 = r2 - r4
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 < 0) goto Lc4
        L5e:
            java.lang.StringBuilder r11 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canAutoEnter("
            r11.append(r0)
            r11.append(r8)
            java.lang.String r0 = "). count = "
            r11.append(r0)
            r11.append(r10)
            java.lang.String r0 = ", lastTime = "
            r11.append(r0)
            r11.append(r4)
            java.lang.String r0 = ", threshold = "
            r11.append(r0)
            r11.append(r6)
            java.lang.String r0 = ", duration = "
            r11.append(r0)
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = (long) r9
            long r2 = r2 / r0
            long r2 = r2 - r4
            r11.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r11)
            r1 = 3
            java.lang.String r0 = "AutoEnterFreqControlUtils"
            X.C1EWD.LIZJ(r1, r0, r2)
            return r8
        L9c:
            java.lang.Object r1 = r6.getValue()
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            long r4 = r1.getLong(r0, r4)
            long r6 = r7.LIZIZ()
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = (long) r9
            long r2 = r2 / r0
            long r2 = r2 - r4
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 < 0) goto Lc4
            goto L5e
        Lc4:
            r8 = 0
            goto L5e
        Lc6:
            r6 = 0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.entertip.AutoEnterFreqControlUtils.LIZ(com.bytedance.livesdk.preview.viewmodel.VHPreviewContext, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static boolean LJ(String kevaExtra, String message) {
        Intrinsics.checkNotNullParameter(kevaExtra, "kevaExtra");
        Intrinsics.checkNotNullParameter(message, "message");
        Lazy lazy = LIZIZ;
        Keva keva = (Keva) lazy.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto_enter_freq_trigger_count");
        sb.append(kevaExtra);
        int i = keva.getInt(StringBuilderCache.release(sb), 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("trigger freq control by ");
        sb2.append(message);
        sb2.append(", current count: ");
        int i2 = i + 1;
        sb2.append(i2);
        C1EWD.LIZJ(3, "AutoEnterFreqControlUtils", StringBuilderCache.release(sb2));
        Keva keva2 = (Keva) lazy.getValue();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("auto_enter_freq_trigger_count");
        sb3.append(kevaExtra);
        keva2.storeInt(StringBuilderCache.release(sb3), i2);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Keva keva3 = (Keva) lazy.getValue();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("auto_enter_last_freq_trigger_time");
        sb4.append(kevaExtra);
        keva3.storeLong(StringBuilderCache.release(sb4), jCurrentTimeMillis);
        if (i == 0) {
            return false;
        }
        return true;
    }
}
