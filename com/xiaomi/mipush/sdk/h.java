package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.xiaomi.push.av;

/* loaded from: classes3.dex */
public class h {
    public static int a = -1;

    public static boolean a() {
        try {
            String str = (String) av.a("android.os.SystemProperties", FetchV3Method.METHOD_GET, "ro.build.hw_emui_api_level", "");
            if (!TextUtils.isEmpty(str)) {
                if (Integer.parseInt(str) >= 9) {
                    return true;
                }
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
        return false;
    }

    public static q a(Context context) {
        if (m1175a(context)) {
            return q.HUAWEI;
        }
        if (c(context)) {
            return q.OPPO;
        }
        if (d(context)) {
            return q.VIVO;
        }
        return q.OTHER;
    }

    public static boolean c(Context context) {
        boolean zBooleanValue = false;
        Object objA = av.a("com.xiaomi.assemble.control.COSPushManager", "isSupportPush", context);
        if (objA != null && (objA instanceof Boolean)) {
            zBooleanValue = ((Boolean) Boolean.class.cast(objA)).booleanValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("color os push  is avaliable ? :");
        sb.append(zBooleanValue);
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        return zBooleanValue;
    }

    public static boolean d(Context context) {
        boolean zBooleanValue = false;
        Object objA = av.a("com.xiaomi.assemble.control.FTOSPushManager", "isSupportPush", context);
        if (objA != null && (objA instanceof Boolean)) {
            zBooleanValue = ((Boolean) Boolean.class.cast(objA)).booleanValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fun touch os push  is avaliable ? :");
        sb.append(zBooleanValue);
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        return zBooleanValue;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1175a(Context context) {
        try {
            if (context.getPackageManager().getServiceInfo(new ComponentName(HuaweiApiAvailability.SERVICES_PACKAGE, "com.huawei.hms.core.service.HMSCoreService"), 128) != null) {
                if (a()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean b(Context context) {
        boolean z;
        int i;
        Object objA = av.a(av.a("com.google.android.gms.common.GoogleApiAvailability", "getInstance", new Object[0]), "isGooglePlayServicesAvailable", context);
        Object objA2 = av.a("com.google.android.gms.common.ConnectionResult", "SUCCESS");
        if (objA2 != null && (objA2 instanceof Integer)) {
            int iIntValue = ((Integer) Integer.class.cast(objA2)).intValue();
            if (objA != null) {
                if (objA instanceof Integer) {
                    if (((Integer) Integer.class.cast(objA)).intValue() == iIntValue) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    a = i;
                } else {
                    a = 0;
                    com.xiaomi.channel.commonutils.logger.b.c("google service is not avaliable");
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is google service can be used");
            if (a > 0) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            if (a <= 0) {
                return false;
            }
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.c("google service is not avaliable");
        a = 0;
        return false;
    }
}
