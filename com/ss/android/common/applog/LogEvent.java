package com.ss.android.common.applog;

import X.C1778320wGh;
import X.C20469114wQ;
import X.C21657319ia;
import X.C21674719lO;
import X.C21674819lP;
import android.text.TextUtils;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.db.ColName;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class LogEvent extends C1778320wGh {

    @ColName("category")
    public String category;

    @ColName("event_stained")
    public int event_stained;

    @ColName("ext_json")
    public String ext_json;

    @ColName("ext_value")
    public long ext_value;

    @ColName("")
    public long id;

    @ColName("")
    public boolean instant_only;

    @ColName("label")
    public String label;

    @ColName("")
    public boolean mHasTimelySend;

    @ColName("monitor_id")
    public long monitor_id;

    @ColName("page_info")
    public String page_info;

    @ColName("priority")
    public int priority;

    @ColName("session_id")
    public long session_id;

    @ColName("tag")
    public String tag;

    @ColName("event_index")
    public long teaEventIndex;

    @ColName("timestamp")
    public long timestamp;

    @ColName("uid")
    public long uid;

    @ColName("user_id")
    public long user_id;

    @ColName("user_is_auth")
    public int user_is_auth;

    @ColName("user_is_login")
    public int user_is_login;

    @ColName("user_type")
    public int user_type;

    @ColName("value")
    public long value;

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject;
        C21674819lP c21674819lPLIZ;
        C21674819lP c21674819lPLIZ2;
        if (!StringUtils.isEmpty(this.ext_json)) {
            try {
                jSONObject = new JSONObject(this.ext_json);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.LogEvent", "tj", "java/lang/Exception", ProfileManager.VERSION);
                C21657319ia.LIZ.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String userUniqueId = AppLog.getUserUniqueId();
        boolean enableEventUserId = AppLog.getEnableEventUserId();
        if ("event_v3".equalsIgnoreCase(this.category)) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject.has("nt")) {
                    jSONObject2.put("nt", jSONObject.optInt("nt"));
                }
                jSONObject.remove("nt");
                jSONObject.remove("_event_v3");
                if (enableEventUserId || this.user_id > 0) {
                    jSONObject2.put("user_id", this.user_id);
                }
                if (enableEventUserId || this.user_is_login > 0) {
                    jSONObject2.put("user_is_login", this.user_is_login);
                }
                if (enableEventUserId || this.user_type > 0) {
                    jSONObject2.put("user_type", this.user_type);
                }
                if (enableEventUserId || this.user_is_auth > 0) {
                    jSONObject2.put("user_is_auth", this.user_is_auth);
                }
                if (enableEventUserId || this.uid > 0) {
                    jSONObject2.put("uid", this.uid);
                }
                if (!TextUtils.isEmpty(userUniqueId)) {
                    jSONObject2.put("user_unique_id", userUniqueId);
                }
                if (jSONObject.has("ab_sdk_version")) {
                    jSONObject2.put("ab_sdk_version", jSONObject.optString("ab_sdk_version"));
                    jSONObject.remove("ab_sdk_version");
                }
                jSONObject2.put("event", this.tag);
                jSONObject2.put("params", jSONObject);
                jSONObject2.put("event_id", this.id);
                long j = this.monitor_id;
                if (j > 0) {
                    jSONObject2.put("monitor_id", String.valueOf(j));
                }
                int i = this.event_stained;
                if (i > 0) {
                    jSONObject2.put("event_stained", i);
                }
                jSONObject2.put("tea_event_index", this.teaEventIndex);
                jSONObject2.put("local_time_ms", this.timestamp);
                jSONObject2.put("session_id", this.session_id);
                jSONObject2.put("datetime", AppLog.formatDate(this.timestamp));
                if (!TextUtils.isEmpty(this.page_info) && (c21674819lPLIZ2 = C21674719lO.LIZ(this.page_info)) != null) {
                    c21674819lPLIZ2.LIZ(jSONObject2);
                }
                return jSONObject2;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.com.app1.LogEvent", "tj", "java/lang/Exception", ProfileManager.VERSION);
                C20469114wQ c20469114wQ = C21657319ia.LIZ;
                c20469114wQ.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
                c20469114wQ.LJIIJJI("pack event_v3 exception", e2, true);
                return jSONObject;
            }
        }
        try {
            jSONObject.put("category", this.category);
            jSONObject.put("tag", this.tag);
            if (!StringUtils.isEmpty(this.label)) {
                jSONObject.put("label", this.label);
            }
            long j2 = this.value;
            if (j2 != 0) {
                jSONObject.put("value", j2);
            }
            long j3 = this.ext_value;
            if (j3 != 0) {
                jSONObject.put("ext_value", j3);
            }
            if (enableEventUserId || this.user_id > 0) {
                jSONObject.put("user_id", this.user_id);
            }
            if (enableEventUserId || this.user_is_login > 0) {
                jSONObject.put("user_is_login", this.user_is_login);
            }
            if (enableEventUserId || this.user_type > 0) {
                jSONObject.put("user_type", this.user_type);
            }
            if (enableEventUserId || this.user_is_auth > 0) {
                jSONObject.put("user_is_auth", this.user_is_auth);
            }
            if (enableEventUserId || this.uid > 0) {
                jSONObject.put("uid", this.uid);
            }
            if (!TextUtils.isEmpty(userUniqueId)) {
                jSONObject.put("user_unique_id", userUniqueId);
            }
            jSONObject.put("session_id", this.session_id);
            jSONObject.put("datetime", AppLog.formatDate(this.timestamp));
            jSONObject.put("event_id", this.id);
            long j4 = this.monitor_id;
            if (j4 > 0) {
                jSONObject.put("monitor_id", String.valueOf(j4));
            }
            int i2 = this.event_stained;
            if (i2 > 0) {
                jSONObject.put("event_stained", i2);
            }
            if (!TextUtils.isEmpty(this.page_info) && (c21674819lPLIZ = C21674719lO.LIZ(this.page_info)) != null) {
                c21674819lPLIZ.LIZ(jSONObject);
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.LogEvent", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            C20469114wQ c20469114wQ2 = C21657319ia.LIZ;
            c20469114wQ2.LJ(StatsCountKeys.JSON_ERROR_COUNT, 1);
            c20469114wQ2.LJIIJJI("pack v1 event exception", th, true);
            return jSONObject;
        }
    }
}
