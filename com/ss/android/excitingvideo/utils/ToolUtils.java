package com.ss.android.excitingvideo.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.math.BigDecimal;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ToolUtils {
    public static Activity getActivity(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static JSONObject getExtraJsonObject(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = null;
        if (map != null && map.size() != 0) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey())) {
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    try {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.ToolUtils", "gexjob", "org/json/JSONException", ProfileManager.VERSION);
                        RewardLogUtils.error("" + e);
                    }
                }
            }
        }
        return jSONObject;
    }

    public static boolean isInstalledApp(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, ViewCompat.MEASURED_STATE_TOO_SMALL) == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.ToolUtils", "isins3app", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static StringBuffer formatNum(String str, Boolean bool) {
        String string;
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        BigDecimal bigDecimal = new BigDecimal("100");
        BigDecimal bigDecimal2 = new BigDecimal("10000");
        BigDecimal bigDecimal3 = new BigDecimal("100000000");
        BigDecimal bigDecimal4 = new BigDecimal(str);
        if (bool.booleanValue()) {
            if (bigDecimal4.compareTo(bigDecimal) != 0 && bigDecimal4.compareTo(bigDecimal) != 1) {
                stringBuffer.append(str);
                return stringBuffer;
            }
            stringBuffer.append("99+");
            return stringBuffer;
        }
        if (bigDecimal4.compareTo(bigDecimal2) == -1) {
            string = bigDecimal4.toString();
            str2 = "";
        } else if ((bigDecimal4.compareTo(bigDecimal2) != 0 || bigDecimal4.compareTo(bigDecimal2) != 1) && bigDecimal4.compareTo(bigDecimal3) != -1) {
            if (bigDecimal4.compareTo(bigDecimal3) != 0 && bigDecimal4.compareTo(bigDecimal3) != 1) {
                string = "";
                str2 = "";
            } else {
                string = bigDecimal4.divide(bigDecimal3).toString();
                str2 = "亿";
            }
        } else {
            string = bigDecimal4.divide(bigDecimal2).toString();
            str2 = "万";
        }
        if (!"".equals(string)) {
            int iIndexOf = string.indexOf(".");
            if (iIndexOf == -1) {
                stringBuffer.append(string);
                stringBuffer.append(str2);
            } else {
                int i = iIndexOf + 1;
                int i2 = i + 1;
                if (!"0".equals(string.substring(i, i2))) {
                    stringBuffer.append(string.substring(0, i2));
                    stringBuffer.append(str2);
                } else {
                    stringBuffer.append(string.substring(0, i - 1));
                    stringBuffer.append(str2);
                }
            }
        }
        if (stringBuffer.length() == 0) {
            stringBuffer.append("0");
        }
        return stringBuffer;
    }
}
