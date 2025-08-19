package com.bytedance.apm6.consumer.slardar.send.downgrade;

import X.C1284320jPv;
import X.C1284350jPy;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm6.consumer.slardar.Constants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class DowngradeInfo {
    public long expireTime;
    public Map<LogType, SubInfo> mEventMap = new HashMap();

    /* loaded from: classes.dex */
    public static class SubInfo {
        public Map<String, JSONObject> aidMap = new HashMap();
        public boolean defaultRate;

        public JSONObject toJson() throws JSONException {
            int i;
            try {
                JSONObject jSONObject = new JSONObject();
                if (this.defaultRate) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("default", i);
                for (Map.Entry<String, JSONObject> entry : this.aidMap.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                return jSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.dow5.DowngradeInfo$SubInfo", "tj", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }

        public static SubInfo parse(JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            SubInfo subInfo = new SubInfo();
            boolean z = true;
            if (jSONObject.optInt("default", 1) != 1) {
                z = false;
            }
            subInfo.defaultRate = z;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.equals(next, "default") && (jSONObjectOptJSONObject = jSONObject.optJSONObject(next)) != null) {
                    subInfo.aidMap.put(next, jSONObjectOptJSONObject);
                }
            }
            return subInfo;
        }
    }

    public JSONObject toJson() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expire_time", this.expireTime);
            for (Map.Entry<LogType, SubInfo> entry : this.mEventMap.entrySet()) {
                jSONObject.put(entry.getKey().logType, entry.getValue().toJson());
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.sen4.dow5.DowngradeInfo", "tj", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static DowngradeInfo parse(JSONObject jSONObject) {
        if (C1284350jPy.LIZ()) {
            String str = Constants.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DowngradeRule=");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            C1284320jPv.LIZLLL(str, StringBuilderCache.release(sb));
        }
        DowngradeInfo downgradeInfo = new DowngradeInfo();
        long jOptLong = jSONObject.optLong("duration", 0L);
        long jOptLong2 = jSONObject.optLong("expire_time", 0L);
        if (jOptLong2 > 0) {
            downgradeInfo.expireTime = jOptLong2;
        } else {
            downgradeInfo.expireTime = System.currentTimeMillis() + (jOptLong * 1000);
        }
        LogType logType = LogType.OTHER_LOG_TYPE;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(logType.logType);
        if (jSONObjectOptJSONObject != null) {
            downgradeInfo.mEventMap.put(logType, SubInfo.parse(jSONObjectOptJSONObject));
        }
        LogType logType2 = LogType.SERVICE_MONITOR;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(logType2.logType);
        if (jSONObjectOptJSONObject2 != null) {
            downgradeInfo.mEventMap.put(logType2, SubInfo.parse(jSONObjectOptJSONObject2));
        }
        return downgradeInfo;
    }

    public enum LogType {
        OTHER_LOG_TYPE("other"),
        SERVICE_MONITOR("service_monitor");

        public final String logType;

        LogType(String str) {
            this.logType = str;
        }
    }
}
