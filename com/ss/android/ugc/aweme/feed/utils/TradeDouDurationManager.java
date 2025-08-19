package com.ss.android.ugc.aweme.feed.utils;

import X.C2031207ql;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;

/* loaded from: classes38.dex */
public final class TradeDouDurationManager {
    public static String LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static int LJIIIZ;
    public static int LJIIJ;
    public static String LJII = "";
    public static String LJIIIIZZ = "";
    public static int LJIIJJI = 10;
    public static final C2031207ql LJIIL = new C2031207ql(AFLambdaS401S0000000_42.get$arr$(42));

    public static void LIZ() {
        if (LJ > 0 && LJFF > 0 && LJI > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", LIZ);
            eventMapBuilderNewBuilder.appendParam("is_preload", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("load_time", LIZIZ);
            eventMapBuilderNewBuilder.appendParam("bind_time", LIZJ);
            eventMapBuilderNewBuilder.appendParam("player_time", LIZLLL);
            eventMapBuilderNewBuilder.appendParam("preload_result", LJII);
            eventMapBuilderNewBuilder.appendParam("preload_aweme_count", LJIIIZ);
            eventMapBuilderNewBuilder.appendParam("no_preload_result", LJIIIIZZ);
            eventMapBuilderNewBuilder.appendParam("no_preload_aweme_count", LJIIJ);
            eventMapBuilderNewBuilder.appendParam("preload_api_duration", LJFF);
            eventMapBuilderNewBuilder.appendParam("no_preload_api_duration", LJI);
            eventMapBuilderNewBuilder.appendParam("all_duration", LJ);
            eventMapBuilderNewBuilder.appendParam("scene_type", LJIIJJI);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trade_dou_discount_performance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager", "com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager", "mobPerformanceEvent", "()V", "0");
        }
    }
}
