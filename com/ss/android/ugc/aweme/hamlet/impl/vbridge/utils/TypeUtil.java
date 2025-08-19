package com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TypeUtil {
    public static boolean isJsonType(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.TypeUtil", "isJsonType", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static List convertToList(Object obj) {
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                arrayList.add(jSONArray.get(i));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.TypeUtil", "convertToList", "org/json/JSONException", ProfileManager.VERSION);
                VBridgeLogger.e("convertToList", e);
            }
        }
        return arrayList;
    }

    public static Map convertToMap(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, jSONObject.get(next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.TypeUtil", "con1tma", "org/json/JSONException", ProfileManager.VERSION);
                VBridgeLogger.e("convertToMap", e);
            }
        }
        return map;
    }

    public static HashMap convertToMapFromJson(Object obj) {
        JSONObject jSONObject;
        HashMap map = new HashMap();
        if (obj == null) {
            return map;
        }
        try {
            jSONObject = new JSONObject(obj.toString());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.vbridge.ut.TypeUtil", "convertToMapFromJson", "org/json/JSONException", ProfileManager.VERSION);
            VBridgeLogger.e("1-convertToMapFromJson", e);
            jSONObject = null;
        }
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, jSONObject.get(next));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ham.im.vbridge.ut.TypeUtil", "convertToMapFromJson", "org/json/JSONException", ProfileManager.VERSION);
                VBridgeLogger.e("2-convertToMapFromJson", e2);
            }
        }
        return map;
    }
}
