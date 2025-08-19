package com.ss.android.ugc.aweme.poi;

import X.C16PI;
import X.C16PJ;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.LifeSceneTicketGeckoPreloadExperiment;
import com.ss.android.ugc.aweme.poi.service.IPoiABTestService;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class PoiABTestServiceImpl implements IPoiABTestService {
    public static volatile PoiABTestServiceImpl LIZ;

    public static PoiABTestServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (PoiABTestServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiABTestServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiABTestService
    public final boolean LIZIZ() {
        Lazy lazy = LifeSceneTicketGeckoPreloadExperiment.LIZ;
        return LifeSceneTicketGeckoPreloadExperiment.LIZIZ;
    }

    public static IPoiABTestService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiABTestService.class, false);
        if (serviceFromMap != null) {
            return (IPoiABTestService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiABTestService
    public final String LIZJ() {
        String stringValue = SettingsManager.getInstance().getStringValue("coupon_verification_list", "aweme://webview/?url=https%3A%2F%2Fdypay.douyin.com%2Fcoupon%2Faweme_v2%2FVerification%3Fhide_nav_bar%3D1&hide_nav_bar=1");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        return stringValue;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiABTestService
    public final boolean LIZLLL() {
        if (ABManager.getInstance().getIntValue(true, "use_poi_search_in_im_location", 31744, 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiABTestService
    public final boolean LIZ(String str) {
        List<String> listLJJLI;
        if (str == null) {
            if (ABManager.getInstance().getIntValue(true, "goods_detail_entrance_use_native", 31744, 0) == 0) {
                return false;
            }
            return true;
        }
        if (ABManager.getInstance().getIntValue(true, "goods_detail_entrance_use_native", 31744, 0) == 0) {
            return false;
        }
        String[] strArr = C16PJ.LIZ;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi == null || (listLJJLI = c16pi.LJJLI()) == null) {
            listLJJLI = C16PJ.LJI;
        }
        for (String str2 : listLJJLI) {
            if (str2 != null && StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null) != -1) {
                return true;
            }
        }
        return false;
    }
}
