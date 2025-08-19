package com.ss.android.ugc.aweme.trade.goods;

import X.C1489230okQ;
import X.C16MO;
import X.C16MR;
import X.C16OP;
import android.app.Activity;
import com.bytedance.locallife.service.LocalLifePdpService;
import com.bytedance.locallife.service.LocalLifeService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.poi.service.IGoodsDetailService;
import com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCacheManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GoodsDetailServiceImpl implements IGoodsDetailService {
    public static volatile GoodsDetailServiceImpl LIZ;

    public static GoodsDetailServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (GoodsDetailServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GoodsDetailServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IGoodsDetailService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoodsDetailService.class, false);
        if (serviceFromMap != null) {
            return (IGoodsDetailService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IGoodsDetailService
    public final boolean LIZIZ(PoiBizCode bizCode, DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        if (C1489230okQ.LIZ()) {
            LocalLifeService.LIZIZ().LJIIL();
            return LocalLifePdpService.LIZ.LIZIZ(bizCode, detailEnterPage);
        }
        return DefaultCacheManager.LIZ(bizCode, detailEnterPage);
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IGoodsDetailService
    public final void LJ(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1489230okQ.LIZ()) {
            LocalLifeService.LIZIZ().LJIIL();
            LocalLifePdpService.LIZ.LJII(activity, str);
        } else {
            C16OP.LIZ.LIZ(str).E3().LJ(activity);
            C16MO.LIZIZ.clear();
            C16MO.LIZ.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IGoodsDetailService
    public final void LIZLLL(Activity activity, String str, DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1489230okQ.LIZ()) {
            LocalLifeService.LIZIZ().LJIIL();
            LocalLifePdpService.LIZ.LJ(activity, str, detailEnterPage);
        } else {
            C16OP.LIZ.LIZ(str).E3().LIZLLL(activity, str, detailEnterPage);
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IGoodsDetailService
    public final boolean LIZ(PoiBizCode bizCode, String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1489230okQ.LIZ()) {
            LocalLifeService.LIZIZ().LJIIL();
            return LocalLifePdpService.LIZ.LIZJ(bizCode, activityId, detailEnterPage, params);
        }
        C16MR c16mrLLLLLLJ = C16OP.LIZ.LIZ(bizCode.bizCode).LLLLLLJ();
        if (!DefaultCacheManager.LIZ(bizCode, detailEnterPage) || c16mrLLLLLLJ.LIZ(activityId, detailEnterPage, params) == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IGoodsDetailService
    public final void LIZJ(PoiBizCode bizCode, String activityId, DetailEnterPage detailEnterPage, Map<String, String> params, boolean z, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1489230okQ.LIZ()) {
            LocalLifeService.LIZIZ().LJIIL();
            LocalLifePdpService.LIZ.LIZLLL(bizCode, activityId, detailEnterPage, params, z, map);
        } else {
            DefaultCacheManager.LIZIZ(bizCode, activityId, detailEnterPage, params, z);
        }
    }
}
