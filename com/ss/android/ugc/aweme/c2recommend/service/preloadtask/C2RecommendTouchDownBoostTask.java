package com.ss.android.ugc.aweme.c2recommend.service.preloadtask;

import X.C2206971BJc;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.api.PreloadTaskPriority;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntranceBoostExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecommendTouchDownBoostTask implements IC2LaunchPreloadTask {
    public static volatile C2RecommendTouchDownBoostTask LIZJ;
    public volatile boolean LIZIZ;

    public static C2RecommendTouchDownBoostTask LIZJ() {
        if (LIZJ == null) {
            synchronized (C2RecommendTouchDownBoostTask.class) {
                if (LIZJ == null) {
                    LIZJ = new C2RecommendTouchDownBoostTask();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final int priority() {
        return PreloadTaskPriority.PREFETCH_WHEN_CLICK.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            C2206971BJc.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final boolean LIZIZ(C2PreloadType preloadType, Map<String, ? extends Object> paramsMap) {
        String string;
        boolean z;
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Object obj = paramsMap.get("preload_page");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        if (preloadType != C2PreloadType.PRE_CLICK && preloadType != C2PreloadType.TAB_TOUCH_DOWN) {
            z = false;
        } else {
            z = true;
        }
        if (C2EntranceBoostExp.LIZ() && z) {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LJFF() && Intrinsics.areEqual(string, "homepage_square")) {
                return true;
            }
        }
        return false;
    }
}
