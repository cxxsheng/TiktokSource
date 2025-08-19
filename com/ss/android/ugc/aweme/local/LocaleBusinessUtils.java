package com.ss.android.ugc.aweme.local;

import X.C840820Wrt;
import android.os.Build;
import com.GlobalProxyLancet;
import java.util.Locale;

/* loaded from: classes26.dex */
public class LocaleBusinessUtils {
    public static Locale getCurrentLocale() {
        if (Build.VERSION.SDK_INT >= 24) {
            return C840820Wrt.LIZJ().getResources().getConfiguration().getLocales().get(0);
        }
        return C840820Wrt.LIZJ().getResources().getConfiguration().locale;
    }

    public static Locale getCurrentSystemLocale() {
        if (Build.VERSION.SDK_INT >= 24) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().getLocales().get(0);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().locale;
    }
}
