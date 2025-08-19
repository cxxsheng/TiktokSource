package com.ss.avframework.utils;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsonUtils {
    public static <T> T valueForKeyPath(JSONObject jSONObject, String str) {
        return (T) valueForKeyPath((Object) jSONObject, str);
    }

    public static <T> T valueForKeyPath(JSONArray jSONArray, String str) {
        return (T) valueForKeyPath((Object) jSONArray, str);
    }

    public static void mergeJson(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject.has(next)) {
                    Object obj2 = jSONObject.get(next);
                    if ((obj2 instanceof JSONObject) && (obj instanceof JSONObject)) {
                        mergeJson((JSONObject) obj2, (JSONObject) obj);
                    } else if ((obj2 instanceof JSONArray) && obj != null) {
                        JSONArray jSONArray = (JSONArray) obj2;
                        if (obj instanceof JSONArray) {
                            JSONArray jSONArray2 = (JSONArray) obj;
                            for (int i = 0; i < jSONArray2.length(); i++) {
                                jSONArray.put(jSONArray2.get(i));
                            }
                        } else {
                            jSONArray.put(obj);
                        }
                    } else {
                        jSONObject.remove(next);
                        jSONObject.put(next, obj);
                    }
                } else {
                    jSONObject.put(next, obj);
                }
            }
        }
    }

    public static <T> T valueForKeyPath(Object obj, String str) throws Exception {
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length != 0) {
            for (String str2 : strArrSplit) {
                if (!str2.isEmpty()) {
                    if (obj instanceof JSONObject) {
                        obj = (T) ((JSONObject) obj).get(str2);
                    } else if (obj instanceof JSONArray) {
                        try {
                            obj = ((JSONArray) obj).get(Integer.parseInt(str2));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.av.ut.JsonUtils", "valueForKeyPath", "java/lang/Throwable", ProfileManager.VERSION);
                            throw new Exception(O.C("Parse key \"", str2, "\" to int failed."));
                        }
                    } else {
                        throw new Exception(O.C("Try to search key \"", str2, "\" on a non json object/array"));
                    }
                } else {
                    throw new Exception("Invalid key path: key should not be empty.");
                }
            }
            return (T) obj;
        }
        throw new Exception(O.C("Invalid key path: \"", str, "\""));
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int compareJson(java.lang.Object r11, java.lang.Object r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.utils.JsonUtils.compareJson(java.lang.Object, java.lang.Object):int");
    }
}
