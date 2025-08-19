package com.bytedance.sdk.openadsdk.api.plugin;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class dz {
    public Map<String, Long> b = new HashMap();
    public long fo;
    public String yv;
    public long z;

    public long yv() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.fo;
        this.b.put(this.yv, Long.valueOf(jElapsedRealtime));
        return jElapsedRealtime;
    }

    public static dz yv(String str) {
        return new dz(str, SystemClock.elapsedRealtime());
    }

    public long fo(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.z;
        this.z = SystemClock.elapsedRealtime();
        this.b.put(str, Long.valueOf(jElapsedRealtime));
        return jElapsedRealtime;
    }

    public dz(String str, long j) {
        this.yv = str;
        this.fo = j;
        this.z = j;
    }

    public void yv(JSONObject jSONObject, long j) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        for (Map.Entry<String, Long> entry : this.b.entrySet()) {
            String key = entry.getKey();
            Long value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value.longValue() > j) {
                try {
                    jSONObject.put(key, value);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.openadsdk.api.plu.dz", "yv", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        }
    }
}
