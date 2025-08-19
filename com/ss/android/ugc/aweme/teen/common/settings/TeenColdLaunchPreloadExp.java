package com.ss.android.ugc.aweme.teen.common.settings;

import X.C1305700jyP;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

@ABKey(preciseExperiment = true, value = "teen_cold_launch_preload")
/* loaded from: classes22.dex */
public final class TeenColdLaunchPreloadExp {

    @Group(isDefault = true, value = "无优化")
    public static final C1305700jyP LIZ = new C1305700jyP(false, CollectionsKt__CollectionsKt.mutableListOf("avatar_tab", "normal_tab", "publish_tab", "TeenBaseFeedFragment_createPreloadScene", "TeenMainActivity_onCreate_suspendRecommendFeed", "TeenMainActivity_prepareAweme", "TeenRecommendFeedPresenter_getPreCacheDataFromServer", "TeenRecommendFeedPresenter_refreshUsePreCache_getPreCacheDataFromServer", "TeenCacheHelper_PBStore", "TeenCacheHelper_PBFetch", "TeenCacheHelper_PBDownload", "TeenRecommendPreCacheManager_delaySevenDays"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(544));

    public static C1305700jyP LIZ() {
        return (C1305700jyP) LIZIZ.getValue();
    }

    public static boolean LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (LIZ().LIZ() && LIZ().LIZJ().contains(key)) {
            return true;
        }
        return false;
    }
}
