package com.bytedance.crash.entity;

import X.C1260250in6;
import X.C1265410ivQ;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class CrashBody {
    public JSONObject mCrashJson;
    public Header mHeader;

    public Header getHeader() {
        return this.mHeader;
    }

    public JSONObject getJson() {
        return this.mCrashJson;
    }

    public JSONObject getHeaderJson() {
        return this.mCrashJson.optJSONObject("header");
    }

    public CrashBody() {
        this.mCrashJson = new JSONObject();
        this.mHeader = new Header();
    }

    public void setJson(JSONObject jSONObject) {
        this.mCrashJson = jSONObject;
    }

    public CrashBody(JSONObject jSONObject) {
        this.mCrashJson = jSONObject;
    }

    public CrashBody setAppStartTime(long j) {
        setAppStartTime(j, 0L);
        return this;
    }

    public CrashBody setHeader(Header header) throws JSONException {
        put("header", header.getJson());
        this.mHeader = header;
        return this;
    }

    public CrashBody addCustom(String str, String str2) throws JSONException {
        putInJson(this.mCrashJson, "custom", str, str2);
        return this;
    }

    public CrashBody addCustomLong(String str, JSONArray jSONArray) throws JSONException {
        C1260250in6.LIZ(getJson(), str, jSONArray);
        return this;
    }

    public CrashBody addFilter(String str, String str2) {
        putInJson(this.mCrashJson, "filters", str, str2);
        return this;
    }

    public void put(String str, Object obj) throws JSONException {
        C1265410ivQ.LJIIIZ(this.mCrashJson, str, obj);
    }

    public CrashBody addCustomLong(String str, List<String> list) {
        if (list == null) {
            return this;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        addCustomLong(str, jSONArray);
        return this;
    }

    public CrashBody setAppStartTime(long j, long j2) {
        try {
            put("app_start_time", Long.valueOf(j));
            if (j2 != 0) {
                put("app_start_up_time", Long.valueOf(j2));
            }
            put("app_start_time_readable", new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.getDefault()).format(new Date(j)));
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.ent1.CrashBody", "setAppStartTime", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return this;
        }
    }

    public static void putInJson(JSONObject jSONObject, String str, String str2, Object obj) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            C1265410ivQ.LJIIIZ(jSONObject, str, jSONObjectOptJSONObject);
        }
        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject, str2, obj);
    }
}
