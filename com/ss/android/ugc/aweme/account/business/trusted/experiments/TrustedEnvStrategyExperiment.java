package com.ss.android.ugc.aweme.account.business.trusted.experiments;

import X.C800240VKp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class TrustedEnvStrategyExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(261));

    public static boolean LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva keva = (Keva) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_failed_time_");
        sb.append(uid);
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        if (j == 0) {
            return false;
        }
        return LIZJ(j);
    }

    public static void LIZLLL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva keva = (Keva) LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_failed_time_");
        sb.append(uid);
        keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
    }

    public static boolean LIZJ(long j) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis <= j) {
            return false;
        }
        C800240VKp compareTime = LIZ(j);
        C800240VKp c800240VKpLIZ = LIZ(jCurrentTimeMillis);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastTimeFormat = ");
        sb.append(compareTime);
        sb.append("  currentTimeFormat = ");
        sb.append(c800240VKpLIZ);
        AccountLog.LIZJ("TrustedEnvStrategy", StringBuilderCache.release(sb));
        if (jCurrentTimeMillis - j >= 86400000) {
            AccountLog.LIZJ("TrustedEnvStrategy", ">24h");
        } else {
            Intrinsics.checkNotNullParameter(compareTime, "compareTime");
            if (c800240VKpLIZ.LIZ == compareTime.LIZ && c800240VKpLIZ.LIZIZ == compareTime.LIZIZ && c800240VKpLIZ.LIZJ == compareTime.LIZJ) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                AccountLog.LIZJ("TrustedEnvStrategy", "<24h && one day");
                if (c800240VKpLIZ.LIZLLL < 13 || compareTime.LIZLLL >= 13) {
                    return true;
                }
            } else {
                if (compareTime.LIZLLL < 13) {
                    return false;
                }
                AccountLog.LIZJ("TrustedEnvStrategy", "<24h && over day");
                if (c800240VKpLIZ.LIZLLL >= 13) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    public static C800240VKp LIZ(long j) {
        ?? ListOf;
        try {
            String str = new SimpleDateFormat("yyyy:MM:dd:HH", Locale.getDefault()).format(new Date(j));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            ListOf = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                ListOf.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.tru1.exp4.tru2", "gforti", "java/lang/Exception", ProfileManager.VERSION);
            ListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 0, 0});
        }
        return new C800240VKp(((Number) ListOf.get(0)).intValue(), ((Number) ListOf.get(1)).intValue(), ((Number) ListOf.get(2)).intValue(), ((Number) ListOf.get(3)).intValue(), j);
    }
}
