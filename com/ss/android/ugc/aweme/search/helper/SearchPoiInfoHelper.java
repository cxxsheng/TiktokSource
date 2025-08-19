package com.ss.android.ugc.aweme.search.helper;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class SearchPoiInfoHelper {
    public static final SearchPoiInfoHelper INSTANCE = new SearchPoiInfoHelper();

    public final String getSearchPoiInfo(String videoInfoExtra) {
        Intrinsics.checkNotNullParameter(videoInfoExtra, "videoInfoExtra");
        if (StringsKt__StringsKt.isBlank(videoInfoExtra)) {
            return "";
        }
        try {
            String strOptString = new JSONObject(videoInfoExtra).optString("search_poi_info");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea72", "gseapoii", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "getSearchPoiInfoInSearch");
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0068 A[PHI: r5
      0x0068: PHI (r5v4 java.lang.String) = (r5v2 java.lang.String), (r5v6 java.lang.String) binds: [B:29:0x0061, B:32:0x0065] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r6 = ""
            int r1 = r7.getAwemeType()     // Catch: org.json.JSONException -> L69
            r0 = 145(0x91, float:2.03E-43)
            java.lang.String r3 = "search_poi_info"
            r5 = 0
            java.lang.String r4 = "card_info"
            if (r1 != r0) goto L40
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r7.feedEventCardInfo     // Catch: org.json.JSONException -> L69
            if (r0 == 0) goto L67
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate     // Catch: org.json.JSONException -> L69
            if (r0 == 0) goto L67
            java.lang.String r2 = r0.serverData     // Catch: org.json.JSONException -> L69
            if (r2 == 0) goto L67
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)     // Catch: org.json.JSONException -> L69
            r0 = r0 ^ 1
            if (r0 == 0) goto L64
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L69
            r1.<init>(r2)     // Catch: org.json.JSONException -> L69
            java.lang.String r0 = "common_biz_data"
            org.json.JSONObject r0 = r1.optJSONObject(r0)     // Catch: org.json.JSONException -> L69
            if (r0 == 0) goto L65
            org.json.JSONObject r0 = r0.optJSONObject(r4)     // Catch: org.json.JSONException -> L69
            if (r0 == 0) goto L65
            java.lang.String r5 = r0.optString(r3)     // Catch: org.json.JSONException -> L69
            goto L65
        L40:
            com.ss.ugc.aweme.PoiDcardStruct r0 = r7.poiDcardStruct     // Catch: org.json.JSONException -> L69
            if (r0 == 0) goto L67
            java.lang.String r1 = r0.commonBizData     // Catch: org.json.JSONException -> L69
            if (r1 == 0) goto L67
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: org.json.JSONException -> L69
            r0 = r0 ^ 1
            if (r0 == 0) goto L60
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L69
            r0.<init>(r1)     // Catch: org.json.JSONException -> L69
            org.json.JSONObject r0 = r0.optJSONObject(r4)     // Catch: org.json.JSONException -> L69
            if (r0 == 0) goto L61
            java.lang.String r5 = r0.optString(r3)     // Catch: org.json.JSONException -> L69
            goto L61
        L60:
            r5 = r6
        L61:
            if (r5 != 0) goto L68
            return r6
        L64:
            r5 = r6
        L65:
            if (r5 != 0) goto L68
        L67:
            return r6
        L68:
            return r5
        L69:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.h.sea72"
            java.lang.String r2 = "gseapoii"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "getSearchPoiInfoBeforeSearch"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.helper.SearchPoiInfoHelper.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public final JSONObject putSearchPoiInfo(JSONObject jsonObject, String str) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (str != null && str.length() != 0) {
            if (str.length() > 1000) {
                str = str.substring(0, 1000);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
            try {
                jsonObject.putOpt("search_poi_info", str);
                return jsonObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.h.sea72", "puseapoii", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "putSearchPoiInfo");
                return jsonObject;
            }
        }
        return jsonObject;
    }
}
