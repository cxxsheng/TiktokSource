package com.ss.android.ugc.aweme.commercialize.log;

import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.hybrid.api.ILandPageLogService;
import com.ss.android.ugc.aweme.commercialize.service.IFeedAdTraceLogService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LandPageLogServiceImpl implements ILandPageLogService {
    public static volatile LandPageLogServiceImpl LIZ;

    public static LandPageLogServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (LandPageLogServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LandPageLogServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static ILandPageLogService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILandPageLogService.class, false);
        if (serviceFromMap != null) {
            return (ILandPageLogService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.ILandPageLogService
    public final void LIZ(Bundle params, String tag, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(params, "params");
        LJI(tag, "show_result", params, map, "page_web").LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.ILandPageLogService
    public final void LIZIZ(Bundle params, String tag, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(params, "params");
        LJI(tag, "adtrace_try_show", params, map, "page_lynx").LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.ILandPageLogService
    public final void LIZJ(Bundle params, String tag, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(params, "params");
        LJI(tag, "adtrace_try_show", params, map, "page_web").LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.hybrid.api.ILandPageLogService
    public final void LIZLLL(Bundle params, String tag, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(params, "params");
        LJI(tag, "show_result", params, map, "page_lynx").LIZIZ();
    }

    public static C1570200qr1 LJI(String str, String str2, Bundle bundle, Map map, String str3) {
        String strLIZIZ;
        String string = bundle.getString("aweme_id");
        String string2 = bundle.getString("aweme_creative_id");
        String string3 = bundle.getString("bundle_download_app_log_extra");
        String string4 = bundle.getString("aweme_group_id");
        IFeedAdTraceLogService iFeedAdTraceLogServiceLJ = FeedAdTraceLogServiceImpl.LJ();
        if (iFeedAdTraceLogServiceLJ != null) {
            strLIZIZ = iFeedAdTraceLogServiceLJ.LIZIZ(string);
        } else {
            strLIZIZ = null;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP(str, str2, string2, string3, string4, strLIZIZ, str3));
        c1570200qr1LIZ.LJIILIIL.LIZ(map);
        return c1570200qr1LIZ;
    }
}
