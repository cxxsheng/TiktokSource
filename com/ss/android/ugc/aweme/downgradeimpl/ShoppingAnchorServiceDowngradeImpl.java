package com.ss.android.ugc.aweme.downgradeimpl;

import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ShopFeedsAnchor$cardInfoCallback$1;
import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShoppingAnchorServiceDowngradeImpl implements IShoppingAnchorService {
    public static volatile ShoppingAnchorServiceDowngradeImpl LIZ;

    public static ShoppingAnchorServiceDowngradeImpl LJIILIIL() {
        if (LIZ == null) {
            synchronized (ShoppingAnchorServiceDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShoppingAnchorServiceDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LJIIJ(String aid, ShopFeedsAnchor$cardInfoCallback$1 cardInfoCallback) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(cardInfoCallback, "cardInfoCallback");
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void getCardInfo() {
    }

    public static IShoppingAnchorService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShoppingAnchorService.class, false);
        if (serviceFromMap != null) {
            return (IShoppingAnchorService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService
    public final void LJIIIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
