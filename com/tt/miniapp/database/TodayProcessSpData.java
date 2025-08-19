package com.tt.miniapp.database;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TodayProcessSpData {
    public static String getTodayString() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 86400000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(jCurrentTimeMillis);
        return StringBuilderCache.release(sb);
    }

    public static String getTodaySpData(String str, String str2) {
        return getTodaySpData(str, "all_user_share", str2);
    }

    public static void saveTodaySpData(String str, String str2) throws JSONException {
        saveTodaySpData(str, "all_user_share", str2);
    }

    public static String getTodaySpData(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("today_");
        sb.append(str);
        String spData = InnerHostProcessBridge.getSpData("MiniAppSpData", StringBuilderCache.release(sb), "");
        if (!TextUtils.isEmpty(spData)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(spData).optJSONObject(getTodayString());
                if (jSONObjectOptJSONObject == null) {
                    return str3;
                }
                return jSONObjectOptJSONObject.optString(str2, str3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.dat1.tod", "gtodspd", "java/lang/Exception", ProfileManager.VERSION);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("TodayProcessSpData", e.getMessage());
                }
            }
        }
        return str3;
    }

    public static void saveTodaySpData(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("today_");
            sb.append(str);
            String spData = InnerHostProcessBridge.getSpData("MiniAppSpData", StringBuilderCache.release(sb), "");
            if (!TextUtils.isEmpty(spData) && (jSONObject = new JSONObject(spData).optJSONObject(getTodayString())) != null) {
                jSONObject.putOpt(str2, str3);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.putOpt(str2, str3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt(getTodayString(), jSONObject);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("today_");
            sb2.append(str);
            InnerHostProcessBridge.saveSpData("MiniAppSpData", StringBuilderCache.release(sb2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.dat1.tod", "satodspd", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("TodayProcessSpData", e);
        }
    }
}
