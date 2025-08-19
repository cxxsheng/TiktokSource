package com.ss.android.ugc.aweme.feed;

import X.AbstractC1398310mNm;
import X.C1398300mNl;
import X.C1398320mNn;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AwemeStatsReportDiskCache {
    public static int LIZ = -2;
    public static long LIZIZ = -2;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(284));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(271));

    public static Keva LIZ() {
        return (Keva) LIZJ.getValue();
    }

    public static void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        LIZ().storeString("play_time", str);
    }

    public static void LIZJ(Long l) {
        if (l != null) {
            l.longValue();
            LIZIZ = l.longValue();
            LIZ().storeLong("progress", l.longValue());
        }
    }

    public static void LIZLLL(AbstractC1398310mNm progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        if (progress instanceof C1398320mNn) {
            LIZ().storeLong("AWE_LAST_VIDEO_PRE_MAX_PROGRESS", 0L);
        } else {
            if (progress instanceof C1398300mNl) {
                LIZ().storeLong("AWE_LAST_VIDEO_PRE_MAX_PROGRESS", Math.max(LIZ().getLong("AWE_LAST_VIDEO_PRE_MAX_PROGRESS", -2L), ((C1398300mNl) progress).LIZ));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
