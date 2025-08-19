package com.ss.android.ugc.aweme.playlet.preload;

import X.C1696070u82;
import X.C1696280u8N;
import Y.AConsumerS120S0100000_33;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletFeedFreeBtnPreload;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS31S2000000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes28.dex */
public final class FeedFreeBtnPreload {
    public static Disposable LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS331S0000000_33.get$arr$(746));
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static final LruCache<String, C1696070u82> LJ = new LruCache<>(3);

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("FeedFreeBtnPreload", msg);
    }

    public static void LIZJ(VideoItemParams videoItemParams) {
        Aweme aweme;
        String aid;
        ViewModel viewModelLIZIZ;
        Long longOrNull;
        String strLIZ;
        String strLJ;
        String strLJFF;
        if (!PlayletFeedFreeBtnPreload.LIZ() || videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aid = aweme.getAid()) == null) {
            return;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null && iAwemeServiceLJIJI.LJ(aweme)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playlet_");
            sb.append(videoItemParams.getEventType());
            String strRelease = StringBuilderCache.release(sb);
            if (TextUtils.equals(LIZJ, strRelease) && TextUtils.equals(LIZLLL, aid)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("source = ");
                sb2.append(strRelease);
                sb2.append("  aid = ");
                sb2.append(aid);
                sb2.append(" is loading return");
                LIZIZ(StringBuilderCache.release(sb2));
                return;
            }
            C1696070u82 c1696070u82 = LJ.get(aid);
            if (c1696070u82 != null && Intrinsics.areEqual(c1696070u82.LIZ, strRelease)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("source = ");
                sb3.append(strRelease);
                sb3.append("  aid = ");
                sb3.append(aid);
                sb3.append(" is cached return");
                LIZIZ(StringBuilderCache.release(sb3));
                return;
            }
            Disposable disposable = LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZJ = strRelease;
            LIZLLL = aid;
            IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
            String str = null;
            if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
                viewModelLIZIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZIZ(videoItemParams.fragment);
            } else {
                viewModelLIZIZ = null;
            }
            IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ2 = RecommendSeriesFlowVMService.LJIIIIZZ();
            if (iRecommondSeriesFlowVMServiceLJIIIIZZ2 != null && (strLJFF = iRecommondSeriesFlowVMServiceLJIIIIZZ2.LJFF(aweme.getSeriesId(), viewModelLIZIZ)) != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF);
            } else {
                longOrNull = null;
            }
            IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ3 = RecommendSeriesFlowVMService.LJIIIIZZ();
            if (iRecommondSeriesFlowVMServiceLJIIIIZZ3 != null) {
                strLIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ3.LIZ(aweme.getSeriesId(), viewModelLIZIZ);
            } else {
                strLIZ = null;
            }
            IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ4 = RecommendSeriesFlowVMService.LJIIIIZZ();
            if (iRecommondSeriesFlowVMServiceLJIIIIZZ4 != null) {
                strLJ = iRecommondSeriesFlowVMServiceLJIIIIZZ4.LJ(aweme.getSeriesId(), viewModelLIZIZ);
            } else {
                strLJ = null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("source = ");
            sb4.append(strRelease);
            sb4.append("  aid = ");
            sb4.append(aid);
            sb4.append(" preload free btn");
            LIZIZ(StringBuilderCache.release(sb4));
            C1696280u8N c1696280u8N = (C1696280u8N) LIZ.getValue();
            String seriesId = aweme.getSeriesId();
            long jLongValue = 0;
            long jMax = Math.max(0L, aweme.getSeriesCurrentEpisode() - 1);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            }
            GrantByStrategyConfig grantByStrategyConfig = aweme.grantByStrategyConfig;
            if (grantByStrategyConfig != null) {
                str = grantByStrategyConfig.grantStrategyType;
            }
            LIZIZ = C1696280u8N.LIZJ(c1696280u8N, seriesId, jMax, 2, 1, "preload", strRelease, 0, jLongValue, 0, str, 0, null, aweme.getSeriesCurrentEpisode(), 1, 0, aweme.getAid(), null, strLIZ, strLJ, null, null, null, null, 7929856).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS31S2000000_33(strRelease, aid, 2), 77), new AConsumerS120S0100000_33((Function1) new ALambdaS31S2000000_33(strRelease, aid, 3), 77));
            return;
        }
        LIZIZ("not charge return");
    }

    public static Aweme LIZ(String str, String str2) {
        Aweme aweme;
        String aid = null;
        if (str == null || str2 == null) {
            return null;
        }
        C1696070u82 c1696070u82 = LJ.get(str);
        if (c1696070u82 != null && Intrinsics.areEqual(c1696070u82.LIZ, str2)) {
            aweme = c1696070u82.LIZIZ;
        } else {
            aweme = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source = ");
        sb.append(str2);
        sb.append("  aid = ");
        sb.append(str);
        sb.append(" try get preload cache result = ");
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        LIZIZ(StringBuilderCache.release(sb));
        return aweme;
    }
}
