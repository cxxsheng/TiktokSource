package com.ss.android.ugc.aweme.downgradeimpl;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GrowthShoppingDowngradeImpl implements IGrowthShoppingService {
    public static volatile GrowthShoppingDowngradeImpl LIZ;

    public static GrowthShoppingDowngradeImpl LJJ() {
        if (LIZ == null) {
            synchronized (GrowthShoppingDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new GrowthShoppingDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LIZLLL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJII(IHomePageRouteService homePageRouteService) {
        Intrinsics.checkNotNullParameter(homePageRouteService, "homePageRouteService");
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIIJ(String enterMethod, String landingPage) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(landingPage, "landingPage");
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIIJJI(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIIL(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIILIIL() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIILLIIL(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIIZILJ(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIJ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIJI() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIJJ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService
    public final void LJIJJLI() {
    }

    public static IGrowthShoppingService LJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGrowthShoppingService.class, false);
        if (serviceFromMap != null) {
            return (IGrowthShoppingService) serviceFromMap;
        }
        return LJJ();
    }
}
