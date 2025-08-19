package com.ss.android.ugc.aweme.cjpay.overrideurl;

import X.C1509870pHi;
import X.C1509890pHk;
import android.net.Uri;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.caijing.sdk.biz.pay.api.PayCallback;
import com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension.CJPayEnvHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJPayOverrideUrlLoading {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(268));

    public static String LIZ(String str) {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1 || iIndexOf$default <= 0 || iIndexOf$default >= str.length()) {
            return str;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static boolean LIZJ(WebView webView, String str, final Function0 function0) throws JSONException {
        Uri uri;
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("CJPayOverrideUrlLoading", "拦截支付链接，拉起 Native 支付收银台", null, null);
        if (str.length() <= 0 || (uri = Uri.parse(str)) == null) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        Set<String> queryParameterNamesSafely = SchemaUtilsKt.getQueryParameterNamesSafely(uri);
        if (queryParameterNamesSafely != null) {
            for (String str2 : queryParameterNamesSafely) {
                if (str2 != null) {
                    jSONObject.put(str2, SchemaUtilsKt.getQueryParameterSafely(uri, str2));
                }
            }
        }
        KtSafeMethodExtensionKt.safePut(jSONObject, "url", LIZ(str));
        JSONObject jSONObject2 = new JSONObject();
        String url = webView.getUrl();
        if (url != null && (!StringsKt__StringsKt.isBlank(url))) {
            KtSafeMethodExtensionKt.safePut(jSONObject2, "refer", url);
        }
        TTCJPayUtils.Companion.getInstance().outerBDPay(AppContextManager.INSTANCE.getApplicationContext(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("risk_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2))), null, "E_PAY", true, new PayCallback() { // from class: X.0p6t
            @Override // com.bytedance.caijing.sdk.biz.pay.api.PayCallback
            public final void onResult(int i, String msg, JSONObject jSONObject3) {
                String strOptString;
                Intrinsics.checkNotNullParameter(msg, "msg");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("支付结果回调 code: ");
                sb.append(i);
                sb.append(", msg: ");
                sb.append(msg);
                sb.append(", data: ");
                sb.append(jSONObject3);
                String strRelease = StringBuilderCache.release(sb);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("CJPayOverrideUrlLoading", strRelease, null, null);
                if (jSONObject3 != null) {
                    strOptString = jSONObject3.optString("return_url");
                } else {
                    strOptString = null;
                }
                if (i == 0) {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    if (strOptString != null && strOptString.length() > 0) {
                        if (!StringsKt__StringsJVMKt.startsWith$default(strOptString, "https://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(strOptString, "http://", false, 2, null)) {
                            SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), strOptString).open();
                            return;
                        }
                        String string = Uri.parse("aweme://webview").buildUpon().appendQueryParameter("url", strOptString).appendQueryParameter("bid", "cjpay").appendQueryParameter("is_cj_web_scan", ProfileManager.VERSION).appendQueryParameter("clear_url_params", ProfileManager.VERSION).build().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), string).open();
                    }
                }
            }
        });
        return true;
    }

    public final boolean LIZLLL(WebView webView, String str, Function0<Unit> function0) {
        try {
            if (!((C1509870pHi) this.LIZ.getValue()).LIZLLL() || webView == null || str == null || str.length() == 0) {
                return false;
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
                return false;
            }
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("财经判断是否拦截URL: ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            hybridLogger.getClass();
            HybridLogger.LIZIZ("CJPayOverrideUrlLoading", strRelease, null, null);
            String strLIZ = LIZ(str);
            if (strLIZ == null || strLIZ.length() == 0) {
                return false;
            }
            List<String> listLIZ = ((C1509870pHi) this.LIZ.getValue()).LIZ();
            if (listLIZ != null && (!(listLIZ instanceof Collection) || !listLIZ.isEmpty())) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual((String) it.next(), strLIZ)) {
                        return LIZIZ(webView, str, strLIZ);
                    }
                }
            }
            List<String> listLJ = ((C1509870pHi) this.LIZ.getValue()).LJ();
            if (listLJ != null && (!(listLJ instanceof Collection) || !listLJ.isEmpty())) {
                Iterator<T> it2 = listLJ.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual((String) it2.next(), strLIZ)) {
                        return LIZJ(webView, str, function0);
                    }
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.overrideurl.CJPayOverrideUrlLoading", "shoovurloa", "java/lang/Throwable", ProfileManager.VERSION);
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("财经判断是否拦截异常：");
            sb2.append(th.getMessage());
            hybridLogger2.e("CJPayOverrideUrlLoading", StringBuilderCache.release(sb2), null, null);
            return false;
        }
    }

    public final boolean LIZIZ(WebView webView, String str, String str2) {
        C1509890pHk c1509890pHk;
        String str3;
        String str4;
        String strLIZJ = ((C1509870pHi) this.LIZ.getValue()).LIZJ();
        if (strLIZJ == null || strLIZJ.length() == 0) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = Uri.parse(strLIZJ).buildUpon();
        Map<String, C1509890pHk> mapLIZIZ = ((C1509870pHi) this.LIZ.getValue()).LIZIZ();
        if (mapLIZIZ != null) {
            c1509890pHk = mapLIZIZ.get(str2);
        } else {
            c1509890pHk = null;
        }
        if (c1509890pHk == null) {
            Intrinsics.checkNotNull(builderBuildUpon);
            Set<String> queryParameterNamesSafely = SchemaUtilsKt.getQueryParameterNamesSafely(uri);
            if (queryParameterNamesSafely != null) {
                for (String str5 : queryParameterNamesSafely) {
                    if (str5 != null) {
                        builderBuildUpon.appendQueryParameter(str5, SchemaUtilsKt.getQueryParameterSafely(uri, str5));
                    }
                }
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            CJPayEnvHelper.LIZ.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, string, CJPayEnvHelper.LIZ());
            return true;
        }
        Set<String> queryParameterNamesSafely2 = SchemaUtilsKt.getQueryParameterNamesSafely(uri);
        if (queryParameterNamesSafely2 != null) {
            for (String str6 : queryParameterNamesSafely2) {
                if (str6 != null && str6.length() != 0) {
                    String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, str6);
                    Map<String, String> mapLIZIZ2 = c1509890pHk.LIZIZ();
                    if (mapLIZIZ2 != null) {
                        str3 = mapLIZIZ2.get(str6);
                    } else {
                        str3 = null;
                    }
                    Map<String, String> mapLIZ = c1509890pHk.LIZ();
                    if (mapLIZ == null || (str4 = mapLIZ.get(str6)) == null || str4.length() == 0) {
                        if (str3 != null && str3.length() != 0) {
                            builderBuildUpon.appendQueryParameter(str3, queryParameterSafely);
                        } else {
                            builderBuildUpon.appendQueryParameter(str6, queryParameterSafely);
                        }
                    }
                }
            }
        }
        Map<String, String> mapLIZ2 = c1509890pHk.LIZ();
        if (mapLIZ2 != null) {
            for (Map.Entry<String, String> entry : mapLIZ2.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        String string2 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        CJPayEnvHelper.LIZ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, string2, CJPayEnvHelper.LIZ());
        return true;
    }
}
