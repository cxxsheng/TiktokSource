package com.ss.android.ugc.aweme.favorites.impl;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.favorites.exp.FavoritesOptBySocialExp;
import com.ss.android.ugc.aweme.profile.favorites.IFavoritesService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FavoritesServiceImpl implements IFavoritesService {
    public static volatile FavoritesServiceImpl LIZ;

    public static FavoritesServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (FavoritesServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FavoritesServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.profile.favorites.IFavoritesService
    public final boolean LIZJ() {
        Lazy lazy = FavoritesOptBySocialExp.LIZ;
        return ((Boolean) FavoritesOptBySocialExp.LIZIZ.getValue()).booleanValue();
    }

    public static IFavoritesService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFavoritesService.class, false);
        if (serviceFromMap != null) {
            return (IFavoritesService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.profile.favorites.IFavoritesService
    public final void LIZIZ(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/my_collection_activity");
        smartRouteBuildRoute.withParam(bundle);
        smartRouteBuildRoute.open();
    }
}
