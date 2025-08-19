package com.bytedance.bdp.appbase.base.language;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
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

    public static void updateResourceLocale(Context context) {
        View viewPeekDecorView;
        Locale startLocaleConfig = getStartLocaleConfig();
        if (startLocaleConfig == null || context == null) {
            return;
        }
        LIZ(context, startLocaleConfig);
        if (context instanceof Activity) {
            LIZ(context.getApplicationContext(), startLocaleConfig);
            Window window = ((Activity) context).getWindow();
            if (window != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                viewPeekDecorView.setLayoutDirection(LocaleManager.getInst().isRTL() ? 1 : 0);
            }
        }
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
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("append query lang:");
            sb2.append(strRelease);
            BdpLogger.d("LanguageUtils", StringBuilderCache.release(sb2));
        }
        return strRelease;
    }

    public static void LIZ(Context context, Locale locale) {
        Configuration configuration;
        if (context == null || (configuration = context.getResources().getConfiguration()) == null) {
            return;
        }
        configuration.locale = locale;
        configuration.setLocale(locale);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(context.getResources(), configuration, context.getResources().getDisplayMetrics());
    }
}
