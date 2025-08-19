package com.oplus.ocs.base.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.GlobalProxyLancet;

/* loaded from: classes46.dex */
public class ServiceCheck {
    public static final String a = "ServiceCheck";

    public static boolean a(Context context) {
        if (!a(context, "com.coloros.ocs.opencapabilityservice") && !a(context, "com.oplus.ocs")) {
            return false;
        }
        return true;
    }

    public static boolean b(Context context) {
        if (!b(context, "com.coloros.ocs.opencapabilityservice") && !b(context, "com.oplus.ocs")) {
            return false;
        }
        return true;
    }

    public static boolean a(Context context, String str) {
        try {
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 128).metaData;
            if (bundle != null && bundle.containsKey("ocs_internal") && bundle.getInt("ocs_internal", 0) == 1) {
                return true;
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            a.d(a, String.format("Unable to fetch metadata from teh manifest %s", e.getMessage()));
            return false;
        }
    }

    public static boolean check(Context context, String str) {
        try {
        } catch (PackageManager.NameNotFoundException unused) {
            a.d(a, String.format("%s not found", str));
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 128).uid != 0) {
            return true;
        }
        return false;
    }

    public static boolean b(Context context, String str) {
        try {
            Bundle bundle = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), str, 128).metaData;
            if (bundle != null && bundle.containsKey("ocs_internal") && bundle.containsKey("ocs_optimize")) {
                int i = bundle.getInt("ocs_internal", 0);
                int i2 = bundle.getInt("ocs_optimize", 0);
                if (i == 1 && i2 == 1) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            a.d(a, String.format("Unable to fetch metadata from teh manifest %s", e.getMessage()));
            return false;
        }
    }
}
