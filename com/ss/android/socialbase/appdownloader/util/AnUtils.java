package com.ss.android.socialbase.appdownloader.util;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AnUtils {
    public static final HashMap<String, AppUtils.AppInfo> sInstalledPackage = new HashMap<>();

    public static boolean checkSecure(JSONObject jSONObject) {
        if (jSONObject == null || SecurityUtils.isSecure() || jSONObject.optInt("scy_mode") != 1) {
            return true;
        }
        return false;
    }

    public static boolean checkShouldOpenAH(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.optInt("dynamic_mode", 0) == 0 || !RomUtils.isVivo()) {
            return true;
        }
        return VIVOUtils.shouldInsertInstallPassword();
    }

    public static AppUtils.AppInfo getPackageInfo(String str) {
        HashMap<String, AppUtils.AppInfo> map = sInstalledPackage;
        if (map.containsKey(str)) {
            AppUtils.AppInfo appInfo = map.get(str);
            if (appInfo != null) {
                return appInfo;
            }
        } else {
            AppUtils.AppInfo appInfo2 = AppUtils.getAppInfo(str);
            map.put(str, appInfo2);
            if (appInfo2 != null) {
                return appInfo2;
            }
        }
        return null;
    }

    public static boolean checkAnConfig(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("device_requirements");
        if (!checkOsApiLevel(jSONObject) || !checkRequirements(jSONArrayOptJSONArray) || !checkSecure(jSONObject) || !checkShouldOpenAH(jSONObject)) {
            return false;
        }
        return true;
    }

    public static boolean checkDeviceRomMatch(JSONObject jSONObject) {
        if (jSONObject == null) {
            return true;
        }
        String strOptString = jSONObject.optString("device_rom");
        if (TextUtils.isEmpty(strOptString)) {
            return true;
        }
        String name = RomUtils.getName();
        if (!TextUtils.isEmpty(name) && strOptString.toLowerCase().contains(name.toLowerCase())) {
            return true;
        }
        return false;
    }

    public static AppUtils.AppInfo queryPackageInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                AppUtils.AppInfo packageInfo = getPackageInfo(str);
                if (packageInfo != null) {
                    return packageInfo;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.AnUtils", "queryPackageInfo", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }

    public static boolean checkOsApiLevel(JSONObject jSONObject) throws NumberFormatException {
        if (jSONObject == null) {
            return true;
        }
        int i = Build.VERSION.SDK_INT;
        String strOptString = jSONObject.optString("allow_os_api_range");
        int iOptInt = jSONObject.optInt("min_os_api", -1);
        if (!TextUtils.isEmpty(strOptString)) {
            try {
                String[] strArrSplit = strOptString.split("[-,]");
                for (int i2 = 0; i2 < strArrSplit.length; i2 += 2) {
                    int i3 = Integer.parseInt(strArrSplit[i2]);
                    int i4 = Integer.parseInt(strArrSplit[i2 + 1]);
                    if (i >= i3 && i <= i4) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.AnUtils", "checkOsApiLevel", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return false;
        }
        if (iOptInt <= 0 || i >= iOptInt) {
            return true;
        }
        return false;
    }

    public static boolean checkRequirements(JSONArray jSONArray) {
        int length;
        if (jSONArray == null || (length = jSONArray.length()) == 0) {
            return true;
        }
        boolean zIsVersionFit = false;
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("package_names");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("version_allow");
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("version_block");
                String strOptString2 = jSONObjectOptJSONObject.optString("allow_version_range");
                if (TextUtils.isEmpty(strOptString)) {
                    return false;
                }
                for (String marketPackageName : strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    if ("market".equals(marketPackageName)) {
                        marketPackageName = RomUtils.getMarketPackageName();
                    }
                    AppUtils.AppInfo packageInfo = getPackageInfo(marketPackageName);
                    if (packageInfo != null && !(zIsVersionFit = isVersionFit(jSONArrayOptJSONArray, jSONArrayOptJSONArray2, strOptString2, packageInfo))) {
                        return false;
                    }
                }
            }
        }
        return zIsVersionFit;
    }

    public static boolean jsonArrayContain(JSONArray jSONArray, String str) {
        if (jSONArray != null && str != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (str.equalsIgnoreCase(jSONArray.optString(i).trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean enableAmPlan(JSONArray jSONArray, String str) {
        if (jSONArray != null && !TextUtils.isEmpty(str)) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && str.equals(jSONObjectOptJSONObject.optString("type")) && checkAnConfig(jSONObjectOptJSONObject)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean modifyPackageName(JSONObject jSONObject, Context context, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (TextUtils.isEmpty(str) || context == null || jSONObject == null || Build.VERSION.SDK_INT >= 30 || (RomUtils.aboveMiuiV12() && !RomUtils.isMiuiV12())) {
            return false;
        }
        String strOptString = jSONObject.optString("s");
        try {
            String strDecrypt = DecryptUtils.decrypt(jSONObject.optString("az"), strOptString);
            String strDecrypt2 = DecryptUtils.decrypt(jSONObject.optString("ba"), strOptString);
            Field declaredField = ContextWrapper.class.getDeclaredField(strDecrypt);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(context);
            Field declaredField2 = obj.getClass().getDeclaredField(strDecrypt2);
            declaredField2.setAccessible(true);
            declaredField2.set(obj, str);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.AnUtils", "modifyPackageName", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isVersionFit(JSONArray jSONArray, JSONArray jSONArray2, String str, AppUtils.AppInfo appInfo) throws NumberFormatException {
        String versionName = appInfo.getVersionName();
        int versionCode = appInfo.getVersionCode();
        String str2 = versionCode + "_" + versionName;
        if (!TextUtils.isEmpty(str)) {
            try {
                String[] strArrSplit = str.split("[-,]");
                for (int i = 0; i < strArrSplit.length; i += 2) {
                    int i2 = Integer.parseInt(strArrSplit[i]);
                    int i3 = Integer.parseInt(strArrSplit[i + 1]);
                    if (versionCode >= i2 && versionCode <= i3) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.AnUtils", "isVersionFit", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else if (jSONArray != null && jSONArray.length() > 0) {
            if (jsonArrayContain(jSONArray, str2)) {
                return true;
            }
        } else if (jSONArray2 != null && jSONArray2.length() > 0 && !jsonArrayContain(jSONArray2, str2)) {
            return true;
        }
        return false;
    }
}
