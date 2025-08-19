package com.ss.android.ugc.aweme.playlet.collect_guide;

import X.C1694520u5X;
import X.C1695870u7i;
import X.C784110Uic;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesCollectGuideExperiment;
import com.ss.ugc.aweme.ChargeStrategyStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStatusStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.text.SimpleDateFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* loaded from: classes28.dex */
public final class SeriesCollectGuideStrategy {
    public static Pair<String, Boolean> LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(704));
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(448));

    public static Keva LIZJ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZIZ() {
        return new SimpleDateFormat("yyyy_MM_dd").format(Long.valueOf(System.currentTimeMillis()));
    }

    public static boolean LJ() {
        long j = LIZJ().getLong("exit_mode_start_time", -1L);
        if (j < 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < SeriesCollectGuideExperiment.LIZ().LIZLLL() * 86400000) {
            return true;
        }
        LIZJ().storeLong("exit_mode_start_time", -1L);
        return false;
    }

    public static boolean LJFF(Aweme aweme) {
        String seriesId;
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_time_control_in_");
        sb.append(LIZIZ());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('_');
        if (aweme != null) {
            seriesId = aweme.getSeriesId();
        } else {
            seriesId = null;
        }
        sb2.append(seriesId);
        sb.append(StringBuilderCache.release(sb2));
        if (kevaLIZJ.getInt(StringBuilderCache.release(sb), 0) < SeriesCollectGuideExperiment.LIZ().LJFF()) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(VideoItemParams videoItemParams) {
        String eventType;
        Aweme aweme;
        String aid;
        SeriesStructV2 seriesStructV2;
        Integer num;
        SeriesStructV2 seriesStructV22;
        String seriesId;
        int iIntValue;
        long j;
        SeriesStructV2 seriesStructV23;
        SeriesStatsStruct seriesStatsStruct;
        long j2;
        SeriesStatsStruct seriesStatsStruct2;
        Integer num2;
        SeriesStructV2 seriesStructV24;
        SeriesStatusStruct seriesStatusStruct;
        ChargeStrategyStruct chargeStrategyStruct;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
            aweme = videoItemParams.getAweme();
        } else {
            eventType = null;
            aweme = null;
        }
        List list = (List) LIZLLL.getValue();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(list, aid) && AccountProxyService.userService().isLogin() && aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && (num = seriesStructV2.seriesType) != null && num.intValue() == 10 && ((seriesStructV22 = aweme.seriesInfo) == null || (chargeStrategyStruct = seriesStructV22.chargeStrategy) == null || chargeStrategyStruct.hasPaidEpisodes == 0)) {
            Set<String> set = C1695870u7i.LIZ;
            if (aweme == null || (seriesStructV24 = aweme.seriesInfo) == null || (seriesStatusStruct = seriesStructV24.status) == null || seriesStatusStruct.isCollected != 1) {
                Set<String> set2 = LIZJ;
                if (aweme != null) {
                    seriesId = aweme.getSeriesId();
                } else {
                    seriesId = null;
                }
                if (!CollectionsKt___CollectionsKt.contains(set2, seriesId)) {
                    if (aweme != null && (num2 = aweme.duration) != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (iIntValue > SeriesCollectGuideExperiment.LIZ().LJI() * 1000) {
                        if (C1695870u7i.LIZJ(aweme)) {
                            if (aweme != null) {
                                long jLIZIZ = C1695870u7i.LIZIZ(aweme);
                                SeriesStructV2 seriesStructV25 = aweme.seriesInfo;
                                if (seriesStructV25 != null && (seriesStatsStruct2 = seriesStructV25.stats) != null) {
                                    j2 = seriesStatsStruct2.updatedToEpisode;
                                } else {
                                    j2 = 1;
                                }
                                if (jLIZIZ == j2) {
                                    return false;
                                }
                            }
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (aweme != null && (seriesStructV23 = aweme.seriesInfo) != null && (seriesStatsStruct = seriesStructV23.stats) != null) {
                                j = seriesStatsStruct.lastAddedItemTime;
                            } else {
                                j = 0;
                            }
                            long j3 = jCurrentTimeMillis - (j * 1000);
                            if (j3 > 0 && j3 < SeriesCollectGuideExperiment.LIZ().LJ() * 86400000) {
                            }
                        }
                        if (!LJFF(aweme) && !LJ()) {
                            C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
                            if (!BottomActionReverseConfig.LIZIZ(aweme, 1, eventType, null) && !LiveOuterService.LLLLLLIL().LJLIIIL(aweme, eventType).booleanValue()) {
                                C1694520u5X c1694520u5X = C1694520u5X.LIZIZ;
                                if (!c1694520u5X.LJIIJJI(aweme) || c1694520u5X.LJI(aweme)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void LJI(String str, boolean z) {
        if (str == null) {
            return;
        }
        LIZIZ = new Pair<>(str, Boolean.valueOf(z));
    }

    public static int LIZLLL(VideoItemParams videoItemParams, boolean z) {
        Aweme aweme;
        SeriesStructV2 seriesStructV2;
        Integer num;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        if (!AccountProxyService.userService().isLogin()) {
            return SeriesButtonShowFailReasonCategories.NOT_LOGIN.getType();
        }
        if (aweme != null && aweme.isSeriesAweme() && (seriesStructV2 = aweme.seriesInfo) != null && (num = seriesStructV2.seriesType) != null && num.intValue() == 10) {
            if (z) {
                if (!LIZ(videoItemParams)) {
                    return SeriesButtonShowFailReasonCategories.NOT_SHOW_WHEN_SHOW_TIME.getType();
                }
                return SeriesButtonShowFailReasonCategories.SHOW.getType();
            }
            return SeriesButtonShowFailReasonCategories.NOT_IN_SHOW_TIME.getType();
        }
        return SeriesButtonShowFailReasonCategories.NOT_SERIES_VIDEO.getType();
    }
}
