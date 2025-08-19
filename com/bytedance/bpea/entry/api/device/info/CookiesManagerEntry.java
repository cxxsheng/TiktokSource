package com.bytedance.bpea.entry.api.device.info;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS186S1100000_10;
import kotlin.jvm.internal.ALambdaS36S2200000_10;

/* loaded from: classes3.dex */
public final class CookiesManagerEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final String getCookie(CookieManager cookieManager, String str, Cert cert) {
        return Companion.getCookie(cookieManager, str, cert);
    }

    @JvmStatic
    public static final String getCookieUnsafe(CookieManager cookieManager, String str, Cert cert) {
        return Companion.getCookieUnsafe(cookieManager, str, cert);
    }

    @JvmStatic
    public static final void setCookie(CookieManager cookieManager, String str, String str2, ValueCallback<Boolean> valueCallback, Cert cert) {
        Companion.setCookie(cookieManager, str, str2, valueCallback, cert);
    }

    @JvmStatic
    public static final void setCookie(CookieManager cookieManager, String str, String str2, Cert cert) {
        Companion.setCookie(cookieManager, str, str2, cert);
    }

    @JvmStatic
    public static final void setCookieUnsafe(CookieManager cookieManager, String str, String str2, ValueCallback<Boolean> valueCallback, Cert cert) {
        Companion.setCookieUnsafe(cookieManager, str, str2, valueCallback, cert);
    }

    @JvmStatic
    public static final void setCookieUnsafe(CookieManager cookieManager, String str, String str2, Cert cert) {
        Companion.setCookieUnsafe(cookieManager, str, str2, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final String getCookie(CookieManager cookieManager, String str, Cert cert) {
            try {
                return CookiesManagerEntry.Companion.getCookieUnsafe(cookieManager, str, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.CookiesManagerEntry$Companion", "gcoo", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getCookieUnsafe(CookieManager cookieManager, String str, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_cookiesManager_getCookie", 102801), new ALambdaS186S1100000_10(cookieManager, str, 0));
        }

        @JvmStatic
        public final void setCookie(CookieManager cookieManager, String str, String str2, Cert cert) {
            try {
                CookiesManagerEntry.Companion.setCookieUnsafe(cookieManager, str, str2, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.CookiesManagerEntry$Companion", "setCookie", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @JvmStatic
        public final void setCookieUnsafe(final CookieManager cookieManager, final String str, final String str2, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_cookiesManager_setCookie", 102802), new Function0<Unit>() { // from class: com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry$Companion$setCookieUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_NetworkUtilsLancet_setCookie(cookieManager, str, str2);
                    return Unit.INSTANCE;
                }
            });
        }

        @JvmStatic
        public final void setCookie(CookieManager cookieManager, String str, String str2, ValueCallback<Boolean> valueCallback, Cert cert) {
            try {
                CookiesManagerEntry.Companion.setCookieUnsafe(cookieManager, str, str2, valueCallback, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.CookiesManagerEntry$Companion", "setCookie", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @JvmStatic
        public final void setCookieUnsafe(CookieManager cookieManager, String str, String str2, ValueCallback<Boolean> valueCallback, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_cookiesManager_setCookie", 102802), new ALambdaS36S2200000_10(cookieManager, str, str2, valueCallback, 1));
        }
    }
}
