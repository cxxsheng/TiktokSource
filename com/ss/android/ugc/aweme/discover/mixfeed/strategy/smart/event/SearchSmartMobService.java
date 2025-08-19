package com.ss.android.ugc.aweme.discover.mixfeed.strategy.smart.event;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchSmartMobService implements ISearchSmartMobService {
    public static volatile SearchSmartMobService LIZIZ;

    public static SearchSmartMobService LIZJ() {
        if (LIZIZ == null) {
            synchronized (SearchSmartMobService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchSmartMobService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService
    public final void LIZIZ(int i, String businessName, String scene) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(scene, "scene");
        SearchSmartPredictMonitorMob searchSmartPredictMonitorMob = new SearchSmartPredictMonitorMob();
        searchSmartPredictMonitorMob.appendCustomParams("business_name", businessName);
        searchSmartPredictMonitorMob.appendCustomParams(Scene.SCENE_SERVICE, scene);
        searchSmartPredictMonitorMob.appendCustomParams("result", String.valueOf(i));
        searchSmartPredictMonitorMob.post();
    }

    @Override // com.ss.android.ugc.aweme.search.smart.event.ISearchSmartMobService
    public final void LIZ(int i, String businessName, String scene, String str) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(scene, "scene");
        SearchSmartPredictResultMonitorMob searchSmartPredictResultMonitorMob = new SearchSmartPredictResultMonitorMob();
        searchSmartPredictResultMonitorMob.appendCustomParams("business_name", businessName);
        searchSmartPredictResultMonitorMob.appendCustomParams(Scene.SCENE_SERVICE, scene);
        searchSmartPredictResultMonitorMob.appendCustomParams("result", String.valueOf(i));
        searchSmartPredictResultMonitorMob.appendCustomParams("miss_reason", str);
        searchSmartPredictResultMonitorMob.post();
    }
}
