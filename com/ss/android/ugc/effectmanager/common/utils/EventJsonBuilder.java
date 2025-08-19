package com.ss.android.ugc.effectmanager.common.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class EventJsonBuilder {
    public HashMap<String, Object> mHashMap = new HashMap<>();

    public static void check(Object obj) {
    }

    public HashMap<String, Object> getHasMap() {
        return this.mHashMap;
    }

    public static EventJsonBuilder newBuilder() {
        return new EventJsonBuilder();
    }

    public synchronized JSONObject build() {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.eve14", "bu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
        return new JSONObject(this.mHashMap);
    }

    public static EventJsonBuilder fromJSONObject(JSONObject jSONObject) {
        EventJsonBuilder eventJsonBuilderNewBuilder = newBuilder();
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    eventJsonBuilderNewBuilder.addValuePair(next, JSONObjectProtectorUtils.getString(jSONObject, next));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.eve14", "fjsonob", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
        return eventJsonBuilderNewBuilder;
    }

    public EventJsonBuilder addValuePair(String str, Float f) {
        check(this.mHashMap.put(str, f));
        return this;
    }

    public EventJsonBuilder addValuePair(String str, List<String> list) {
        check(this.mHashMap.put(str, list));
        return this;
    }

    public EventJsonBuilder addValuePair(String str, Integer num) {
        check(this.mHashMap.put(str, num));
        return this;
    }

    public EventJsonBuilder addValuePair(String str, String str2) {
        check(this.mHashMap.put(str, str2));
        return this;
    }

    public EventJsonBuilder addValuePair(String str, Double d) {
        check(this.mHashMap.put(str, d));
        return this;
    }

    public EventJsonBuilder addValuePair(String str, Boolean bool) {
        check(this.mHashMap.put(str, bool));
        return this;
    }

    public EventJsonBuilder addValuePair(String str, Long l) {
        check(this.mHashMap.put(str, l));
        return this;
    }
}
