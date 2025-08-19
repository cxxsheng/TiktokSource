package com.ss.android.ugc.aweme.poi.delivery.lynx;

import X.C488301oU;
import X.C835470WjG;
import android.app.Activity;
import android.graphics.Point;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.poi.service.IPoiShopCartService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiShopCartServiceImpl implements IPoiShopCartService {
    public static volatile PoiShopCartServiceImpl LIZ;

    public static PoiShopCartServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (PoiShopCartServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiShopCartServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IPoiShopCartService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiShopCartService.class, false);
        if (serviceFromMap != null) {
            return (IPoiShopCartService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiShopCartService
    public final void LIZ(View view) {
        C835470WjG.LIZ(view);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiShopCartService
    public final void LIZIZ(Activity activity, HashMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(activity, "activity");
        String strLIZJ = C488301oU.LIZJ(params, "image_url");
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        C835470WjG.LIZJ(activity, strLIZJ, Intrinsics.areEqual(C488301oU.LIZJ(params, "need_update"), ProfileManager.VERSION));
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiShopCartService
    public final void LIZJ(HashMap<String, Object> params, Activity activity, View targetView) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        int iIntValue8;
        int iIntValue9;
        int iIntValue10;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Integer numLIZ = C488301oU.LIZ("scale_type", params);
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numLIZ2 = C488301oU.LIZ("begin_x", params);
        if (numLIZ2 != null) {
            iIntValue2 = numLIZ2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Integer numLIZ3 = C488301oU.LIZ("begin_y", params);
        if (numLIZ3 != null) {
            iIntValue3 = numLIZ3.intValue();
        } else {
            iIntValue3 = 0;
        }
        Integer numLIZ4 = C488301oU.LIZ("end_x", params);
        if (numLIZ4 != null) {
            iIntValue4 = numLIZ4.intValue();
        } else {
            iIntValue4 = 0;
        }
        Integer numLIZ5 = C488301oU.LIZ("end_y", params);
        if (numLIZ5 != null) {
            iIntValue5 = numLIZ5.intValue();
        } else {
            iIntValue5 = 0;
        }
        Integer numLIZ6 = C488301oU.LIZ("control_x", params);
        if (numLIZ6 != null) {
            iIntValue6 = numLIZ6.intValue();
        } else {
            iIntValue6 = 0;
        }
        Integer numLIZ7 = C488301oU.LIZ("control_y", params);
        if (numLIZ7 != null) {
            iIntValue7 = numLIZ7.intValue();
        } else {
            iIntValue7 = 0;
        }
        Integer numLIZ8 = C488301oU.LIZ("duration", params);
        if (numLIZ8 != null) {
            iIntValue8 = numLIZ8.intValue();
        } else {
            iIntValue8 = 650;
        }
        String strLIZJ = C488301oU.LIZJ(params, "image_url");
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        Integer numLIZ9 = C488301oU.LIZ("width", params);
        if (numLIZ9 != null) {
            iIntValue9 = numLIZ9.intValue();
        } else {
            iIntValue9 = 0;
        }
        Integer numLIZ10 = C488301oU.LIZ("height", params);
        if (numLIZ10 != null) {
            iIntValue10 = numLIZ10.intValue();
        } else {
            iIntValue10 = 0;
        }
        if (iIntValue == 0) {
            C835470WjG.LIZLLL(activity, targetView, new Point(iIntValue2, iIntValue3), new Point(iIntValue4, iIntValue5), new Point(iIntValue6, iIntValue7), strLIZJ, iIntValue9, iIntValue10, iIntValue8);
        } else {
            C835470WjG.LIZLLL(activity, targetView, new Point(MapModeKtxKt.LIZ(Integer.valueOf(iIntValue2)), MapModeKtxKt.LIZ(Integer.valueOf(iIntValue3))), new Point(MapModeKtxKt.LIZ(Integer.valueOf(iIntValue4)), MapModeKtxKt.LIZ(Integer.valueOf(iIntValue5))), new Point(MapModeKtxKt.LIZ(Integer.valueOf(iIntValue6)), MapModeKtxKt.LIZ(Integer.valueOf(iIntValue7))), strLIZJ, MapModeKtxKt.LIZ(Integer.valueOf(iIntValue9)), MapModeKtxKt.LIZ(Integer.valueOf(iIntValue10)), iIntValue8);
        }
    }
}
