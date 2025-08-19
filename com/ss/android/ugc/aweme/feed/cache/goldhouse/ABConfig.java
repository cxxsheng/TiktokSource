package com.ss.android.ugc.aweme.feed.cache.goldhouse;

import O.O;
import X.C13WO;
import X.C448401i3;
import X.C448501i4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ABConfig {
    public static final ABConfig LIZ = new ABConfig();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static final Lazy LJIILJJIL;
    public static final Lazy LJIILL;
    public static final Lazy LJIILLIIL;
    public static final Lazy LJIIZILJ;
    public static final Lazy LJIJ;
    public static final Lazy LJIJI;
    public static final Lazy LJIJJ;
    public static final Lazy LJIJJLI;
    public static final Lazy LJIL;
    public static final Lazy LJJ;
    public static final Lazy LJJI;
    public static final Lazy LJJIFFI;
    public static final Lazy LJJII;
    public static final Lazy LJJIII;
    public static final Lazy LJJIIJ;
    public static final Lazy LJJIIJZLJL;
    public static final Lazy LJJIIZ;
    public static final Lazy LJJIIZI;
    public static final Lazy LJJIJ;
    public static final Lazy LJJIJIIJI;
    public static final Lazy LJJIJIIJIL;
    public static final Lazy LJJIJIL;
    public static final Lazy LJJIJL;
    public static final Lazy LJJIJLIJ;
    public static final Lazy LJJIL;
    public static final Lazy LJJIZ;
    public static final Lazy LJJJ;
    public static final Lazy LJJJI;
    public static final Lazy LJJJIL;
    public static final Lazy LJJJJ;
    public static final Lazy LJJJJI;
    public static final Lazy LJJJJIZL;
    public static final Lazy LJJJJJ;

    @ABKey("gold_house_content_evaluate_config")
    public static final class GoldenHouseContentEvaluateConfigExp {

        @Group(isDefault = true, value = "使用默认值")
        public static final C448401i3 LIZ = new C448401i3("golden_house", new Integer[]{0, 0, 1});
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ABConfig$GoldenHouseContentEvaluateConfigExp$config$2) new Function0<C448401i3>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$GoldenHouseContentEvaluateConfigExp$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C448401i3 invoke() {
                ABManager aBManager = ABManager.getInstance();
                C448401i3 c448401i3 = ABConfig.GoldenHouseContentEvaluateConfigExp.LIZ;
                C448401i3 c448401i32 = (C448401i3) aBManager.getValueSafely(true, "gold_house_content_evaluate_config", 31744, C448401i3.class, c448401i3);
                if (c448401i32 == null) {
                    C448401i3 c448401i33 = ABConfig.GoldenHouseContentEvaluateConfigExp.LIZ;
                    return c448401i3;
                }
                return c448401i32;
            }
        });
    }

    @ABKey("gold_house_timeless_evaluate_config")
    public static final class GoldenHouseTimelessEvaluateConfigExp {

        @Group(isDefault = true, value = "使用默认值")
        public static final C448501i4 LIZ = new C448501i4("golden_house_timeless", new Integer[]{0, 0, 1});
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ABConfig$GoldenHouseTimelessEvaluateConfigExp$config$2) new Function0<C448501i4>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$GoldenHouseTimelessEvaluateConfigExp$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C448501i4 invoke() {
                ABManager aBManager = ABManager.getInstance();
                C448501i4 c448501i4 = ABConfig.GoldenHouseTimelessEvaluateConfigExp.LIZ;
                C448501i4 c448501i42 = (C448501i4) aBManager.getValueSafely(true, "gold_house_timeless_evaluate_config", 31744, C448501i4.class, c448501i4);
                if (c448501i42 == null) {
                    C448501i4 c448501i43 = ABConfig.GoldenHouseTimelessEvaluateConfigExp.LIZ;
                    return c448501i4;
                }
                return c448501i42;
            }
        });
    }

    public static int LIZ() {
        return ((Number) LJJIII.getValue()).intValue();
    }

    public static int LIZIZ() {
        return ((Number) LJ.getValue()).intValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LJIILLIIL.getValue()).booleanValue();
    }

    public static boolean LIZLLL() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static int LJ() {
        return ((Number) LJJJJIZL.getValue()).intValue();
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$goldHouseEnabled$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "gold_house_is_enabled", 31744, false);
                C13WO.LIZ("------------------------------------------------AB-goldHouseEnabled:" + booleanValue);
                return Boolean.valueOf(booleanValue);
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$indexCanBePreloadInFeed$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_index_can_be_preloaded_in_feed", 31744, 6);
                C13WO.LIZ("------------------------------------------------AB-indexCanBePreloadInFeed:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$pullType$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_pull_type", 31744, 16);
                C13WO.LIZ("------------------------------------------------AB-pullType:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$fetchCount$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_fetch_count", 31744, 9);
                C13WO.LIZ("------------------------------------------------AB-fetchCount:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$expiredTime$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                long longValue = ABManager.getInstance().getLongValue(true, "gold_house_expired_days", 31744, 3L);
                C13WO.LIZ("------------------------------------------------AB-expiredTime:" + longValue);
                return Long.valueOf(TimeUnit.DAYS.toMillis(longValue));
            }
        });
        LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$prepareWaitDuration$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                long longValue = ABManager.getInstance().getLongValue(true, "gold_house_prepare_wait_duration", 31744, 3L);
                C13WO.LIZ("------------------------------------------------AB-prepareWaitDuration:" + longValue);
                return Long.valueOf(TimeUnit.SECONDS.toMillis(longValue));
            }
        });
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$prepareWaitCount$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_prepare_wait_count", 31744, 3);
                C13WO.LIZ("------------------------------------------------AB-prepareWaitCount:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$loadMoreWaitDuration$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "gold_house_load_more_wait_duration", 31744, 10L));
            }
        });
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$wifiOnly$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gold_house_cache_wifi_only", 31744, false));
            }
        });
        LJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$initBgPreload$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gold_house_init_open", 31744, true));
            }
        });
        LJIIJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Float>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$blockRate$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(ABManager.getInstance().getFloatValue(true, "gold_house_block_rate", 31744, 0.0f));
            }
        });
        LJIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$bufferingTimeOutTriggerInterval$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(ABManager.getInstance().getLongValue(true, "gold_house_buffering_block_time_trigger_interval", 31744, 2L));
            }
        });
        LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$blockWaitDuration$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(TimeUnit.SECONDS.toMillis(ABManager.getInstance().getLongValue(true, "gold_house_block_wait_duration", 31744, 3L)));
            }
        });
        LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$disableLoadingTimeLimit$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "gold_house_disable_load_time", 31744, 10));
            }
        });
        LJIILL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$connectionType$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "gold_house_connection_type", 31744, 2));
            }
        });
        LJIILLIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$getHighDefinitionVideo$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gold_house_hd_video", 31744, true));
            }
        });
        LJIIZILJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$openForwardPreload$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gold_house_open_forward_preload", 31744, false));
            }
        });
        LJIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$disableWeakNetJudge$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "gold_house_skip_weak_net_judge", 31744, false));
            }
        });
        LJIJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$minRemovedLongVideoDuration$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(TimeUnit.SECONDS.toMillis(ABManager.getInstance().getLongValue(true, "gold_house_min_removed_long_video_duration", 31744, 1800L)));
            }
        });
        LJIJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$minOfflineRemovedLongVideoDuration$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                return Long.valueOf(TimeUnit.SECONDS.toMillis(ABManager.getInstance().getLongValue(true, "offline_min_removed_long_video_duration", 31744, 1800L)));
            }
        });
        LJIJJLI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$indexCanBeStartSafetyCheck$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "offline_mode_index_can_be_start_safety_check", 31744, 8);
                C13WO.LIZ("------------------------------------------------AB-IndexCanBeStartSafetyCheckExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$negativeAvoidance$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "negative_avoidance_ab", 31744, true);
                C13WO.LIZ("------------------------------------------------AB-NegativeAvoidanceExp:" + booleanValue);
                return Boolean.valueOf(booleanValue);
            }
        });
        LJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$indexCanBeCommentVerify$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "offline_mode_index_can_be_comment_verify", 31744, 10);
                C13WO.LIZ("------------------------------------------------AB-IndexCanBeStartSafetyCheckExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$unitSize$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "golden_house_unit_size", 31744, 9);
                C13WO.LIZ("------------------------------------------------AB-unitRleaseSizekExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJIFFI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$releaseByAwemeCnt$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "golden_house_release_by_aweme_cnt", 31744, -1);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseReleaseOpt:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$fixLoadmoreAnimator$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "golden_house_fix_loadmore_anim", 31744, true);
                C13WO.LIZ("------------------------------------------------AB-fixLoadmoreAnimator:" + booleanValue);
                return Boolean.valueOf(booleanValue);
            }
        });
        LJJIII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$cancelDashCheck$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "golden_house_cancel_dash_check", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-golden_house_cancel_dash_check:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJIIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$releaseByContinuousWeakNetCnt$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "golden_house_release_by_weak_net_cnt", 31744, -1);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseReleaseContinuousWeakNetCnt:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$continuousWeakNetSpeed$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "golden_house_release_by_weak_net_speed", 31744, -1);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseContinuousWeakNetSpeed:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$optClear$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "golden_house_clear_opt", 31744, false);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseClearOpt:" + booleanValue);
                return Boolean.valueOf(booleanValue);
            }
        });
        LJJIIZI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$appendMinCount$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_append_min_count", 31744, 6);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseAppendMinCountExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$fixInsertFail$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "gold_house_fix_insert_fail", 31744, false);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseFixInsertFailExp:" + booleanValue);
                return Boolean.valueOf(booleanValue);
            }
        });
        LJJIJIIJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$fixLoadmoreAnimatorV2$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "golden_house_fix_loadmore_anim_v2", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseFixLoadmoreAnimV2:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$appendCountFromAi$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_append_from_ai", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseAppendFromAiExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJIJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$releaseFailPortrait$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                String stringValue = ABManager.getInstance().getStringValue(true, "gold_house_release_fail_portrait", 31744, "");
                C13WO.LIZ(O.C("------------------------------------------------AB-GoldenHouseReleaseFailPortraitExp:", stringValue));
                return stringValue;
            }
        });
        LJJIJL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Float>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$releaseFailPortraitTriggerScore$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                float floatValue = ABManager.getInstance().getFloatValue(true, "gold_house_release_fail_portrait_score", 31744, -1.0f);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseReleaseFailPortraitScoreExp:" + floatValue);
                return Float.valueOf(floatValue);
            }
        });
        LJJIJLIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$expiredTimeFromAi$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_expired_time_from_ai", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-AiExpiredTimeExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$expiredForceTimeStamp$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() throws ParseException {
                long time;
                Date date;
                String stringValue = ABManager.getInstance().getStringValue(true, "gold_house_expired_time_force", 31744, "");
                C13WO.LIZ(O.C("------------------------------------------------AB-ExpiredTimeForceExp:", stringValue));
                try {
                    date = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.getDefault()).parse(stringValue);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.gol2.ABConfig$expiredForceTimeStamp$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (date != null) {
                    time = date.getTime();
                } else {
                    time = -1;
                }
                return Long.valueOf(time);
            }
        });
        LJJIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$expiredTimeDuration$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                long longValue = ABManager.getInstance().getLongValue(true, "gold_house_expired_duration", 31744, 259200000L);
                C13WO.LIZ("------------------------------------------------AB-ExpiredTimeDurationExp:" + longValue);
                return Long.valueOf(longValue);
            }
        });
        LJJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$preloadFromAi$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_preload_from_ai", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-GoldenHousePreloadFromAiExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$contentScoreStrategy$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_content_score_strategy", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-ContentScoreStrategyExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$contentRecency$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Long invoke() {
                long longValue = ABManager.getInstance().getLongValue(true, "gold_house_content_recency_strategy", 31744, 0L);
                C13WO.LIZ("------------------------------------------------AB-ContentRecencyStrategyExp:" + longValue);
                return Long.valueOf(longValue);
            }
        });
        LJJJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$coldStartStrategy$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_cold_start_strategy", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-ColdStartStrategyExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJJJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$proactiveReleaseStrategy$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_proactive_release_strategy", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-ProactiveReleaseStrategyExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJJJIZL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$lowStorageCacheCnt$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_in_low_storage_strategy", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseLowStorageCacheCntExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
        LJJJJJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig$reportAppendParams$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = ABManager.getInstance().getIntValue(true, "gold_house_report_append_params", 31744, 0);
                C13WO.LIZ("------------------------------------------------AB-GoldenHouseReportAppendParamsExp:" + intValue);
                return Integer.valueOf(intValue);
            }
        });
    }
}
