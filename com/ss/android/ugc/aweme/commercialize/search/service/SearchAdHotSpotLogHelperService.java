package com.ss.android.ugc.aweme.commercialize.search.service;

import X.C0YOZ;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAdHotSpotLogHelperService implements ISearchAdHotSpotLogHelperService {
    public static volatile SearchAdHotSpotLogHelperService LIZ;

    public static SearchAdHotSpotLogHelperService LIZJ() {
        if (LIZ == null) {
            synchronized (SearchAdHotSpotLogHelperService.class) {
                if (LIZ == null) {
                    LIZ = new SearchAdHotSpotLogHelperService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdHotSpotLogHelperService
    public final void LIZIZ(AwemeRawAd awemeRawAd, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        LIZLLL(awemeRawAd, "hotspot_receive");
    }

    public static void LIZLLL(AwemeRawAd awemeRawAd, String str) {
        String string;
        if (awemeRawAd.getAdStyleType() != 14) {
            return;
        }
        String creativeIdStr = awemeRawAd.getCreativeIdStr();
        String logExtra = awemeRawAd.getLogExtra();
        Long groupId = awemeRawAd.getGroupId();
        if (groupId != null) {
            string = groupId.toString();
        } else {
            string = null;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("result_ad", str, creativeIdStr, logExtra, string, null, null, 96));
        c1570200qr1LIZ.LJI = String.valueOf(awemeRawAd.getAdStyleType());
        c1570200qr1LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdHotSpotLogHelperService
    public final void LIZ(AwemeRawAd awemeRawAd, String search_source) throws JSONException {
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(search_source, "search_source");
        LIZLLL(awemeRawAd, "hotspot_slardar");
        String creativeIdStr = awemeRawAd.getCreativeIdStr();
        int iLIZ = C0YOZ.LIZ(awemeRawAd);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adStyleType", String.valueOf(awemeRawAd.getAdStyleType()));
        jSONObject.put("pricingType", iLIZ);
        jSONObject.put("search_source", search_source);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("error_code", 0);
        jSONObject2.put("status", "success");
        jSONObject2.put("aid", creativeIdStr);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("logExtra", awemeRawAd.getLogExtra());
        jSONObject3.put("searchKeyWord", awemeRawAd.getSearchKeyWord());
        jSONObject3.put("lynxRawData", awemeRawAd.getLynxRawData());
        ApmAgent.monitorEvent("hotspot_slardar", jSONObject2, jSONObject, null);
    }
}
