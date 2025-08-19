package com.ss.android.ugc.aweme.feed.model.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.BtnData;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class EcomPitayaJsonUtil {
    public static final EcomPitayaJsonUtil INSTANCE = new EcomPitayaJsonUtil();

    public static String LIZIZ(Aweme aweme) {
        List<BtnData> list;
        Object next;
        String str;
        Object next2;
        String str2;
        List<CommonBtnInfoStruct> list2;
        String str3;
        if (aweme == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        CommonBtnStruct commonBtnStruct = aweme.commonButton;
        if (commonBtnStruct != null && (list2 = commonBtnStruct.buttonList) != null) {
            for (CommonBtnInfoStruct commonBtnInfoStruct : list2) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo;
                if (commonBtnBasicInfoStruct != null) {
                    str3 = commonBtnBasicInfoStruct.btnGroup;
                } else {
                    str3 = null;
                }
                if (Intrinsics.areEqual(str3, "hp_tab_guide")) {
                    Intrinsics.checkNotNull(commonBtnInfoStruct);
                    arrayList.add(commonBtnInfoStruct);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CommonBtnBasicInfoStruct commonBtnBasicInfoStruct2 = ((CommonBtnInfoStruct) it.next()).basicInfo;
            if (commonBtnBasicInfoStruct2 != null && (list = commonBtnBasicInfoStruct2.btnDatas) != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((BtnData) next).key, "target_tab_id")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                BtnData btnData = (BtnData) next;
                if (btnData != null && (str = btnData.value) != null) {
                    Iterator<T> it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (Intrinsics.areEqual(((BtnData) next2).key, "client_extra")) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    BtnData btnData2 = (BtnData) next2;
                    if (btnData2 == null || (str2 = btnData2.value) == null) {
                        str2 = "";
                    }
                    if (Intrinsics.areEqual("homepage_mall", str)) {
                        return str2;
                    }
                }
            }
        }
        return null;
    }

    public static void LIZ(JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, Map map, Map map2) {
        Long longOrNull;
        try {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("product_id");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("leaf_id");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        if (jSONArrayOptJSONArray.length() > 0 && !map.containsKey(strOptString)) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("product_id", strOptString);
                            jSONObject.put("category_ids", jSONArrayOptJSONArray);
                            jSONArray3.put(jSONObject);
                        }
                        if (!map2.containsKey(strOptString) && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString)) != null) {
                            jSONArray2.put(longOrNull.longValue());
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.ut.eco15", "appro5andcat7", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
