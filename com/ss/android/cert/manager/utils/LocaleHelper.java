package com.ss.android.cert.manager.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.util.Locale;

/* loaded from: classes7.dex */
public class LocaleHelper {
    public static Context setLocale(Context context, String str) {
        Locale locale = new Locale(str);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
    }

    public static String getMultiLanguageString(Context context, String str, int i) {
        if (context == null) {
            return "";
        }
        if (!TextUtils.isEmpty(str)) {
            Configuration configuration = new Configuration(context.getApplicationContext().getResources().getConfiguration());
            configuration.setLocale(new Locale(str));
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context.getApplicationContext(), configuration).getResources().getString(i);
        }
        return context.getApplicationContext().getString(i);
    }
}
