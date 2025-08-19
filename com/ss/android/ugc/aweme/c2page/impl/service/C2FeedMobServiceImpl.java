package com.ss.android.ugc.aweme.c2page.impl.service;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.IC2FeedMobService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2FeedMobServiceImpl implements IC2FeedMobService {
    public static volatile C2FeedMobServiceImpl LIZ;

    public static C2FeedMobServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (C2FeedMobServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new C2FeedMobServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2FeedMobService
    public final void LIZIZ() {
        TrackerAttributionWrapper.LIZLLL("double_column_inner_stuck", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobInnerStuck", "()V", ProfileManager.VERSION);
    }

    public static IC2FeedMobService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2FeedMobService.class, false);
        if (serviceFromMap != null) {
            return (IC2FeedMobService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2FeedMobService
    public final void LIZJ(int i, int i2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_square");
        eventMapBuilderNewBuilder.appendParam("cards_count", i);
        eventMapBuilderNewBuilder.appendParam("use_unuse_video", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("double_column_card_refresh", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobCardRefresh", "(IILjava/lang/String;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2FeedMobService
    public final void LIZ(String pullType, int i, int i2, boolean z, long j, int i3, String enterFrom) {
        String str;
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("pull_type", pullType);
        eventMapBuilderNewBuilder.appendParam("time_consume", (int) j);
        eventMapBuilderNewBuilder.appendParam("request_time", i3);
        eventMapBuilderNewBuilder.appendParam("models_count", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (z) {
            str = "preload";
        } else if (i2 != 1) {
            if (i2 != 4) {
                str = "else";
            } else {
                str = "load_more";
            }
        } else {
            str = "refresh";
        }
        eventMapBuilderNewBuilder.appendParam("request_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("double_column_fall_feed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobFallFeed", "(JLjava/lang/String;IIZLjava/lang/String;I)V", ProfileManager.VERSION);
    }
}
