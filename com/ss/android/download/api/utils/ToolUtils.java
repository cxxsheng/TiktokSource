package com.ss.android.download.api.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ToolUtils {
    public static JSONObject copyJson(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        copyJson(jSONObject, jSONObject2);
        return jSONObject2;
    }

    public static String getNotEmptyStr(String... strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }

    public static boolean isApkDownloadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        if (TextUtils.isEmpty(lastPathSegment)) {
            return true;
        }
        return lastPathSegment.endsWith(".apk");
    }

    public static JSONObject mergeJson(JSONObject... jSONObjectArr) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectArr != null && jSONObjectArr.length != 0) {
            for (JSONObject jSONObject2 : jSONObjectArr) {
                if (jSONObject2 != null) {
                    copyJson(jSONObject2, jSONObject);
                }
            }
        }
        return jSONObject;
    }

    public static String getComplianceDataFromLogExtra(String str) {
        String strOptString = "";
        if (TextUtils.isEmpty(str)) {
            GlobalInfo.getTTMonitor().monitorDataError("parseComplianceData empty LogExtra");
            return "";
        }
        try {
            strOptString = new JSONObject(str).optString("compliance_data");
            return strOptString;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.do.api.ut.ToolUtils", "getComplianceDataFromLogExtra", "org/json/JSONException", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(false, true, e, "parseComplianceData error");
            return strOptString;
        }
    }

    public static long optLong(JSONObject jSONObject, String str) {
        long jLongValue = 0;
        if (jSONObject == null) {
            return 0L;
        }
        try {
            jLongValue = Long.valueOf(jSONObject.optString(str)).longValue();
            return jLongValue;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.do.api.ut.ToolUtils", "optlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return jLongValue;
        }
    }

    public static boolean shouldDownloadWithPatchApply(DownloadSetting downloadSetting, String str) {
        if (downloadSetting != null && downloadSetting.optInt("apk_update_handler_enable", 1) == 1) {
            return "application/ttpatch".equals(str);
        }
        return false;
    }

    public static JSONObject copyJson(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.do.api.ut.ToolUtils", "copyJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject2;
    }

    public static Drawable getIconByPackageName(Context context, String str) {
        Drawable applicationIcon = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            applicationIcon = packageManager.getApplicationIcon(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, 128));
            return applicationIcon;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.do.api.ut.ToolUtils", "getIconByPackageName", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return applicationIcon;
        }
    }

    public static String getNameByPackageName(Context context, String str) {
        String string = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            string = packageManager.getApplicationLabel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, 128)).toString();
            return string;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.do.api.ut.ToolUtils", "getNameByPackageName", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return string;
        }
    }
}
