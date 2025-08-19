package com.huawei.hms.aaid.utils;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.opendevice.d;
import com.huawei.hms.opendevice.g;
import com.huawei.hms.opendevice.i;
import com.huawei.hms.opendevice.j;
import com.huawei.hms.opendevice.k;
import com.huawei.hms.opendevice.m;
import com.huawei.hms.support.log.HMSLog;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes3.dex */
public class BaseUtils {
    public static void initSecret(Context context) {
        j.a(context);
    }

    public static void deleteAllTokenCache(Context context) {
        i.a(context).a();
    }

    public static void clearSubjectIds(Context context) {
        i.a(context).removeKey("subjectId");
    }

    public static boolean getProxyInit(Context context) {
        return i.a(context).getBoolean("_proxy_init");
    }

    public static String[] getSubjectIds(Context context) {
        String string = i.a(context).getString("subjectId");
        if (TextUtils.isEmpty(string)) {
            return new String[0];
        }
        return string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
    }

    public static boolean isMainProc(Context context) throws IOException {
        String strA = d.a(context);
        String str = context.getApplicationInfo().processName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("main process name: ");
        sb.append(str);
        sb.append(", current process name: ");
        sb.append(strA);
        HMSLog.i("BaseUtils", StringBuilderCache.release(sb));
        return str.equals(strA);
    }

    public static void reportAaidToken(Context context, String str) {
        m.a(context, str);
    }

    public static void delLocalToken(Context context, String str) {
        i.a(context).c(str);
    }

    public static void deleteCacheData(Context context, String str) {
        i.a(context).removeKey(str);
    }

    public static String getLocalToken(Context context, String str) {
        return i.a(context).b(str);
    }

    public static void saveProxyInit(Context context, boolean z) {
        i.a(context).saveBoolean("_proxy_init", z);
    }

    public static void saveToken(Context context, String str, String str2) {
        i.a(context).b(str, str2);
    }

    public static String getCacheData(Context context, String str, boolean z) {
        if (z) {
            return i.a(context).a(str);
        }
        return i.a(context).getString(str);
    }

    public static String sendPostRequest(Context context, String str, String str2, Map<String, String> map) {
        return g.a(context, str, str2, map);
    }

    public static boolean saveCacheData(Context context, String str, String str2, boolean z) {
        if (z) {
            return i.a(context).a(str, str2);
        }
        return i.a(context).saveString(str, str2);
    }

    public static String getBaseUrl(Context context, String str, String str2, String str3, String str4) {
        return k.a(context, str, str2, str3, str4);
    }
}
