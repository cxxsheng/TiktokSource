package com.bytedance.ug.sdk.luckydog.api.util;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import java.util.List;

/* loaded from: classes19.dex */
public class SchemaUtils {
    public static boolean isLuckyDogContainerSchema(String str) {
        if (!isLuckyCatUrl(str) && !isLuckyCatLynxUrl(str) && !isLuckyCatLynxPopupUrl(str)) {
            return false;
        }
        return true;
    }

    public static boolean isLuckyCatUrl(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri uri = Uri.parse(str);
            boolean zLIZ = LIZ(uri.getScheme());
            String host = uri.getHost();
            if (!zLIZ) {
                return false;
            }
            if (!"polaris".equals(host)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.SchemaUtils", "isLuckyCatUrl", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean isProxySchema(String str) {
        if (!TextUtils.isEmpty(str) && Uri.parse(str) != null) {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            List<String> pathSegments = uri.getPathSegments();
            if ("polaris".equals(host) && pathSegments != null && !pathSegments.isEmpty()) {
                return "proxy".equalsIgnoreCase(pathSegments.get(0));
            }
        }
        return false;
    }

    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ("sslocal".equals(str)) {
            return true;
        }
        int appId = LuckyDogApiConfigManager.INSTANCE.getAppId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(appId);
        if (str.equals(StringBuilderCache.release(sb))) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("polaris");
        sb2.append(appId);
        if (!str.equals(StringBuilderCache.release(sb2))) {
            return false;
        }
        return true;
    }

    public static boolean isLuckyCatLynxPopupUrl(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        boolean zLIZ = LIZ(uri.getScheme());
        String host = uri.getHost();
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() > 0) {
            str2 = pathSegments.get(0);
        } else {
            str2 = "";
        }
        if (!zLIZ || !"polaris".equals(host)) {
            return false;
        }
        if (!"lynx_popup".equals(str2) && !"lynxview_popup".equals(str2)) {
            return false;
        }
        return true;
    }

    public static boolean isLuckyCatLynxUrl(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri uri = Uri.parse(str);
            boolean zLIZ = LIZ(uri.getScheme());
            String host = uri.getHost();
            List<String> pathSegments = uri.getPathSegments();
            String str2 = "";
            if (pathSegments.size() > 0) {
                str2 = pathSegments.get(0);
            }
            if (!zLIZ || !"polaris".equals(host)) {
                return false;
            }
            if (!"lynx".equals(str2) && !"lynxview".equals(str2)) {
                if (!"lynx_page".equals(str2)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.uti.SchemaUtils", "isLuckyCatLynxUrl", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static String appendParam(String str, String str2) {
        String strRelease;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (str.contains("?")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("&");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("?");
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(str2);
            return StringBuilderCache.release(sb3);
        }
        return str;
    }
}
