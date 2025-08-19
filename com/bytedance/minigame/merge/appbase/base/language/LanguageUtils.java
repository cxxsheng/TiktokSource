package com.bytedance.minigame.merge.appbase.base.language;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppBrandLogger;
import java.util.Locale;

/* loaded from: classes4.dex */
public class LanguageUtils {
    public static Locale getStartLocaleConfig() {
        Locale currentHostSetLocale = LocaleManager.getInst().getCurrentHostSetLocale();
        if (currentHostSetLocale != null) {
            return currentHostSetLocale;
        }
        return null;
    }

    public static String appendLanguageQueryParam(Context context) {
        Locale currentLocale = LocaleManager.getInst().getCurrentLocale(context);
        if (currentLocale == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("language=");
        sb.append(currentLocale.getLanguage());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("append query lang:");
        sb2.append(strRelease);
        AppBrandLogger.d("LanguageUtils", StringBuilderCache.release(sb2));
        return strRelease;
    }

    public static void updateResourceLocale(Context context) {
        Locale startLocaleConfig = getStartLocaleConfig();
        if (startLocaleConfig == null || context == null) {
            return;
        }
        setLocaleToContext(context, startLocaleConfig);
        if (context instanceof Activity) {
            setLocaleToContext(context.getApplicationContext(), startLocaleConfig);
            View viewPeekDecorView = ((Activity) context).getWindow().peekDecorView();
            if (viewPeekDecorView != null) {
                viewPeekDecorView.setLayoutDirection(LocaleManager.getInst().isRTL() ? 1 : 0);
            }
        }
    }

    public static void setLocaleToContext(Context context, Locale locale) {
        Configuration configuration;
        if (locale == null || context == null || (configuration = context.getResources().getConfiguration()) == null) {
            return;
        }
        configuration.locale = locale;
        configuration.setLocale(locale);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(context.getResources(), configuration, context.getResources().getDisplayMetrics());
    }
}
