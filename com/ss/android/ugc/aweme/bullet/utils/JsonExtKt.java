package com.ss.android.ugc.aweme.bullet.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class JsonExtKt {
    public static final List<Object> LIZ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object map = jSONArray.get(i);
            if (map instanceof JSONArray) {
                map = LIZ((JSONArray) map);
            } else if (map instanceof JSONObject) {
                map = toMap((JSONObject) map);
            }
            Intrinsics.checkNotNull(map);
            arrayList.add(map);
        }
        return arrayList;
    }

    public static final Map<String, Object> toMap(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object map2 = jSONObject.get(next);
            if (map2 instanceof JSONArray) {
                map2 = LIZ((JSONArray) map2);
            } else if (map2 instanceof JSONObject) {
                map2 = toMap((JSONObject) map2);
            }
            map.put(next, map2);
        }
        return map;
    }

    public static final Map<String, String> LIZIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (jSONObject.optJSONObject(next) != null) {
                try {
                    Map<String, String> mapLIZIZ = LIZIZ(jSONObject.optJSONObject(next));
                    Intrinsics.checkNotNull(mapLIZIZ);
                    map.putAll(mapLIZIZ);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.ut.JsonExtKt", "tstrma", "java/lang/NullPointerException", ProfileManager.VERSION);
                    e.getMessage();
                }
            } else {
                map.put(next, jSONObject.optString(next));
            }
        }
        return map;
    }
}
