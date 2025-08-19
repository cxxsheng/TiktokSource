package com.ss.android.ugc.aweme.poi;

import X.C2263108n4;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.service.IPoiViewService;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingShowStyle;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiViewServiceImpl implements IPoiViewService {
    public static volatile PoiViewServiceImpl LIZ;

    public static PoiViewServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (PoiViewServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiViewServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IPoiViewService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiViewService.class, false);
        if (serviceFromMap != null) {
            return (IPoiViewService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiViewService
    public final void LIZ(View view) {
        C2263108n4 c2263108n4;
        if ((view instanceof C2263108n4) && (c2263108n4 = (C2263108n4) view) != null) {
            c2263108n4.LJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiViewService
    public final boolean LIZJ(View view) {
        C2263108n4 c2263108n4;
        if ((view instanceof C2263108n4) && (c2263108n4 = (C2263108n4) view) != null) {
            return c2263108n4.LIZJ();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiViewService
    public final PoiLoadingShowStyle LIZLLL(View view) {
        C2263108n4 c2263108n4;
        PoiLoadingShowStyle poiLoadingShowStyle;
        if (!(view instanceof C2263108n4) || (c2263108n4 = (C2263108n4) view) == null || (poiLoadingShowStyle = c2263108n4.e) == null) {
            return PoiLoadingShowStyle.DOUBLE_BALL;
        }
        return poiLoadingShowStyle;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiViewService
    public final void LJ(View view) {
        C2263108n4 c2263108n4;
        if ((view instanceof C2263108n4) && (c2263108n4 = (C2263108n4) view) != null) {
            c2263108n4.LJFF();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiViewService
    public final C2263108n4 LIZIZ(Context context, PoiLoadingMode poiLoadingMode, PoiSkinMode poiSkinMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiLoadingMode, "poiLoadingMode");
        Intrinsics.checkNotNullParameter(poiSkinMode, "poiSkinMode");
        return new C2263108n4(context, poiLoadingMode, poiSkinMode);
    }
}
