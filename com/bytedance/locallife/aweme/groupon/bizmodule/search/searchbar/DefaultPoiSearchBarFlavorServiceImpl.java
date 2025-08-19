package com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar;

import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DefaultPoiSearchBarFlavorServiceImpl implements IPoiSearchBarFlavorService {
    public static volatile DefaultPoiSearchBarFlavorServiceImpl LIZ;

    public static DefaultPoiSearchBarFlavorServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (DefaultPoiSearchBarFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultPoiSearchBarFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar.IPoiSearchBarFlavorService
    public final void LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar.IPoiSearchBarFlavorService
    public final void LIZJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar.IPoiSearchBarFlavorService
    public final void LJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    public static IPoiSearchBarFlavorService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiSearchBarFlavorService.class, false);
        if (serviceFromMap != null) {
            return (IPoiSearchBarFlavorService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar.IPoiSearchBarFlavorService
    public final int LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return DimensUtilKt.LIZIZ(42);
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar.IPoiSearchBarFlavorService
    public final int LIZLLL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return DimensUtilKt.LIZIZ(41);
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.search.searchbar.IPoiSearchBarFlavorService
    public final int LJFF(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return DimensUtilKt.LIZIZ(36);
    }
}
