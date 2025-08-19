package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAllowanceService;

/* loaded from: classes12.dex */
public final class ShoppingAllowanceDowngradeImpl implements IShoppingAllowanceService {
    public static volatile ShoppingAllowanceDowngradeImpl LIZ;

    public static ShoppingAllowanceDowngradeImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ShoppingAllowanceDowngradeImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShoppingAllowanceDowngradeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAllowanceService
    public final void LIZ() {
    }
}
