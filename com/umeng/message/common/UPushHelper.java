package com.umeng.message.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import java.io.Closeable;

/* loaded from: classes3.dex */
public class UPushHelper {
    public static void safeClose(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean a(PackageManager packageManager, ComponentName componentName) {
        try {
            int componentEnabledSetting = packageManager.getComponentEnabledSetting(componentName);
            if (componentEnabledSetting != 1 && componentEnabledSetting != 0) {
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void enableService(Context context, Class<?> cls) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || packageManager.getApplicationEnabledSetting(context.getPackageName()) <= -1) {
                return;
            }
            ComponentName componentName = new ComponentName(context, cls);
            if (a(packageManager, componentName)) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }
}
