package ms.bd.c;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public final class c2 {
    public static String a;

    public static synchronized String a(Context context) {
        String str = a;
        if (str != null) {
            return str;
        }
        String strCom_ss_android_ugc_aweme_lancet_webview_WebSettingsLancet_getDefaultUserAgent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_webview_WebSettingsLancet_getDefaultUserAgent(context);
        a = strCom_ss_android_ugc_aweme_lancet_webview_WebSettingsLancet_getDefaultUserAgent;
        return strCom_ss_android_ugc_aweme_lancet_webview_WebSettingsLancet_getDefaultUserAgent;
    }
}
