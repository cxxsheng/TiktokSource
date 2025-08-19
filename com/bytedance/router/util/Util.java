package com.bytedance.router.util;

import O.O;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RoutesConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class Util {
    public static boolean isLegalUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Uri.parse(str).isHierarchical();
    }

    public static int getAppVersionCode(Context context) {
        Bundle bundle;
        PackageManager packageManager = context.getPackageManager();
        int i = -1;
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, context.getPackageName(), 128);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                i = bundle.getInt("UPDATE_VERSION_CODE", -1);
                if (i > 0) {
                    return i;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.uti.uti4", "gappvecod", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, context.getPackageName(), 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ro.uti.uti4", "gappvecod", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
        }
        return i;
    }

    public static String getRealRouteUrl(String str) {
        Uri uri = Uri.parse(str);
        if (uri.isHierarchical()) {
            if (!TextUtils.isEmpty(uri.getScheme())) {
                return O.C("//", uri.getAuthority(), uri.getPath());
            }
            return str;
        }
        return null;
    }

    public static String getRouteUrl(String str) {
        Uri uri = Uri.parse(str);
        if (uri.isHierarchical()) {
            if (!TextUtils.isEmpty(uri.getScheme())) {
                return O.C(uri.getScheme(), "://", uri.getAuthority(), uri.getPath());
            }
            return O.C("//", uri.getAuthority(), uri.getPath());
        }
        return null;
    }

    public static Map<String, String> sliceUrlParams(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.e("Slice url params but the url is null!!!");
            return Collections.EMPTY_MAP;
        }
        Uri uri = Uri.parse(str);
        if (!uri.isHierarchical()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        for (String str2 : uri.getQueryParameterNames()) {
            if (!TextUtils.isEmpty(str2)) {
                String queryParameter = uri.getQueryParameter(str2);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                map.put(str2, queryParameter);
            }
        }
        return map;
    }

    public static String completeUrl(String str, String str2) {
        if (TextUtils.isEmpty(Uri.parse(str2).getScheme())) {
            if (str2.startsWith("//")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("://");
            sb2.append(str2);
            return StringBuilderCache.release(sb2);
        }
        return str2;
    }

    public static boolean isLegalUrl(String str, RoutesConfig routesConfig) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!uri.isHierarchical()) {
            return false;
        }
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme) || scheme.equals(routesConfig.getScheme())) {
            return true;
        }
        String[] otherSchemes = routesConfig.getOtherSchemes();
        if (otherSchemes != null && otherSchemes.length > 0) {
            for (String str2 : otherSchemes) {
                if (scheme.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
