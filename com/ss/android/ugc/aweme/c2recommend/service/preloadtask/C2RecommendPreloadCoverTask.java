package com.ss.android.ugc.aweme.c2recommend.service.preloadtask;

import X.C2206421BGz;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.api.PreloadTaskPriority;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2BottomTabPrefetchExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2TouchDownPreloadExp;
import com.ss.android.ugc.aweme.c2recommend.service.C2FeedPreloadCacheService;
import com.ss.android.ugc.aweme.feed.api.IC2FeedPreloadCacheService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecommendPreloadCoverTask implements IC2LaunchPreloadTask {
    public static volatile C2RecommendPreloadCoverTask LIZIZ;

    public static C2RecommendPreloadCoverTask LIZJ() {
        if (LIZIZ == null) {
            synchronized (C2RecommendPreloadCoverTask.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2RecommendPreloadCoverTask();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final int priority() {
        return PreloadTaskPriority.PRELOAD_COVER.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        IC2FeedPreloadCacheService iC2FeedPreloadCacheServiceLIZ;
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2FeedPreloadCacheService.class, false);
        if (serviceFromMap != null) {
            iC2FeedPreloadCacheServiceLIZ = (IC2FeedPreloadCacheService) serviceFromMap;
        } else {
            iC2FeedPreloadCacheServiceLIZ = C2FeedPreloadCacheService.LIZ();
        }
        if (iC2FeedPreloadCacheServiceLIZ != null) {
            iC2FeedPreloadCacheServiceLIZ.preload("homepage_square");
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final boolean LIZIZ(C2PreloadType preloadType, Map<String, ? extends Object> paramsMap) {
        String string;
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Object obj = paramsMap.get("preload_page");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        int i = C2206421BGz.LIZ[preloadType.ordinal()];
        if (i == 1 ? ((Boolean) C2BottomTabPrefetchExp.LIZ.getValue()).booleanValue() : !(i == 2 ? C2TouchDownPreloadExp.LIZ() != 2 : i != 3)) {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LJFF() && Intrinsics.areEqual(string, "homepage_square")) {
                return true;
            }
        }
        return false;
    }
}
