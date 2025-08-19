package com.bytedance.router.net;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.dynamic.RouterConfig;
import com.bytedance.router.dynamic.ServerParam;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class SmartRouterApi {
    public static Map<String, String> sCommonParams;

    public static class ApiResult<T> {
        public int errorCode = -1;
        public T result;
    }

    public static boolean reportRouterConfig(Context context, ServerParam serverParam, RouterConfig routerConfig) {
        return false;
    }

    public static Map<String, String> getCommonParams(Context context) {
        Map<String, String> map = sCommonParams;
        if (map != null) {
            return map;
        }
        sCommonParams = new HashMap();
        try {
            sCommonParams.put("version_code", String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 128).versionCode));
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).metaData;
            if (bundle != null) {
                sCommonParams.put("update_version_code", String.valueOf(bundle.getInt("UPDATE_VERSION_CODE")));
            }
            sCommonParams.put("device_platform", "android");
            sCommonParams.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.ne.SmartRouterApi", "gcomp", "java/lang/Exception", ProfileManager.VERSION);
            sCommonParams = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return sCommonParams;
    }

    public static String getRouterConfigTag(Context context) {
        Map<String, String> commonParams = getCommonParams(context);
        String strRelease = "";
        if (commonParams == null) {
            return "";
        }
        String str = sCommonParams.get("version_code");
        String str2 = sCommonParams.get("update_version_code");
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        if (!TextUtils.isEmpty(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("_");
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public static ApiResult<RouterConfig> requestConfig(Context context, ServerParam serverParam) {
        return new ApiResult<>();
    }
}
