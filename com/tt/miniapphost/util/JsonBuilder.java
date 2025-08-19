package com.tt.miniapphost.util;

import android.text.TextUtils;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class JsonBuilder {
    public Map<String, Object> mKeyValues;
    public JSONObject mObject;

    public String toString() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(build());
    }

    public JsonBuilder() {
        this.mKeyValues = new ArrayMap();
        this.mObject = new JSONObject();
    }

    public JSONObject build() throws JSONException {
        try {
            for (Map.Entry<String, Object> entry : this.mKeyValues.entrySet()) {
                this.mObject.put(entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.JsonBuilder", "bu", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
        return this.mObject;
    }

    public JsonBuilder(JSONObject jSONObject) {
        this.mKeyValues = new ArrayMap();
        if (jSONObject == null) {
            this.mObject = new JSONObject();
        } else {
            this.mObject = jSONObject;
        }
    }

    public JsonBuilder(String str) {
        this.mKeyValues = new ArrayMap();
        try {
            if (TextUtils.isEmpty(str)) {
                this.mObject = new JSONObject();
            } else {
                this.mObject = new JSONObject(str);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.uti.JsonBuilder", "<i", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            this.mObject = new JSONObject();
        }
    }

    public JsonBuilder put(String str, Object obj) {
        this.mKeyValues.put(str, obj);
        return this;
    }

    public JsonBuilder putIfNotNull(String str, Object obj) {
        if (obj == null) {
            return this;
        }
        if ((obj instanceof String) && ((String) obj).length() == 0) {
            return this;
        }
        this.mKeyValues.put(str, obj);
        return this;
    }
}
