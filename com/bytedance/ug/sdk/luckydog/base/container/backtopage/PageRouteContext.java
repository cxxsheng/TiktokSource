package com.bytedance.ug.sdk.luckydog.base.container.backtopage;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PageRouteContext {
    public static boolean LIZLLL;
    public static final PageRouteContext LJ = new PageRouteContext();
    public static final HashMap<String, PageEntryType> LIZ = new HashMap<>();
    public static final HashMap<String, String> LIZIZ = new HashMap<>();
    public static final HashMap<String, String> LIZJ = new HashMap<>();

    @JvmStatic
    public static final void LIZIZ(JSONObject jSONObject) {
        boolean z;
        if (jSONObject.optInt("back_to_page_enable") == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configWithSettings()...backToPageEnable = ");
        sb.append(LIZLLL);
        LuckyDogLogger.i("PageRouteContext", StringBuilderCache.release(sb));
        LIZJ.clear();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("back_to_page_schema_config");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (jSONObjectOptJSONObject.length() <= 0) {
            LuckyDogLogger.w("PageRouteContext", "pageConfig is empty !!!");
            return;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "pageConfig.keys()");
        while (itKeys.hasNext()) {
            String pageId = itKeys.next();
            String strOptString = jSONObjectOptJSONObject.optString(pageId);
            if (strOptString == null) {
                strOptString = "";
            }
            Intrinsics.checkExpressionValueIsNotNull(pageId, "pageId");
            if (pageId.length() > 0 && strOptString.length() > 0) {
                LIZJ.put(pageId, strOptString);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1162230gF0 r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.base.container.backtopage.PageRouteContext.LIZ(X.0gF0):void");
    }

    public static void LIZJ(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_type", str);
        jSONObject.put("back_to_schema", str2);
        jSONObject.put("code", i);
        LuckyDogAppLog.onAppLogEvent("luckydog_back_to_page_event", jSONObject);
    }

    public static void LIZLLL(String str, String str2, String str3) {
        if (str.length() == 0) {
            LuckyDogLogger.e("PageRouteContext", "savePageRouteInfo() page id is empty!!!");
            return;
        }
        HashMap<String, PageEntryType> map = LIZ;
        PageEntryType pageEntryType = PageEntryType.HOST_TAB;
        if (!Intrinsics.areEqual(str2, pageEntryType.getDesc())) {
            pageEntryType = PageEntryType.X_TAB;
            if (!Intrinsics.areEqual(str2, pageEntryType.getDesc())) {
                pageEntryType = PageEntryType.MULTI_TAB;
                if (!Intrinsics.areEqual(str2, pageEntryType.getDesc())) {
                    pageEntryType = PageEntryType.SDK_PAGE;
                }
            }
        }
        map.put(str, pageEntryType);
        LIZIZ.put(str, str3);
    }
}
