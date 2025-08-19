package com.ss.android.ugc.aweme.photo;

import X.C1014680cP1;
import com.bytedance.android.horizon.base.model.BizModelData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.abtest.experiment.AddSearchParamsInFlowPageExp;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class SearchAlbumModelData implements BizModelData {
    public HashMap<String, String> LIZ;
    public Map<String, ? extends Object> LIZIZ;

    public final void setSearchParams(HashMap<String, String> map) {
        this.LIZ = map;
    }

    public final void addSearchParamsIfNeeded(Map<String, String> eventParams, JSONObject tracingEventParams) {
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(tracingEventParams, "tracingEventParams");
        HashMap<String, String> map = new HashMap<>();
        map.put("search_id", LIZ("search_id", eventParams, tracingEventParams));
        map.put("search_result_id", LIZ("search_result_id", eventParams, tracingEventParams));
        map.put("search_keyword", LIZ("search_keyword", eventParams, tracingEventParams));
        map.put("token_type", LIZ("token_type", eventParams, tracingEventParams));
        map.put("rank", LIZ("rank", eventParams, tracingEventParams));
        map.put("list_result_type", LIZ("list_result_type", eventParams, tracingEventParams));
        map.put("list_item_id", LIZ("list_item_id", eventParams, tracingEventParams));
        map.put("is_fullscreen", ProfileManager.VERSION);
        map.put("hashtag_id", LIZ("hashtag_id", eventParams, tracingEventParams));
        map.put("hashtag_name", LIZ("hashtag_name", eventParams, tracingEventParams));
        map.put("enter_method", LIZ("enter_method", eventParams, tracingEventParams));
        map.put("from_ugc_hashtag_bank", LIZ("from_ugc_hashtag_bank", eventParams, tracingEventParams));
        map.put("from_ugc_hashtag_page", LIZ("from_ugc_hashtag_page", eventParams, tracingEventParams));
        map.put("hashtag_from_group_id", LIZ("hashtag_from_group_id", eventParams, tracingEventParams));
        if (AddSearchParamsInFlowPageExp.LIZ()) {
            try {
                String str = eventParams.get("search_params");
                if (str == null) {
                    str = "";
                }
                JSONObject jSONObjectLIZ = C1014680cP1.LIZ(str);
                if (jSONObjectLIZ != null) {
                    Iterator<String> itKeys = jSONObjectLIZ.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String str2 = map.get(next);
                        if (str2 == null || str2.length() == 0) {
                            map.put(next, jSONObjectLIZ.get(next).toString());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pho.SearchAlbumModelData", "addSearchParamsIfNeeded", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!map.isEmpty()) {
            this.LIZ = map;
        }
    }

    public static String LIZ(String str, Map map, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(str);
        if (strOptString != null && strOptString.length() != 0) {
            String strOptString2 = jSONObject.optString(str);
            if (strOptString2 != null) {
                return strOptString2;
            }
        } else {
            String str2 = (String) map.get(str);
            if (str2 != null) {
                return str2;
            }
        }
        return "";
    }
}
