package com.ss.android.ugc.aweme.poi.lynx.element.rateimage;

import X.C16G3;
import X.C16G7;
import X.C207595165e;
import X.C396601Zh;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class RatePicturePreviewDataHelper {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"like", "like_cancel", "dislike", "dislike_cancel"});

    public static String LIZJ(C207595165e c207595165e) {
        Integer numValueOf;
        if (c207595165e != null && (numValueOf = Integer.valueOf(c207595165e.LIZ)) != null) {
            if (numValueOf.intValue() == 0) {
                return "picture";
            }
            if (numValueOf.intValue() == 4) {
                return UGCMonitor.TYPE_VIDEO;
            }
            return "";
        }
        return "";
    }

    public static List LIZIZ(List commentList) {
        Intrinsics.checkNotNullParameter(commentList, "commentList");
        ArrayList arrayList = new ArrayList();
        Iterator it = commentList.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((C16G7) it.next()).LJ);
        }
        return arrayList;
    }

    public static Map LIZLLL(Map map) {
        if (map == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (!(value instanceof String)) {
                value = FormatExtensionKtKt.toJSONString(value);
            }
            linkedHashMap.put(entry.getKey(), value);
        }
        return linkedHashMap;
    }

    public static List LJ(List list) {
        Map<String, Object> mapLIZ;
        C207595165e c207595165e;
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                JSONObject jSONObject = new JSONObject((String) it.next());
                String strOptString = jSONObject.optString("rate_id");
                String strOptString2 = jSONObject.optString("inner_feed_item_id", strOptString);
                int iOptInt = jSONObject.optInt("selected_index");
                String strOptString3 = jSONObject.optString("raw_data");
                String strOptString4 = jSONObject.optString("order", "");
                ArrayList arrayList2 = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("photo_list");
                if (jSONArrayOptJSONArray != null) {
                    KtSafeMethodExtensionKt.forEach(jSONArrayOptJSONArray, new ALambdaS926S0100000_42(arrayList2, (List<? extends List<String>>) 401));
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("media_type_list");
                if (jSONArrayOptJSONArray2 != null) {
                    int length = jSONArrayOptJSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        Object obj = jSONArrayOptJSONArray2.get(i);
                        if (Intrinsics.areEqual(obj, (Object) 0)) {
                            C207595165e c207595165e2 = (C207595165e) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i);
                            if (c207595165e2 != null) {
                                c207595165e2.LIZ = 0;
                            }
                        } else if (Intrinsics.areEqual(obj, (Object) 1) && (c207595165e = (C207595165e) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i)) != null) {
                            c207595165e.LIZ = 4;
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("track_params");
                if (jSONObjectOptJSONObject != null) {
                    mapLIZ = C396601Zh.LIZ(jSONObjectOptJSONObject);
                } else {
                    mapLIZ = null;
                }
                Map mapLIZLLL = LIZLLL(mapLIZ);
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString2);
                Intrinsics.checkNotNull(strOptString3);
                Intrinsics.checkNotNull(strOptString4);
                arrayList.add(new C16G7(strOptString, strOptString2, iOptInt, strOptString3, arrayList2, strOptString4, mapLIZLLL));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ly.el.rat.rat1", "pacom1dli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }

    public static List LIZ(int i, List commentList) {
        Intrinsics.checkNotNullParameter(commentList, "commentList");
        ArrayList arrayList = new ArrayList();
        Iterator it = commentList.iterator();
        while (it.hasNext()) {
            C16G3 c16g3 = new C16G3(i, (C16G7) it.next());
            arrayList.add(c16g3);
            i = c16g3.LIZ() + 1;
        }
        return arrayList;
    }
}
