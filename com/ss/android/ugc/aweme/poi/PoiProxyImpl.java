package com.ss.android.ugc.aweme.poi;

import X.AnonymousClass1980;
import X.C0YR2;
import X.C1093580eSH;
import X.C1339490kqu;
import X.C167H;
import X.C16EO;
import X.C19818012Zb;
import X.C19818112Zc;
import X.C207643167a;
import X.C20846016b1;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.metrics.AddPoiEvent;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.utils.IPoiProxy;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiProxyImpl implements IPoiProxy {
    public static volatile PoiProxyImpl LIZ;

    public static PoiProxyImpl LJIILIIL() {
        if (LIZ == null) {
            synchronized (PoiProxyImpl.class) {
                if (LIZ == null) {
                    LIZ = new PoiProxyImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final String LIZ() {
        return C167H.LIZJ();
    }

    public static IPoiProxy LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiProxy.class, false);
        if (serviceFromMap != null) {
            return (IPoiProxy) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final boolean LJFF() {
        List<AnchorPublishStruct> anchorList = C20846016b1.LIZIZ.getAnchorList();
        if (anchorList != null && anchorList.size() > 1 && (!(anchorList instanceof Collection) || !anchorList.isEmpty())) {
            Iterator<T> it = anchorList.iterator();
            while (it.hasNext()) {
                if (((AnchorPublishStruct) it.next()).getType() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LIZIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C167H.LJFF(sessionId);
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final String generateSession(HashMap<String, String> infoMap) {
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        return C167H.LIZLLL(infoMap);
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LJI(AwemeRawAd awemeRawAd) {
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ("draw_ad", "othershow", awemeRawAd, null, Boolean.FALSE, null);
        c19818112ZcLIZIZ.LIZLLL("poi", "refer");
        c19818112ZcLIZIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LJIIIIZZ(AwemeRawAd awemeRawAd) {
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ("draw_ad", "click", awemeRawAd, null, Boolean.FALSE, null);
        c19818112ZcLIZIZ.LIZLLL("group_buying", "refer");
        c19818112ZcLIZIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LJIIJ(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ("poi_ad", "show_over", awemeRawAdLIZIZ, null, Boolean.FALSE, null);
        c19818112ZcLIZIZ.LIZLLL("poi_duration", "refer");
        c19818112ZcLIZIZ.LIZJ(str, "poi_ad_list");
        c19818112ZcLIZIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LIZJ(Context context, Aweme aweme, String str) {
        JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(context, aweme);
        C1339490kqu.LIZJ(str, jSONObjectLJIIL);
        AnonymousClass1980.onRawAdEvent(context, "location_click", aweme, jSONObjectLJIIL);
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LJ(Context context, Aweme aweme, String str) {
        String strLIZJ;
        AnonymousClass1980.LIZ.getClass();
        if (AnonymousClass1980.LJJ(context, aweme)) {
            JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(context, aweme);
            C1339490kqu.LIZJ(str, jSONObjectLJIIL);
            if (aweme != null) {
                strLIZJ = AwemeRawAdExtensions.LIZJ(aweme);
            } else {
                strLIZJ = null;
            }
            AnonymousClass1980.onV1AdEvent(context, "poi_ad", "coupon_click", jSONObjectLJIIL, strLIZJ, Long.valueOf(AnonymousClass1980.LJIJ(aweme)));
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LJIIIZ(Context context, Aweme aweme, String str) {
        String strLIZJ;
        AnonymousClass1980.LIZ.getClass();
        if (AnonymousClass1980.LJJ(context, aweme)) {
            JSONObject jSONObjectLJIIL = AnonymousClass1980.LJIIL(context, aweme);
            C1339490kqu.LIZJ(str, jSONObjectLJIIL);
            if (aweme != null) {
                strLIZJ = AwemeRawAdExtensions.LIZJ(aweme);
            } else {
                strLIZJ = null;
            }
            AnonymousClass1980.onV1AdEvent(context, "poi_ad", "collect", jSONObjectLJIIL, strLIZJ, Long.valueOf(AnonymousClass1980.LJIJ(aweme)));
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LJIIJJI(Context context, Aweme aweme, String str) {
        String strLIZJ;
        AnonymousClass1980.LIZ.getClass();
        if (AnonymousClass1980.LJJ(context, aweme)) {
            HashMap map = new HashMap();
            map.put("refer", "location_share");
            JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context, aweme, map, false);
            C1339490kqu.LIZJ(str, jSONObjectLJIILJJIL);
            if (aweme != null) {
                strLIZJ = AwemeRawAdExtensions.LIZJ(aweme);
            } else {
                strLIZJ = null;
            }
            AnonymousClass1980.onV1AdEvent(context, "poi_ad", "otherclick", jSONObjectLJIILJJIL, strLIZJ, Long.valueOf(AnonymousClass1980.LJIJ(aweme)));
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LIZLLL(String enterFrom, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        AddPoiEvent addPoiEvent = new AddPoiEvent();
        addPoiEvent.LJIJJ = enterFrom;
        addPoiEvent.LJIJJLI = str;
        addPoiEvent.LJIL = str2;
        addPoiEvent.LJJ = str3;
        if (str4 == null) {
            str4 = "";
        }
        addPoiEvent.LJJI = str4;
        if (str5 == null) {
            str5 = "";
        }
        addPoiEvent.LJJIFFI = str5;
        addPoiEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.poi.utils.IPoiProxy
    public final void LJII(Context context, Aweme aweme, String str, String str2, View view, LocationResult locationResult) {
        String str3;
        PoiBundle poiBundle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct == null) {
            return;
        }
        C16EO.LIZIZ(aweme);
        Map<String, String> mapLIZLLL = C0YR2.LIZLLL(aweme, "enter_poi_detail", "general_search");
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        C207643167a c207643167aLLJJI = iPoiServiceLLJJJJLIIL.LLJJI(aweme, poiStruct, str3, locationResult, false);
        if (c207643167aLLJJI != null) {
            c207643167aLLJJI.LJJLJ = C1093580eSH.LIZIZ.LJFF().LJ(aweme, str2);
            c207643167aLLJJI.LJJIIZI = str2;
            c207643167aLLJJI.LJIILIIL = str;
            c207643167aLLJJI.LJJZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapLIZLLL));
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//poi/detail");
        if (c207643167aLLJJI != null) {
            poiBundle = c207643167aLLJJI.LJI();
        } else {
            poiBundle = new PoiBundle();
        }
        smartRouteBuildRoute.withParam("poi_bundle", poiBundle);
        smartRouteBuildRoute.open();
        try {
            if (TextUtils.equals(str, "general_search") || TextUtils.equals(str, "search_result")) {
                ISearchService.Companion.LIZ(ISearchService.LIZ).LLJZ(-1, aweme.getAid(), view);
            }
            if (TextUtils.equals(str, "general_search")) {
                AnonymousClass1980.LJJIJ(context, aweme, C16EO.LJJIFFI(aweme), "result_ad", null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.poi141", "jutpoidet", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
