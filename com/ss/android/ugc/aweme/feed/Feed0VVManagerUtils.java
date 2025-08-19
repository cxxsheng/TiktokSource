package com.ss.android.ugc.aweme.feed;

import X.C0IJF;
import X.InterfaceC20119213h5;
import android.app.Activity;
import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes36.dex */
public class Feed0VVManagerUtils {
    public static volatile Boolean LIZ = null;
    public static InterfaceC20119213h5 LIZIZ = null;
    public static int LIZJ = -1;
    public static PAGE LIZLLL = PAGE.FEED;
    public static long LJ = -1;
    public static long LJFF = -1;

    public static String LIZJ() {
        return LIZLLL.name();
    }

    public static String LIZIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity.getClass().getSimpleName();
        }
        return null;
    }

    public static int LIZ() {
        int i = LIZJ;
        if (i >= 0) {
            return i;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.getApplicationContext() == null) {
            return -1;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "prefs_feed_check", 0);
        if (isFirstInstallAndFirstLaunch().booleanValue()) {
            LIZJ = 0;
            sharedPreferences.edit().putInt("key_launch_times_record", LIZJ + 1).apply();
            sharedPreferences.edit().putLong("key_first_launch_time", System.currentTimeMillis()).apply();
        } else {
            int i2 = sharedPreferences.getInt("key_launch_times_record", -1);
            if (i2 < 0 || i2 >= 100000) {
                LIZJ = 100000;
            } else {
                LIZJ = i2;
                sharedPreferences.edit().putInt("key_launch_times_record", LIZJ + 1).apply();
            }
        }
        return LIZJ;
    }

    public static Boolean isFirstInstallAndFirstLaunch() {
        if (LIZ == null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (appContextManager.getApplicationContext() != null) {
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "prefs_feed_check", 0);
                boolean z = sharedPreferences.getBoolean("key_first_launch", true);
                if (LIZ == null) {
                    LIZ = Boolean.valueOf(z);
                }
                if (LIZ.booleanValue()) {
                    C0IJF.LJIIL().LJII(appContextManager.getApplicationContext(), "key_new_user", true);
                }
                sharedPreferences.edit().putBoolean("key_first_launch", false).apply();
                LIZ.booleanValue();
            }
        }
        return LIZ;
    }

    public static void LIZLLL(PAGE page) {
        LIZLLL = page;
        InterfaceC20119213h5 interfaceC20119213h5 = LIZIZ;
        if (interfaceC20119213h5 != null) {
            interfaceC20119213h5.LIZ(page);
        }
    }
}
