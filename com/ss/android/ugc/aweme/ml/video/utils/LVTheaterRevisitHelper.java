package com.ss.android.ugc.aweme.ml.video.utils;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.longvideo.RevisitGuide;
import com.ss.android.ugc.aweme.ml.video.ab.LVideoRevisitGuideExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes45.dex */
public final class LVTheaterRevisitHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(766));

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static boolean LIZ(RevisitGuide revisitGuide) {
        if (!((Boolean) LVideoRevisitGuideExp.LIZ.getValue()).booleanValue() || revisitGuide == null || !revisitGuide.LIZLLL()) {
            return false;
        }
        int i = LIZIZ().getInt("revisit_count", 0);
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZIZ().getLong("revisit_timestamp", 0L);
        if (i >= revisitGuide.LIZJ() || jCurrentTimeMillis <= revisitGuide.LJ() * 1000) {
            return false;
        }
        return true;
    }
}
