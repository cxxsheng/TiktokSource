package com.bytedance.ies.seclink.impl;

import X.AnonymousClass0158;
import X.C01Z8;
import X.C1520340pYb;
import X.C1557170qW0;
import X.C1557180qW1;
import X.C1557190qW2;
import X.C1557220qW5;
import X.C1557230qW6;
import X.C1557260qW9;
import X.C1570160qqx;
import X.C1571430qt0;
import X.C1571500qt7;
import X.C1571530qtA;
import X.C2389081IXn;
import X.C2389091IXo;
import X.C776590URq;
import X.C776600URr;
import X.InterfaceC1274130j9U;
import X.InterfaceC1557240qW7;
import X.InterfaceC1557250qW8;
import X.InterfaceC900103Wy;
import X.RunnableC1571570qtE;
import X.ViewOnAttachStateChangeListenerC919903bu;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.applog.AppLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.seclink.impl.BizInfoManager;
import com.bytedance.ies.seclink.impl.SecLinkManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import com.bytedance.webx.seclink.util.ReportUtil;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SecLinkManager {
    public static final Map<View, ISecLinkStrategy> LIZ = new ConcurrentHashMap();

    /* loaded from: classes21.dex */
    public interface SecLinkDataApi {
        @POST
        Call<String> executePost(@Url String str, @Body TypedOutput typedOutput, @HeaderList List<Header> list);
    }

    static {
        C2389081IXn c2389081IXn;
        boolean z;
        C1557190qW2 c1557190qW2 = new C1557190qW2();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c1557190qW2.LIZ = String.valueOf(appContextManager.getAppId());
        c1557190qW2.LJ = "https://link.wtturl.cn/";
        c1557190qW2.LIZIZ = "zh-Hans";
        c1557190qW2.LJIIIIZZ = new InterfaceC1557240qW7() { // from class: X.0qW4
            @Override // X.InterfaceC1557240qW7
            public final String deviceId() {
                return AppLog.getDid();
            }
        };
        c1557190qW2.LIZLLL = appContextManager.getChannel();
        c1557190qW2.LIZJ = appContextManager.getVersionName();
        c1557190qW2.LJII = new InterfaceC900103Wy() { // from class: X.03Ww
            @Override // X.InterfaceC900103Wy
            public final Map<String, Object> LIZ(String str, String str2) {
                String str3;
                Map<String, Object> map = null;
                if (str2 == null) {
                    return null;
                }
                try {
                    Integer num = (Integer) BizInfoManager.LIZIZ.get((Object) str2);
                    if (num == null) {
                        return null;
                    }
                    C900003Wx c900003Wx = BizInfoManager.LIZ.get(num);
                    if (c900003Wx != null) {
                        str3 = c900003Wx.LIZIZ;
                    } else {
                        str3 = null;
                    }
                    if (!Intrinsics.areEqual(str3, str) || c900003Wx == null) {
                        return null;
                    }
                    map = c900003Wx.LIZJ;
                    return map;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.sec1.im.glo18", "bizi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return map;
                }
            }
        };
        c1557190qW2.LJI = new InterfaceC1557250qW8() { // from class: X.0qW3
            @Override // X.InterfaceC1557250qW8
            public final void report(String str, JSONObject jSONObject) {
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.ies.seclink.impl.SecLinkManager", "com.bytedance.ies.seclink.impl.SecLinkManager$secLinkConfig$2", "report", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        };
        c1557190qW2.LJFF = new InterfaceC1274130j9U() { // from class: X.0j9Q
            @Override // X.InterfaceC1274130j9U
            public final String LIZIZ(String url, JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                if (TextUtils.isEmpty(url)) {
                    return null;
                }
                SecLinkManager.SecLinkDataApi secLinkDataApi = (SecLinkManager.SecLinkDataApi) RetrofitUtils.createSsService("https://link.wtturl.cn/", SecLinkManager.SecLinkDataApi.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Header("Content-Type", "application/json"));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return secLinkDataApi.executePost(url, new TypedByteArray(null, bytes, new String[0]), arrayList).execute().body();
            }

            @Override // X.InterfaceC1274130j9U
            public final void LIZ(String url, JSONObject jsonObject, final C1571560qtD listener) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (TextUtils.isEmpty(url)) {
                    return;
                }
                SecLinkManager.SecLinkDataApi secLinkDataApi = (SecLinkManager.SecLinkDataApi) RetrofitUtils.createSsService("https://link.wtturl.cn/", SecLinkManager.SecLinkDataApi.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Header("Content-Type", "application/json"));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                secLinkDataApi.executePost(url, new TypedByteArray(null, bytes, new String[0]), arrayList).enqueue(new Callback<String>() { // from class: X.0j9R
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<String> call, Throwable t2) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        ((C1571560qtD) listener).LIZ(t2.getMessage());
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<String> call, SsResponse<String> response) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        ((C1571560qtD) listener).LIZIZ(response.body());
                    }
                });
            }
        };
        C1557180qW1 c1557180qW1 = new C1557180qW1(c1557190qW2);
        Context applicationContext = appContextManager.getApplicationContext();
        if (!SecLinkFacade.LIZLLL) {
            if (applicationContext != null) {
                if (!TextUtils.isEmpty(c1557180qW1.LIZ)) {
                    if (!TextUtils.isEmpty(c1557180qW1.LIZLLL)) {
                        if (c1557180qW1.LJIIIZ != null) {
                            if (!TextUtils.isEmpty(null)) {
                                c1557180qW1.LIZIZ(null);
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (SecLinkFacade.LIZIZ != null) {
                                z = true;
                                SecLinkFacade.LIZLLL(c1557180qW1);
                            } else {
                                z = false;
                                SecLinkFacade.LIZ = applicationContext.getApplicationContext();
                                SecLinkFacade.LIZIZ = c1557180qW1;
                                SecLinkFacade.LIZJ = true;
                            }
                            C1557180qW1 c1557180qW12 = SecLinkFacade.LIZIZ;
                            if (c1557180qW12 != null) {
                                InterfaceC1557250qW8 interfaceC1557250qW8 = c1557180qW12.LJIIJ;
                                if (interfaceC1557250qW8 != null) {
                                    C1557230qW6.LIZ = interfaceC1557250qW8;
                                }
                                InterfaceC1274130j9U interfaceC1274130j9U = c1557180qW12.LJIIJJI;
                                if (interfaceC1274130j9U != null) {
                                    C1571530qtA.LIZLLL = interfaceC1274130j9U;
                                }
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("updateCfg=");
                            sb.append(z);
                            ReportUtil.LJFF(jCurrentTimeMillis2, "initSecLink", StringBuilderCache.release(sb));
                            C1571500qt7 c1571500qt7LIZJ = C1571500qt7.LIZJ();
                            if (!c1571500qt7LIZJ.LJIIJ) {
                                C1570160qqx c1570160qqx = C1557220qW5.LIZ;
                                RunnableC1571570qtE runnableC1571570qtE = new RunnableC1571570qtE(c1571500qt7LIZJ);
                                TransmitHandler transmitHandler = c1570160qqx.LIZIZ;
                                if (transmitHandler != null) {
                                    transmitHandler.post(runnableC1571570qtE);
                                }
                                c1571500qt7LIZJ.LJIIJ = true;
                            }
                            SecLinkFacade.LIZLLL = true;
                        } else {
                            throw new RuntimeException("deviceInfoProver can not be null.");
                        }
                    } else {
                        throw new RuntimeException("appVersion can not be empty.");
                    }
                } else {
                    throw new RuntimeException("app_id can not be empty.");
                }
            } else {
                throw new RuntimeException("context can not be null.");
            }
        }
        SecLinkFacade.LIZ(C1520340pYb.LIZ(Collections.singletonList("host"), false));
        if (AnonymousClass0158.LIZ().LIZIZ()) {
            SecLinkFacade.LIZIZ.LJII = AnonymousClass0158.LIZ().LIZLLL();
            C2389081IXn c2389081IXn2 = C2389091IXo.LIZ;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c2389081IXn = C2389091IXo.LIZ;
                C2389081IXn c2389081IXn3 = (C2389081IXn) settingsManager.getValueSafely("seclink_white_list_config", C2389081IXn.class, c2389081IXn);
                if (c2389081IXn3 != null) {
                    c2389081IXn = c2389081IXn3;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.sec1.set1.sec44", "g", "java/lang/Throwable", ProfileManager.VERSION);
                c2389081IXn = C2389091IXo.LIZ;
            }
            SecLinkFacade.LIZ(c2389081IXn.LIZ());
        } else {
            SecLinkFacade.LIZ(C01Z8.LIZIZ.LIZ.getShareH5UrlWhitelist());
        }
        C1571430qt0.LIZ = false;
    }

    public static String LIZ(String str) {
        C776590URq c776590URq;
        String strLIZ;
        final String str2;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            if (C1557170qW0.LIZIZ("http", Uri.parse(str).getScheme())) {
                try {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    c776590URq = C776600URr.LIZ;
                    C776590URq c776590URq2 = (C776590URq) settingsManager.getValueSafely("seclink_re_force_https", C776590URq.class, c776590URq);
                    if (c776590URq2 != null) {
                        c776590URq = c776590URq2;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.sec1.set1.sec31", "g", "java/lang/Throwable", ProfileManager.VERSION);
                    c776590URq = C776600URr.LIZ;
                }
                if (c776590URq.LIZ()) {
                    strLIZ = C1557170qW0.LIZ(AppContextManager.INSTANCE.getApplicationContext(), str);
                } else {
                    strLIZ = str;
                }
                if (!C1557170qW0.LIZIZ(strLIZ, str)) {
                    if (str != null) {
                        str2 = str;
                    } else {
                        str2 = "";
                    }
                    Task.callInBackground(new Callable() { // from class: X.0iAL
                        public final /* synthetic */ String b = "LOAD";
                        public final /* synthetic */ String c = "convert";

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Object objCreateFailure;
                            Map<View, ISecLinkStrategy> map = SecLinkManager.LIZ;
                            String str3 = str2;
                            String str4 = this.b;
                            String str5 = this.c;
                            try {
                                Gson gson = C1242220iK1.LIZ;
                                objCreateFailure = new JSONObject(C1242220iK1.LIZJ(MapsKt__MapsKt.mapOf(TuplesKt.to("hybrid_url", str3), TuplesKt.to("container", str3), TuplesKt.to("page", C1281690jLg.LIZ()), TuplesKt.to("request_url", str3), TuplesKt.to("method", str4), TuplesKt.to("action", str5))));
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.ie.sec1.im.SecLinkManager$reportIllegalUrl$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                                boolean z = C1236240iAN.LIZ;
                                C1236240iAN.LIZIZ((JSONObject) objCreateFailure, 1, "https_guard_illegal_url");
                            }
                            return Result.m1865boximpl(objCreateFailure);
                        }
                    });
                }
                return strLIZ;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sec1.im.sec9", "con1urinnee", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return str;
    }

    public static String LIZIZ(WebView webView) {
        Context context;
        String stringExtra;
        SSWebView sSWebView;
        if ((webView instanceof SSWebView) && (sSWebView = (SSWebView) webView) != null) {
            return sSWebView.getSecLinkScene();
        }
        if (webView.getContext() instanceof MutableContextWrapper) {
            Context context2 = webView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.content.MutableContextWrapper");
            context = ((ContextWrapper) context2).getBaseContext();
        } else {
            context = webView.getContext();
        }
        if (!(context instanceof Activity)) {
            return null;
        }
        Activity activity = (Activity) context;
        Intent intent = activity.getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("rn_scene")) != null) {
            return stringExtra;
        }
        Intent intent2 = activity.getIntent();
        if (intent2 == null) {
            return null;
        }
        return intent2.getStringExtra("sec_link_scene");
    }

    public static void LIZJ(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        ISecLinkStrategy iSecLinkStrategyGenerateAsyncStrategy = SecLinkFacade.generateAsyncStrategy(webView, str);
        Intrinsics.checkNotNullExpressionValue(iSecLinkStrategyGenerateAsyncStrategy, "generateAsyncStrategy(...)");
        LIZLLL(webView, str, iSecLinkStrategyGenerateAsyncStrategy);
    }

    public static void LIZLLL(WebView webView, String str, ISecLinkStrategy secLinkStrategy) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(secLinkStrategy, "secLinkStrategy");
        webView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC919903bu(secLinkStrategy));
        secLinkStrategy.LIZ(new C1557260qW9());
        secLinkStrategy.prepare();
        ((ConcurrentHashMap) LIZ).put(webView, secLinkStrategy);
        webView.setTag(R.id.yv4, Boolean.TRUE);
        webView.setTag(R.id.yv5, str);
    }
}
