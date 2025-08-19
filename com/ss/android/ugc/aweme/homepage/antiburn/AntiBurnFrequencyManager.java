package com.ss.android.ugc.aweme.homepage.antiburn;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.main.experiment.AntiBurnTimeoutGrayExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AntiBurnFrequencyManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(649));

    public static Pair LIZ(String str) {
        Lazy lazy = LIZ;
        return new Pair(Long.valueOf(((Keva) lazy.getValue()).getLong(LIZJ(str, "last_begin_timestamp"), 0L)), Integer.valueOf(((Keva) lazy.getValue()).getInt(LIZJ(str, "reduce_count"), 0)));
    }

    public static boolean LIZIZ(String tabPosition) {
        Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Pair pairLIZIZ = AntiBurnTimeoutGrayExp.LIZIZ(tabPosition);
        boolean z = false;
        if (pairLIZIZ == null) {
            return false;
        }
        int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
        int iIntValue2 = ((Number) pairLIZIZ.getSecond()).intValue();
        Pair pairLIZ = LIZ(tabPosition);
        long jLongValue = ((Number) pairLIZ.getFirst()).longValue();
        int iIntValue3 = ((Number) pairLIZ.getSecond()).intValue();
        if (jLongValue == 0) {
            ALog.i("AntiBurnFrequencyManager", "isOverLimit: false, lastBeginTimestamp = 0");
            return false;
        }
        if (jCurrentTimeMillis - jLongValue >= iIntValue * 1000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isOverLimit: false, currentTime:");
            sb.append(jCurrentTimeMillis);
            sb.append(" - lastBeginTimestamp");
            sb.append(jLongValue);
            sb.append(" >= duration");
            sb.append(iIntValue);
            ALog.i("AntiBurnFrequencyManager", StringBuilderCache.release(sb));
            return false;
        }
        if (iIntValue3 >= iIntValue2) {
            z = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isOverLimit: ");
        sb2.append(z);
        sb2.append(", reduceCount:");
        sb2.append(iIntValue3);
        sb2.append(", limitCount:");
        sb2.append(iIntValue2);
        ALog.i("AntiBurnFrequencyManager", StringBuilderCache.release(sb2));
        return z;
    }

    public static void LIZLLL(String tabPosition) {
        Intrinsics.checkNotNullParameter(tabPosition, "tabPosition");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Pair pairLIZIZ = AntiBurnTimeoutGrayExp.LIZIZ(tabPosition);
        if (pairLIZIZ == null) {
            return;
        }
        int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
        Pair pairLIZ = LIZ(tabPosition);
        long jLongValue = ((Number) pairLIZ.getFirst()).longValue();
        int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
        if (jCurrentTimeMillis - jLongValue >= iIntValue * 1000) {
            Lazy lazy = LIZ;
            ((Keva) lazy.getValue()).storeLong(LIZJ(tabPosition, "last_begin_timestamp"), jCurrentTimeMillis);
            ((Keva) lazy.getValue()).storeInt(LIZJ(tabPosition, "reduce_count"), 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordReduceGray: new count, lastBeginTimestamp = ");
            sb.append(jCurrentTimeMillis);
            sb.append(", reduceCount = 1");
            ALog.i("AntiBurnFrequencyManager", StringBuilderCache.release(sb));
            return;
        }
        int i = iIntValue2 + 1;
        ((Keva) LIZ.getValue()).storeInt(LIZJ(tabPosition, "reduce_count"), i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recordReduceGray: increase count, lastBeginTimestamp = ");
        sb2.append(jLongValue);
        sb2.append(", reduceCount = ");
        sb2.append(i);
        ALog.i("AntiBurnFrequencyManager", StringBuilderCache.release(sb2));
    }

    public static String LIZJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
