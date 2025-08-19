package com.ss.android.ugc.aweme.homepage.api.ui;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageTopStyleServiceImpl;
import kotlin.Pair;

/* loaded from: classes33.dex */
public final class HomePageTopStyleService implements IHomePageTopStyleService {
    public static final HomePageTopStyleService LIZIZ = new HomePageTopStyleService();
    public final /* synthetic */ IHomePageTopStyleService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public final Pair<Integer, Integer> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public final Pair<Integer, Integer> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public final Integer LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public Integer getTopRightCtaRightSpacing() {
        return this.LIZ.getTopRightCtaRightSpacing();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.ui.IHomePageTopStyleService
    public boolean isTopTabSpacingOptOpen() {
        return this.LIZ.isTopTabSpacingOptOpen();
    }

    public HomePageTopStyleService() {
        IHomePageTopStyleService homePageTopStyleServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageTopStyleService.class, false);
        if (serviceFromMap != null) {
            homePageTopStyleServiceImpl = (IHomePageTopStyleService) serviceFromMap;
        } else {
            homePageTopStyleServiceImpl = new HomePageTopStyleServiceImpl();
        }
        this.LIZ = homePageTopStyleServiceImpl;
    }
}
