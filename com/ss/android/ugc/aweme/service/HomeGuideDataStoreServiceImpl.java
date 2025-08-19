package com.ss.android.ugc.aweme.service;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* loaded from: classes12.dex */
public final class HomeGuideDataStoreServiceImpl implements IHomeGuideDataStoreService {
    public static final Keva LIZ = Keva.getRepo("c2_feed_entrance_guide_data_repo");
    public static volatile HomeGuideDataStoreServiceImpl LIZIZ;

    public static HomeGuideDataStoreServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (HomeGuideDataStoreServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HomeGuideDataStoreServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final boolean LIZ() {
        return LIZ.getBoolean("is_hide_c2_feed_top_entrance", false);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final int LIZIZ() {
        return LIZ.getInt("enter_c2_feed_by_preview_entrance_count", 0);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final void LIZJ() {
        Keva keva = LIZ;
        keva.storeInt("enter_c2_feed_by_preview_entrance_count", keva.getInt("enter_c2_feed_by_preview_entrance_count", 0) + 1);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final void LIZLLL() {
        LIZ.storeBoolean("is_hide_c2_feed_top_entrance", true);
    }

    @Override // com.ss.android.ugc.aweme.service.IHomeGuideDataStoreService
    public final void LJ() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("entrance_type", "homepage_hot_top");
        eventMapBuilder.appendParam("report_reason", "view_guide");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_entrance_not_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.service.HomeGuideDataStoreServiceImpl", "com.ss.android.ugc.aweme.service.HomeGuideDataStoreServiceImpl", "mobHideTopEntrance", "()V", "0");
    }
}
