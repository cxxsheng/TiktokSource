package com.lynx.tasm.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.text.TextUtilsCompat;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Locale;

/* loaded from: classes7.dex */
public class I18nUtil {
    public static I18nUtil sharedI18nUtilInstance;

    public static I18nUtil getInstance() {
        if (sharedI18nUtilInstance == null) {
            sharedI18nUtilInstance = new I18nUtil();
        }
        return sharedI18nUtilInstance;
    }

    private boolean isDevicePreferredLanguageRTL() {
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return true;
        }
        return false;
    }

    private boolean isRTLAllowed(Context context) {
        return isPrefSet(context, "RCTI18nUtil_allowRTL", true);
    }

    private boolean isRTLForced(Context context) {
        return isPrefSet(context, "RCTI18nUtil_forceRTL", false);
    }

    public boolean doLeftAndRightSwapInRTL(Context context) {
        return isPrefSet(context, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
    }

    public boolean isRTL(Context context) {
        if (isRTLForced(context)) {
            return true;
        }
        if (isRTLAllowed(context) && isDevicePreferredLanguageRTL()) {
            return true;
        }
        return false;
    }

    public void allowRTL(Context context, boolean z) {
        setPref(context, "RCTI18nUtil_allowRTL", z);
    }

    public void forceRTL(Context context, boolean z) {
        setPref(context, "RCTI18nUtil_forceRTL", z);
    }

    public void swapLeftAndRightInRTL(Context context, boolean z) {
        setPref(context, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles", z);
    }

    private boolean isPrefSet(Context context, String str, boolean z) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "com.lynx.tasm.utils.I18nUtil", 0);
        if (sharedPreferences == null) {
            return z;
        }
        return sharedPreferences.getBoolean(str, z);
    }

    private void setPref(Context context, String str, boolean z) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "com.lynx.tasm.utils.I18nUtil", 0).edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }
}
