package com.ss.android.ugc.aweme.bullet.module.ad;

import X.C02GO;
import X.C0A9I;
import X.C0WN4;
import X.C1033090csi;
import X.C1034100cuL;
import X.C1512440pLr;
import X.C1533400ptf;
import X.C1548470qHy;
import X.C1549140qJ3;
import X.C1549160qJ5;
import X.C1549180qJ7;
import X.C1549510qJe;
import X.C1550150qKg;
import X.C1570310qrC;
import X.InterfaceC1549070qIw;
import X.InterfaceC1549190qJ8;
import Y.ACallableS125S0200000_31;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness;
import com.ss.android.ugc.aweme.bullet.business.PassBackWebInfoBusiness;
import com.ss.android.ugc.aweme.bullet.business.PlayableBusiness;
import com.ss.android.ugc.aweme.bullet.business.PreRenderWebViewBusiness;
import com.ss.android.ugc.aweme.bullet.business.QuickShopBusiness;
import com.ss.android.ugc.aweme.bullet.business.XpathBusiness;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdBizWebViewClientDelegate extends C1533400ptf {
    public long c;
    public boolean d;

    public static String LJII(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-507112151);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ce A[Catch: Exception -> 0x04a6, TryCatch #7 {Exception -> 0x04a6, blocks: (B:63:0x0145, B:65:0x014f, B:66:0x0161, B:68:0x0167, B:70:0x016f, B:72:0x0175, B:73:0x0179, B:75:0x0186, B:77:0x018c, B:78:0x018f, B:79:0x0193, B:87:0x01a1, B:88:0x01a4, B:90:0x01ae, B:92:0x01b2, B:94:0x01b6, B:96:0x01be, B:101:0x01ce, B:97:0x01c3), top: B:325:0x0145 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01f7 A[Catch: Exception -> 0x04a2, TryCatch #8 {Exception -> 0x04a2, blocks: (B:103:0x01d7, B:104:0x01db, B:106:0x01f7, B:108:0x01fb, B:110:0x01ff, B:115:0x0215, B:127:0x022f, B:129:0x0239, B:131:0x023d, B:133:0x0241, B:135:0x0249, B:136:0x024d, B:138:0x025f, B:143:0x026d, B:111:0x020a), top: B:327:0x01d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0324 A[Catch: Exception -> 0x048e, TRY_LEAVE, TryCatch #1 {Exception -> 0x048e, blocks: (B:147:0x0281, B:150:0x0289, B:292:0x0483, B:179:0x02f5, B:155:0x0298, B:157:0x02a0, B:162:0x02af, B:164:0x02b7, B:167:0x02c0, B:168:0x02c8, B:170:0x02d0, B:173:0x02d9, B:174:0x02e1, B:176:0x02e9, B:180:0x02f9, B:181:0x02fd, B:183:0x0303, B:185:0x0309, B:189:0x0314, B:191:0x031a, B:194:0x0324, B:196:0x032a, B:197:0x0334, B:199:0x033e, B:201:0x0342, B:203:0x0346, B:207:0x0352, B:219:0x036b, B:223:0x0378), top: B:316:0x0281, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x038e A[Catch: Exception -> 0x048a, TryCatch #3 {Exception -> 0x048a, blocks: (B:225:0x037e, B:229:0x038e, B:231:0x03b1, B:235:0x03ba), top: B:318:0x037e }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x049c A[Catch: Exception -> 0x04a0, TRY_LEAVE, TryCatch #0 {Exception -> 0x04a0, blocks: (B:289:0x0478, B:300:0x0490, B:302:0x049c, B:278:0x0457, B:280:0x045d, B:282:0x0465, B:287:0x0470), top: B:315:0x025d, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x037e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:340:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:353:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(java.lang.String r37) throws java.net.URISyntaxException {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.module.ad.AdBizWebViewClientDelegate.LJIILIIL(java.lang.String):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBizWebViewClientDelegate(ContextProviderFactory ctx, IBulletBusiness bulletBusiness) {
        boolean z;
        C1549160qJ5 c1549160qJ5;
        super(ctx, bulletBusiness);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.c = -1L;
        ISchemaModel kitModel = bulletBusiness.getKitModel();
        if ((kitModel instanceof C1549160qJ5) && (c1549160qJ5 = (C1549160qJ5) kitModel) != null) {
            C1512440pLr c1512440pLr = c1549160qJ5.LJLIL;
            if (c1512440pLr != null) {
                Long value = c1512440pLr.getValue();
                if (value != null && value.longValue() > 0) {
                    z = true;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("userClickTime");
            }
            z = false;
        } else {
            z = false;
        }
        this.d = z;
    }

    public final boolean LJIIIIZZ(WebView webView, String str) {
        C1548470qHy c1548470qHy;
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ;
        ISchemaModel kitModel = this.b.getKitModel();
        if ((kitModel instanceof C1549160qJ5) && (c1548470qHy = (C1548470qHy) kitModel) != null && (interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ()) != null && interfaceC1549190qJ8LIZ.LJJIJIIJIL(c1548470qHy.LJ())) {
            InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ2 = C1033090csi.LIZ.LIZ();
            if (interfaceC1549190qJ8LIZ2 != null) {
                interfaceC1549190qJ8LIZ2.LJJIJ(LIZLLL(webView), str, new ALambdaS159S1200000_31(this, webView, str, 15));
            }
            return true;
        }
        return LJIILIIL(str);
    }

    @Override // X.C1533400ptf, com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LJIIIZ(this, webView, str);
        }
        if (LJIIIZ(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.mod.ad.adb1", "com_ss_android_ugc_aweme_bullet_module_ad_AdBizWebViewClientDelegate_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LJIIJJI(IWebKitViewService iWebKitViewService, String str) throws JSONException {
        IServiceToken context;
        IMonitorReportService iMonitorReportService;
        if (!TextUtils.isEmpty(str) && iWebKitViewService != null && (context = iWebKitViewService.getContext()) != null && (iMonitorReportService = (IMonitorReportService) context.getService(IMonitorReportService.class)) != null) {
            ReportInfo reportInfo = new ReportInfo("webview_safe_log", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger", "filter_scheme");
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            JSONObject jSONObjectLIZ = new C02GO(uri).LIZ();
            Iterator<String> itKeys = jSONObjectLIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObjectLIZ.opt(next));
            }
            reportInfo.setCategory(jSONObject);
            iMonitorReportService.report(reportInfo);
        }
    }

    @Override // X.C1533400ptf
    public final void LJ(JSONObject data, boolean z) {
        C1549160qJ5 c1549160qJ5;
        Long value;
        Intrinsics.checkNotNullParameter(data, "data");
        ISchemaModel kitModel = this.b.getKitModel();
        if ((kitModel instanceof C1549160qJ5) && (c1549160qJ5 = (C1549160qJ5) kitModel) != null && (value = c1549160qJ5.LJJJJIZL.getValue()) != null && value.longValue() > 0) {
            LJI("log_extra", c1549160qJ5.LJJLIIIJL.getValue(), data);
            LJI("creativeId", c1549160qJ5.LJJJJIZL.getValue(), data);
            if (z) {
                if (this.c > 0) {
                    LJI("duration", Long.valueOf(SystemClock.elapsedRealtime() - this.c), data);
                }
            } else {
                TerminalMonitor.monitorStatusRate("aweme_ad_landingpage_open_error", 1, data);
            }
            TerminalMonitor.monitorStatusRate("aweme_ad_landingpage_open_error_rate", !z ? 1 : 0, data);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
        PassBackWebInfoBusiness passBackWebInfoBusiness;
        String str;
        if (iWebResourceRequest != null && iWebResourceRequest.getUrl() != null && (!iWebResourceRequest.getRequestHeaders().isEmpty()) && (passBackWebInfoBusiness = (PassBackWebInfoBusiness) this.b.get(PassBackWebInfoBusiness.class)) != null) {
            String url = String.valueOf(iWebResourceRequest.getUrl());
            Map<String, String> headers = iWebResourceRequest.getRequestHeaders();
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(headers, "headers");
            if (passBackWebInfoBusiness.LJIIIZ() && passBackWebInfoBusiness.LJIIJ().size() < passBackWebInfoBusiness.LJFF && !StringsKt__StringsKt.isBlank(url) && !Intrinsics.areEqual("about:blank", url) && !StringsKt__StringsJVMKt.endsWith$default(url, ".js", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(url, ".css", false, 2, null) && (str = headers.get("Accept")) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "html", false, 2, (Object) null)) {
                ((Map) passBackWebInfoBusiness.LIZLLL.getValue()).put(Md5Utils.hexDigest(url), headers);
            }
        }
        return super.shouldInterceptRequest(webView, iWebResourceRequest);
    }

    @Override // X.C1533400ptf, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        String url;
        C1548470qHy c1548470qHy;
        Long value;
        String strLJ;
        int i;
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageFinished(webView, str);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageFinished(webView, str);
        }
        SSWebView sSWebViewLIZLLL = LIZLLL(webView);
        XpathBusiness xpathBusiness = (XpathBusiness) this.b.get(XpathBusiness.class);
        if (xpathBusiness != null) {
            xpathBusiness.xpathDirect(sSWebViewLIZLLL);
        }
        AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.b.get(AdWebStatBusiness.class);
        String value2 = null;
        StringParam stringParam = null;
        value2 = null;
        if (adWebStatBusiness != null) {
            adWebStatBusiness.LJIJ("load_success");
            adWebStatBusiness.LIZIZ.LIZ(str, adWebStatBusiness.LJIIL(), adWebStatBusiness.LJIILIIL(), adWebStatBusiness.LJIIJJI(-1, null));
            ISchemaModel kitModel = adWebStatBusiness.LIZ.getKitModel();
            if (kitModel != null && (kitModel instanceof C1549160qJ5)) {
                C1549160qJ5 c1549160qJ5 = (C1549160qJ5) kitModel;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("cid", c1549160qJ5.LJJJJIZL.getValue());
                    jSONObject.put("ad_type", c1549160qJ5.LJJJJL.getValue());
                    jSONObject.put("log_extra", c1549160qJ5.LJJLIIIJL.getValue());
                    jSONObject.put("download_url", c1549160qJ5.LJJLIIIIJ.getValue());
                    StringParam stringParam2 = c1549160qJ5.LJJLIIIJJI;
                    if (stringParam2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("downloadPkgName");
                        stringParam2 = null;
                    }
                    jSONObject.put(Constants.PACKAGE_NAME, stringParam2.getValue());
                    jSONObject.put("app_name", c1549160qJ5.LJJLIIIJ.getValue());
                    jSONObject.put("app_icon", c1549160qJ5.LJJLIIIJILLIZJL.getValue());
                    Long value3 = c1549160qJ5.LJJJJIZL.getValue();
                    if (value3 != null && value3.longValue() != 0) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("code", i);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.mod.ad.adw4", "gadimetobj", "java/lang/Throwable", ProfileManager.VERSION);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                if (sSWebViewLIZLLL != null && (value = c1549160qJ5.LJJJJIZL.getValue()) != null && value.longValue() != 0) {
                    IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                    if (iAdLandPagePreloadServiceLJIILL != null) {
                        strLJ = iAdLandPagePreloadServiceLJIILL.LJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    } else {
                        strLJ = null;
                    }
                    BooleanParam booleanParam = c1549160qJ5.LJLILLLLZI;
                    if (booleanParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("forbidJsCalculate");
                        booleanParam = null;
                    }
                    Boolean value4 = booleanParam.getValue();
                    if ((value4 == null || !value4.booleanValue()) && strLJ != null && strLJ.length() != 0) {
                        sSWebViewLIZLLL.evaluateJavascript(strLJ, new ValueCallback() { // from class: X.0W9L
                            @Override // android.webkit.ValueCallback
                            public final /* bridge */ /* synthetic */ void onReceiveValue(Object obj) {
                            }
                        });
                    }
                }
            }
        }
        PlayableBusiness playableBusiness = (PlayableBusiness) this.b.get(PlayableBusiness.class);
        if (playableBusiness != null && !playableBusiness.LIZIZ) {
            playableBusiness.LJIIIZ(false, true);
        }
        ISchemaModel kitModel2 = this.b.getKitModel();
        if ((kitModel2 instanceof C1548470qHy) && (c1548470qHy = (C1548470qHy) kitModel2) != null) {
            StringParam stringParam3 = c1548470qHy.LJJIFFI;
            if (stringParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ownerId");
            } else {
                stringParam = stringParam3;
            }
            value2 = stringParam.getValue();
            if (value2 == null) {
                value2 = "";
            }
        }
        QuickShopBusiness quickShopBusiness = (QuickShopBusiness) this.b.get(QuickShopBusiness.class);
        if (quickShopBusiness != null && !TextUtils.equals(str, "about:blank")) {
            quickShopBusiness.LIZJ = true;
            quickShopBusiness.LJIIJ(value2);
        }
        final PassBackWebInfoBusiness passBackWebInfoBusiness = (PassBackWebInfoBusiness) this.b.get(PassBackWebInfoBusiness.class);
        if (passBackWebInfoBusiness != null && passBackWebInfoBusiness.LJIIIZ() && passBackWebInfoBusiness.LJIIJ().size() < passBackWebInfoBusiness.LJFF && sSWebViewLIZLLL != null && (url = sSWebViewLIZLLL.getUrl()) != null && !StringsKt__StringsKt.isBlank(url) && !Intrinsics.areEqual("about:blank", sSWebViewLIZLLL.getUrl())) {
            final WeakReference weakReference = new WeakReference(sSWebViewLIZLLL);
            ((Handler) passBackWebInfoBusiness.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.0pNw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1549160qJ5 c1549160qJ52;
                    WebView webView2 = weakReference.get();
                    if (webView2 == null) {
                        return;
                    }
                    final String url2 = webView2.getUrl();
                    if (url2 != null && url2.length() != 0) {
                        final PassBackWebInfoBusiness passBackWebInfoBusiness2 = passBackWebInfoBusiness;
                        webView2.evaluateJavascript("encodeURIComponent(document.documentElement.outerHTML)", new ValueCallback() { // from class: X.0pNv
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(Object obj) throws UnsupportedEncodingException {
                                String str2 = (String) obj;
                                PassBackWebInfoBusiness passBackWebInfoBusiness3 = passBackWebInfoBusiness2;
                                String str3 = url2;
                                Intrinsics.checkNotNull(str3);
                                passBackWebInfoBusiness3.getClass();
                                String strEncode = URLEncoder.encode(str3, "UTF-8");
                                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                                if (str2 != null) {
                                    passBackWebInfoBusiness3.LJIIJ().put(strEncode, StringsKt__StringsKt.removeSurrounding(str2, (CharSequence) "\""));
                                }
                            }
                        });
                        return;
                    }
                    PassBackWebInfoBusiness passBackWebInfoBusiness3 = passBackWebInfoBusiness;
                    ISchemaModel kitModel3 = passBackWebInfoBusiness3.LIZ.getKitModel();
                    if ((kitModel3 instanceof C1549160qJ5) && (c1549160qJ52 = (C1549160qJ5) kitModel3) != null) {
                        Task.call(new ACallableS125S0200000_31(c1549160qJ52, passBackWebInfoBusiness3, 16), Task.BACKGROUND_EXECUTOR);
                    }
                }
            }, 200L);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
        String string;
        int statusCode;
        Uri url;
        super.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
        LIZLLL(webView);
        AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.b.get(AdWebStatBusiness.class);
        if (adWebStatBusiness != null) {
            String reasonPhrase = null;
            if (iWebResourceRequest != null && (url = iWebResourceRequest.getUrl()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            if (webResourceResponse != null) {
                statusCode = webResourceResponse.getStatusCode();
                reasonPhrase = webResourceResponse.getReasonPhrase();
            } else {
                statusCode = 0;
            }
            adWebStatBusiness.LJIILLIIL(string, statusCode, reasonPhrase);
        }
    }

    public static boolean LJIIIZ(AdBizWebViewClientDelegate adBizWebViewClientDelegate, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return adBizWebViewClientDelegate.LJIIIIZZ(webView, str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(adBizWebViewClientDelegate.getClass().getCanonicalName());
        sb.append("@");
        sb.append(adBizWebViewClientDelegate.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" url: ");
        sb2.append(str);
        StringBuilderCache.release(sb2);
        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
            return true;
        }
        return adBizWebViewClientDelegate.LJIIIIZZ(webView, str);
    }

    @Override // X.C1533400ptf, com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) {
        String string;
        int errorCode;
        Uri url;
        super.onReceivedError(webView, iWebResourceRequest, iWebResourceError);
        LIZLLL(webView);
        AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.b.get(AdWebStatBusiness.class);
        if (adWebStatBusiness != null) {
            String string2 = null;
            if (iWebResourceRequest != null && (url = iWebResourceRequest.getUrl()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            if (iWebResourceError != null) {
                errorCode = iWebResourceError.getErrorCode();
                CharSequence description = iWebResourceError.getDescription();
                if (description != null) {
                    string2 = description.toString();
                }
            } else {
                errorCode = 0;
            }
            adWebStatBusiness.LJIILLIIL(string, errorCode, string2);
        }
        QuickShopBusiness quickShopBusiness = (QuickShopBusiness) this.b.get(QuickShopBusiness.class);
        if (quickShopBusiness != null) {
            quickShopBusiness.LIZIZ = true;
        }
    }

    @Override // X.C1533400ptf, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C1548470qHy c1548470qHy;
        int iIntValue;
        this.c = SystemClock.elapsedRealtime();
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageStarted(webView, str, bitmap);
        }
        SSWebView sSWebViewLIZLLL = LIZLLL(webView);
        Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
        C1549140qJ3.LIZ(this.b);
        AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.b.get(AdWebStatBusiness.class);
        if (adWebStatBusiness != null) {
            C1549180qJ7 c1549180qJ7 = adWebStatBusiness.LIZIZ;
            ISchemaModel kitModel = adWebStatBusiness.LIZ.getKitModel();
            String strLJIILLIIL = null;
            if (kitModel instanceof C1548470qHy) {
                c1548470qHy = (C1548470qHy) kitModel;
            } else {
                c1548470qHy = null;
            }
            adWebStatBusiness.LIZ.getSchemaData();
            c1549180qJ7.getClass();
            if (sSWebViewLIZLLL != null && !TextUtils.isEmpty(str) && c1548470qHy != null) {
                if (c1549180qJ7.LJI == null) {
                    c1549180qJ7.LJI = str;
                }
                if (c1549180qJ7.LIZ == 0) {
                    c1549180qJ7.LIZ = System.currentTimeMillis();
                }
                int iLJI = c1548470qHy.LJI();
                String strLJFF = c1548470qHy.LJFF();
                IntegerParam integerParam = c1548470qHy.LJJIJIL;
                if (integerParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("useWebUrl");
                    integerParam = null;
                }
                Integer value = integerParam.getValue();
                if (value != null) {
                    iIntValue = value.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iLJI == 7) {
                    c1549180qJ7.LIZIZ = 5;
                } else if (!TextUtils.isEmpty(strLJFF) && iIntValue == 1) {
                    C1549510qJe c1549510qJe = C1033090csi.LIZ;
                    if (c1549510qJe.LIZ() != null) {
                        c1549180qJ7.LIZIZ = c1549510qJe.LIZ().LJFF(strLJFF);
                    }
                }
            }
            ISchemaModel kitModel2 = adWebStatBusiness.LIZ.getKitModel();
            if (kitModel2 != null && (kitModel2 instanceof C1549160qJ5)) {
                try {
                    InterfaceC1549070qIw interfaceC1549070qIwLIZJ = C1033090csi.LIZ.LIZJ();
                    if (interfaceC1549070qIwLIZJ != null) {
                        strLJIILLIIL = interfaceC1549070qIwLIZJ.LJIILLIIL();
                    }
                    IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                    if (iAdLandPagePreloadServiceLJIILL != null) {
                        iAdLandPagePreloadServiceLJIILL.LJII(strLJIILLIIL);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.adw", "opagsta7", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    public final void LJIIL(String str, String str2, C0A9I c0a9i) throws JSONException, URISyntaxException {
        String shortClassName;
        String strLJII;
        String strLJII2;
        String className;
        String className2;
        String string;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && !StringsKt__StringsKt.isBlank(str)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("scheme", str2);
            jSONObject.put("from", AdBizWebViewClientDelegate.class.getSimpleName());
            if (c0a9i != null) {
                jSONObject.put("pattern", c0a9i.LIZ());
                jSONObject.put("config_type", c0a9i.LIZIZ());
            }
            if (Intrinsics.areEqual("intent", str2)) {
                try {
                    Intent uri = Intent.parseUri(str, 1);
                    if (uri != null) {
                        String str3 = uri.getPackage();
                        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                            jSONObject.put("package", uri.getPackage());
                        }
                        String shortClassName2 = null;
                        if (uri.getExtras() != null) {
                            Bundle extras = uri.getExtras();
                            if (extras != null) {
                                string = extras.toString();
                            } else {
                                string = null;
                            }
                            jSONObject.put(MiPushMessage.KEY_EXTRA, string);
                        }
                        ComponentName component = uri.getComponent();
                        if (component != null && (className = component.getClassName()) != null && (!StringsKt__StringsKt.isBlank(className))) {
                            ComponentName component2 = uri.getComponent();
                            if (component2 != null) {
                                className2 = component2.getClassName();
                            } else {
                                className2 = null;
                            }
                            jSONObject.put("className", className2);
                        }
                        ComponentName component3 = uri.getComponent();
                        if (component3 != null && (strLJII = LJII(component3)) != null && (!StringsKt__StringsKt.isBlank(strLJII))) {
                            ComponentName component4 = uri.getComponent();
                            if (component4 != null) {
                                strLJII2 = LJII(component4);
                            } else {
                                strLJII2 = null;
                            }
                            jSONObject.put("packageName", strLJII2);
                        }
                        ComponentName component5 = uri.getComponent();
                        if (component5 != null && (shortClassName = component5.getShortClassName()) != null && (!StringsKt__StringsKt.isBlank(shortClassName))) {
                            ComponentName component6 = uri.getComponent();
                            if (component6 != null) {
                                shortClassName2 = component6.getShortClassName();
                            }
                            jSONObject.put("shortClassName", shortClassName2);
                        }
                        String action = uri.getAction();
                        if (action != null && !StringsKt__StringsKt.isBlank(action)) {
                            jSONObject.put("action", uri.getAction());
                        }
                        Set<String> categories = uri.getCategories();
                        if (categories != null && !categories.isEmpty()) {
                            jSONObject.put("categories", uri.getCategories().toString());
                        }
                        String dataString = uri.getDataString();
                        if (dataString != null && !StringsKt__StringsKt.isBlank(dataString)) {
                            jSONObject.put("data", uri.getDataString());
                        }
                        String type = uri.getType();
                        if (type != null && !StringsKt__StringsKt.isBlank(type)) {
                            jSONObject.put("type", uri.getType());
                        }
                        jSONObject.put("flag", uri.getFlags());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ad.adb1", "rint2schmo", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject.put("exception_name", e.getClass().getSimpleName());
                    String message = e.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    jSONObject.put("exception_message", message);
                }
            }
            MonitorUtils.monitorCommonLog("webview_intent_scheme_log", jSONObject);
        }
    }

    @Override // X.C1533400ptf, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        LIZLLL(webView);
        AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) this.b.get(AdWebStatBusiness.class);
        if (adWebStatBusiness != null) {
            adWebStatBusiness.LJIILLIIL(str2, i, String.valueOf(i));
        }
        QuickShopBusiness quickShopBusiness = (QuickShopBusiness) this.b.get(QuickShopBusiness.class);
        if (quickShopBusiness != null) {
            quickShopBusiness.LIZIZ = true;
        }
    }

    public final boolean LJIILJJIL(String str, String str2, boolean z, boolean z2, boolean z3) throws JSONException {
        long jLongValue;
        String value;
        C1548470qHy c1548470qHy;
        C1549160qJ5 c1549160qJ5;
        StringParam stringParam;
        Long longOrNull;
        C1550150qKg c1550150qKg = new C1550150qKg();
        Aweme aweme = C1034100cuL.LIZ;
        Long longOrNull2 = null;
        AwemeRawAd awemeRawAdLIZIZ = null;
        longOrNull2 = null;
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            Aweme aweme2 = C1034100cuL.LIZ;
            if (aweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
            }
            c1550150qKg.LIZ(awemeRawAdLIZIZ, str);
        } else {
            if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            c1550150qKg.LIZ = jLongValue;
            ISchemaModel kitModel = this.b.getKitModel();
            if ((kitModel instanceof C1549160qJ5) && (c1549160qJ5 = (C1549160qJ5) kitModel) != null && (stringParam = c1549160qJ5.LJJLIIIJL) != null) {
                value = stringParam.getValue();
            } else {
                value = null;
            }
            c1550150qKg.LIZIZ = value;
            ISchemaModel kitModel2 = this.b.getKitModel();
            if ((kitModel2 instanceof C1549160qJ5) && (c1548470qHy = (C1548470qHy) kitModel2) != null) {
                longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(c1548470qHy.LIZLLL());
            }
            c1550150qKg.LJIIIIZZ = longOrNull2;
            c1550150qKg.LIZJ = str;
            HashMap map = new HashMap();
            map.put("open_url", str);
            c1550150qKg.LJI = new JSONObject(map);
        }
        c1550150qKg.LJ = "landing_ad";
        c1550150qKg.LJII = true;
        c1550150qKg.LJIIJ = z;
        c1550150qKg.LJIIJJI = z2;
        c1550150qKg.LJIIL = z3;
        if (C1570310qrC.LIZIZ.LJIIIIZZ(this.b.getActivity(), c1550150qKg)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r27, java.lang.String r28, android.net.Uri r29, java.lang.String r30, boolean r31, java.lang.String r32, com.bytedance.ies.bullet.kit.web.SSWebView r33, com.bytedance.ies.bullet.service.base.web.IWebKitViewService r34) throws org.json.JSONException, java.net.URISyntaxException {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.module.ad.AdBizWebViewClientDelegate.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, android.net.Uri, java.lang.String, boolean, java.lang.String, com.bytedance.ies.bullet.kit.web.SSWebView, com.bytedance.ies.bullet.service.base.web.IWebKitViewService):boolean");
    }
}
