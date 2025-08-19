package com.ss.android.ugc.aweme.xiaoyi;

import X.C439140H3t;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xiaoyi.experiment.CountFixExperiment;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS44S0000100_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DonationInfoStore {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(919));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static long LIZJ() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        if (((Boolean) CountFixExperiment.LIZ.getValue()).booleanValue()) {
            calendar.set(13, 0);
            calendar.set(14, 0);
        } else {
            calendar.set(13, 0);
        }
        long timeInMillis = calendar.getTimeInMillis();
        C439140H3t.LIZ(new ALambdaS44S0000100_4(timeInMillis, 6));
        return timeInMillis;
    }

    public static int LJ() {
        long j = LIZ().getLong("total_count_date", 0L);
        C439140H3t.LIZ(new ALambdaS44S0000100_4(j, 7));
        if (j < LIZJ()) {
            return 0;
        }
        return LIZ().getInt("total_count", 0);
    }

    public static int LIZIZ(FeatureType featureType) {
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(featureType.getTypeKey());
        sb.append("_count_date");
        if (kevaLIZ.getLong(StringBuilderCache.release(sb), 0L) < LIZJ()) {
            return 0;
        }
        Keva kevaLIZ2 = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(featureType.getTypeKey());
        sb2.append("_count");
        return kevaLIZ2.getInt(StringBuilderCache.release(sb2), 0);
    }

    public static int LIZLLL(FeatureType featureType) {
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(featureType.getTypeKey());
        sb.append("_count_date");
        if (kevaLIZ.getLong(StringBuilderCache.release(sb), 0L) < LIZJ()) {
            return 3;
        }
        Keva kevaLIZ2 = LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(featureType.getTypeKey());
        sb2.append("_count");
        return 3 - kevaLIZ2.getInt(StringBuilderCache.release(sb2), 0);
    }
}
