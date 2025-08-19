package com.ss.android.ugc.aweme.c2recommend.service.preloadtask;

import X.C2206411BGy;
import com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchHelper;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.api.PreloadTaskPriority;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2BottomTabPrefetchExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2TouchDownPreloadExp;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecommendPrefetchTask implements IC2LaunchPreloadTask {
    public static volatile C2RecommendPrefetchTask LIZIZ;

    public static C2RecommendPrefetchTask LIZJ() {
        if (LIZIZ == null) {
            synchronized (C2RecommendPrefetchTask.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2RecommendPrefetchTask();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final int priority() {
        return PreloadTaskPriority.PREFETCH_WHEN_CLICK.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Set<String> set = C2PrefetchHelper.LIZ;
        C2PrefetchHelper.LIZLLL(C2PrefetchHelper.LIZ(C2PreloadType.PRE_CLICK, true));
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
        int i = C2206411BGy.LIZ[preloadType.ordinal()];
        if (i == 1 ? ((Boolean) C2BottomTabPrefetchExp.LIZ.getValue()).booleanValue() : !(i == 2 ? !(C2TouchDownPreloadExp.LIZ() == 2 || C2TouchDownPreloadExp.LIZ() == 1 || C2TouchDownPreloadExp.LIZ() == 2) : i != 3)) {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LJFF() && Intrinsics.areEqual(string, "homepage_square")) {
                return true;
            }
        }
        return false;
    }
}
