package kotlin.jvm.internal;

import X.C495790JPq;
import X.C495810JPs;
import X.C495860JPx;
import X.InterfaceC495880JPz;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.language.LanguageUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.webview.WebViewDomainInterceptor;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public class ALambdaS6S2110000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S2110000_11 aLambdaS6S2110000_11) {
        ((WebViewDomainInterceptor) aLambdaS6S2110000_11.l2).getListener().onLoadErrorPage(aLambdaS6S2110000_11.s1, aLambdaS6S2110000_11.s0, aLambdaS6S2110000_11.z3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S2110000_11 aLambdaS6S2110000_11) {
        InterfaceC495880JPz interfaceC495880JPz = ((C495810JPs) aLambdaS6S2110000_11.l2).LIZJ;
        String str = aLambdaS6S2110000_11.s1;
        String str2 = aLambdaS6S2110000_11.s0;
        boolean z = aLambdaS6S2110000_11.z3;
        WebView webView = ((C495860JPx) interfaceC495880JPz).LIZ.f;
        String unsafePageUrl = C495790JPq.getUnsafePageUrl();
        try {
            if (!TextUtils.isEmpty(unsafePageUrl)) {
                StringBuilder sb = new StringBuilder(unsafePageUrl);
                sb.append("?");
                sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                Uri uri = Uri.parse(str);
                int iHashCode = str2.hashCode();
                if (iHashCode != 290602151) {
                    if (iHashCode == 1224424441 && str2.equals("webview")) {
                        String host = uri.getHost();
                        String strSubstring = str.substring(0, str.indexOf(host) + host.length());
                        sb.append("&unconfig_domain=");
                        sb.append(Uri.encode(strSubstring));
                    }
                } else if (str2.equals("webview_schema")) {
                    String scheme = uri.getScheme();
                    sb.append("&unconfig_schema=");
                    sb.append(Uri.encode(scheme));
                }
                if (webView != null) {
                    if (z) {
                        webView.evaluateJavascript(String.format("window.location.replace('%s')", sb.toString()), null);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, sb.toString());
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.nat2", "louns1tip1pag", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            AppBrandLogger.d("tmg_NativeWebView", e);
            if (webView != null) {
                StringBuilder sb2 = new StringBuilder(unsafePageUrl);
                sb2.append("?");
                sb2.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                if (z) {
                    webView.evaluateJavascript(String.format("window.location.replace('%s')", sb2.toString()), null);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, sb2.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2110000_11(WebViewDomainInterceptor webViewDomainInterceptor, String str, String str2, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = webViewDomainInterceptor;
        this.s1 = str;
        this.s0 = str2;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS6S2110000_11(C495810JPs c495810JPs, String str, String str2, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l2 = c495810JPs;
        this.s1 = str;
        this.s0 = str2;
        this.z3 = z;
    }
}
