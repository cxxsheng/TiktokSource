package com.huawei.hms.framework.common;

import android.content.ContentResolver;
import android.provider.Settings;

/* loaded from: classes3.dex */
public class SettingUtil {
    public static int getSecureInt(ContentResolver contentResolver, String str, int i) {
        try {
            i = Settings.Secure.getInt(contentResolver, str, i);
            return i;
        } catch (RuntimeException e) {
            Logger.e("SettingUtil", "Settings Secure getInt throwFromSystemServer:", e);
            return i;
        }
    }

    public static int getSystemInt(ContentResolver contentResolver, String str, int i) {
        try {
            i = Settings.System.getInt(contentResolver, str, i);
            return i;
        } catch (RuntimeException e) {
            Logger.e("SettingUtil", "Settings System getInt throwFromSystemServer:", e);
            return i;
        }
    }
}
