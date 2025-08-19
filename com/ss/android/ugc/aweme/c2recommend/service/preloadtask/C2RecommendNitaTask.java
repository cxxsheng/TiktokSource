package com.ss.android.ugc.aweme.c2recommend.service.preloadtask;

import X.C775770UOm;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.api.PreloadTaskPriority;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2NitaPreloadExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.exp.C2PreCreateWhenIdleExp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecommendNitaTask implements IC2LaunchPreloadTask {
    public static volatile C2RecommendNitaTask LIZIZ;

    public static C2RecommendNitaTask LIZJ() {
        if (LIZIZ == null) {
            synchronized (C2RecommendNitaTask.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2RecommendNitaTask();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final int priority() {
        return PreloadTaskPriority.NITA.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        IC2CardService.LIZ.getClass();
        IC2CardService.Companion.LIZ().LJIIJJI(ActivityStack.getTopActivity(), "homepage_square", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "nita_task")));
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
        if (preloadType != C2PreloadType.PRE_CLICK && preloadType != C2PreloadType.TAB_TOUCH_DOWN && (!C2PreCreateWhenIdleExp.LIZ() || !((C775770UOm) C2PreCreateWhenIdleExp.LIZIZ.getValue()).LIZJ() || preloadType != C2PreloadType.COLD_LAUNCH_IDLE)) {
            return false;
        }
        C2RecommendPreRenderAb.LIZ.getClass();
        if (!C2RecommendPreRenderAb.LJFF() || !((Boolean) C2NitaPreloadExp.LIZ.getValue()).booleanValue() || !Intrinsics.areEqual(string, "homepage_square")) {
            return false;
        }
        return true;
    }
}
