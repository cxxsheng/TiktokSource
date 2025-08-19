package com.ss.android.ugc.aweme.recall;

import X.C1502405nf;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RecallPersonalRecommendStrategy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS298S0000000_2.get$arr$(168));

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZ(RecallPersonalRecommendScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i = C1502405nf.LIZ[scene.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public static void LIZLLL(RecallPersonalRecommendScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C1502405nf.LIZ[scene.ordinal()] == 1 && RecallPersonalRecommendExperiment.LIZ()) {
            LIZIZ().storeInt("already_recall_times", LIZIZ().getInt("already_recall_times", 0) + 1);
            LIZIZ().storeLong("last_recall_time", System.currentTimeMillis());
        }
    }

    public static boolean LIZJ(RecallPersonalRecommendScene... scenes) {
        int i;
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return false;
        }
        for (RecallPersonalRecommendScene recallPersonalRecommendScene : scenes) {
            int i2 = C1502405nf.LIZ[recallPersonalRecommendScene.ordinal()];
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (RecallPersonalRecommendExperiment.LIZ() && (i = LIZIZ().getInt("already_recall_times", 0)) < RecallPersonalRecommendExperiment.LIZIZ().LIZIZ()) {
                long jLJI = RecallPersonalRecommendExperiment.LIZIZ().LJI() * 60 * 60 * 1000;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = LIZIZ().getLong("last_recall_time", 0L);
                if (jCurrentTimeMillis - j > jLJI) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Recall: times[");
                    sb.append(i + 1);
                    sb.append("], now[");
                    sb.append(jCurrentTimeMillis);
                    sb.append("], lastRecall[");
                    sb.append(j);
                    sb.append("], validPeriod[");
                    sb.append(jLJI);
                    sb.append(']');
                    CrashlyticsWrapper.log("RecallPersonalRecommend", StringBuilderCache.release(sb));
                    return true;
                }
            }
        }
        return false;
    }
}
