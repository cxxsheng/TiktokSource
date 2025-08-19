package com.ss.android.ugc.aweme.poi.dcard;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DCardFreqControlManager {
    public static final Keva LIZ;
    public static final Lazy LIZIZ;
    public static long LIZJ;

    static {
        Keva repo = Keva.getRepo("dcard_freq_control_manager");
        LIZ = repo;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(788));
        LIZJ = repo.getLong("rules_saved_at", 0L);
    }

    public static void LIZJ(String key, List rules) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rules, "rules");
        Lazy lazy = LIZIZ;
        ((ConcurrentHashMap) lazy.getValue()).put(key, rules);
        Keva keva = LIZ;
        keva.storeString("rules_v2", FormatExtensionKtKt.toJSONString(lazy.getValue()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIZJ = jCurrentTimeMillis;
        keva.storeLong("rules_saved_at", jCurrentTimeMillis);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local rules update: ");
        Set setEntrySet = ((ConcurrentHashMap) lazy.getValue()).entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, ", ", null, null, 0, null, null, 62, null));
        ALog.i("DCardFreqControlManager", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0136  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1011710cKE LIZ(java.lang.String r21, X.C1011900cKX r22, boolean r23, java.util.List r24) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.dcard.DCardFreqControlManager.LIZ(java.lang.String, X.0cKX, boolean, java.util.List):X.0cKE");
    }
}
