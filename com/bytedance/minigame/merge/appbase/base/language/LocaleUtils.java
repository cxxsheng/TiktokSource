package com.bytedance.minigame.merge.appbase.base.language;

import android.text.TextUtils;
import java.util.Locale;

/* loaded from: classes49.dex */
public class LocaleUtils {
    public static boolean isValidLocaleStr(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length != 2 || TextUtils.isEmpty(strArrSplit[0]) || TextUtils.isEmpty(strArrSplit[1])) {
            return false;
        }
        return true;
    }

    public static Locale string2Locale(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (isValidLocaleStr(str)) {
            String[] strArrSplit = str.split("_");
            if ("zh-hant".equalsIgnoreCase(strArrSplit[0])) {
                return new Locale("zh", strArrSplit[1], "#Hant");
            }
            return new Locale(strArrSplit[0], strArrSplit[1]);
        }
        return new Locale(str, "");
    }

    public static String locale2String(Locale locale) {
        if (locale == null) {
            return null;
        }
        if (!"zh_TW".equalsIgnoreCase(locale.toString()) && !"zh_TW_#Hant".equalsIgnoreCase(locale.toString())) {
            if (!"zh_HK".equalsIgnoreCase(locale.toString()) && !"zh_HK_#Hant".equalsIgnoreCase(locale.toString())) {
                String language = locale.getLanguage();
                String country = locale.getCountry();
                StringBuilder sb = new StringBuilder(language);
                if (!TextUtils.isEmpty(country)) {
                    sb.append("_");
                    sb.append(country);
                }
                return sb.toString();
            }
            return "zh-Hant_HK";
        }
        return "zh-Hant_TW";
    }
}
