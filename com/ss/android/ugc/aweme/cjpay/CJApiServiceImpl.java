package com.ss.android.ugc.aweme.cjpay;

import X.AnonymousClass0415;
import X.C1523100pd3;
import X.C1532430ps6;
import X.C19523211Jr;
import X.C19523411Jt;
import X.C813940Vpd;
import X.C835880Wjv;
import X.InterfaceC1483300oar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.adapter.ICJExternalEventCenterAdapter;
import com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter;
import com.android.ttcjpaysdk.base.adapter.ICJExternalLynxServiceAdapter;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.base.service.ICJExternalEventCenterCallback;
import com.android.ttcjpaysdk.base.service.ICJExternalLivePluginCallback;
import com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback;
import com.android.ttcjpaysdk.ttcjpayapi.IBasicMode;
import com.android.ttcjpaysdk.ttcjpayapi.ICJHostLoginCallback;
import com.android.ttcjpaysdk.ttcjpayapi.ICJHostLoginService;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayJSBMethod;
import com.android.ttcjpaysdk.ttcjpayapi.ITTCJPayPhoneCarrierService;
import com.android.ttcjpaysdk.ttcjpayapi.OnTTCJPayAuthTokenResult;
import com.android.ttcjpaysdk.ttcjpayapi.OnTTCJPayMaskedPhoneResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayHostJSBMethodsInterface;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayMonitor;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayOpenSchemeWithContextInterface;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.caijing.sdk.biz.outerpay.CJOuterPay;
import com.bytedance.caijing.sdk.biz.outerpay.api.CJOuterPayApiService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.applog.AppLogService;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJLynxError;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginInfoData;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.api.kvstore.CJKVStoreService;
import com.bytedance.caijing.sdk.infra.base.api.wxpay.WXPayService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.event.Subscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.ttcjpaysdk.code.common.CJCodeCommon;
import com.bytedance.ttcjpaysdk.code.fkm.CJFkm;
import com.bytedance.ttcjpaysdk.code.skm.api.CJSkm;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.ss.android.account.token.TTTokenInterceptor;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.TelecomCarrierService;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.hostimpl.CJHostEnvController;
import com.ss.android.ugc.aweme.cjpay.hostimpl.init.CJAwemeDeviceInterceptorHostConfig;
import com.ss.android.ugc.aweme.cjpay.overrideurl.CJPayOverrideUrlLoading;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.crossplatform.monitor.MonitorSessionManager;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.live.ILiveHostOuterService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CJApiServiceImpl implements ICJApiService {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static volatile CJApiServiceImpl LIZIZ;

    public static CJApiServiceImpl LJIIJJI() {
        if (LIZIZ == null) {
            synchronized (CJApiServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CJApiServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final PluginInfoData LJIIIZ() {
        return CJHostEnvController.LIZ.getPluginInfo();
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final boolean isCJPluginReady() {
        return CJHostEnvController.LIZ.isCJPluginReady();
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final List<IInterceptor> LJI() {
        return CollectionsKt__CollectionsJVMKt.listOf(new IInterceptor() { // from class: X.12T8
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final /* synthetic */ String getName() {
                return getClass().getName();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                Uri uri;
                Uri uri2;
                try {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("matchInterceptRules original schema: ");
                    if (routeIntent == null) {
                        uri = null;
                    } else {
                        uri = routeIntent.getUri();
                    }
                    sb.append(uri);
                    aLogServiceLIZJ.i("CJTripRouteInterceptor", StringBuilderCache.release(sb));
                    if (routeIntent == null || (uri2 = routeIntent.getUri()) == null) {
                        return false;
                    }
                    return Intrinsics.areEqual(uri2.getAuthority(), "trip_service");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.ro.cjt", "matintrul1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return false;
                }
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Uri uri;
                Uri uri2;
                try {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("context: ");
                    sb.append(context);
                    aLogServiceLIZJ.i("CJTripRouteInterceptor", StringBuilderCache.release(sb));
                    ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onInterceptRoute original schema: ");
                    if (routeIntent == null) {
                        uri = null;
                    } else {
                        uri = routeIntent.getUri();
                    }
                    sb2.append(uri);
                    aLogServiceLIZJ2.i("CJTripRouteInterceptor", StringBuilderCache.release(sb2));
                    if (routeIntent != null && (uri2 = routeIntent.getUri()) != null && Intrinsics.areEqual(uri2.getAuthority(), "trip_service")) {
                        String string = uri2.buildUpon().scheme("sslocal").authority("cjpay").path("trip_service").toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("new schema: ");
                        sb3.append(string);
                        aLogServiceLIZJ3.i("CJTripRouteInterceptor", StringBuilderCache.release(sb3));
                        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
                        companion.setContext(context);
                        companion.openH5ByScheme(string);
                        return true;
                    }
                    Result.m1866constructorimpl(null);
                    return false;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.ro.cjt", "ointrou", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return false;
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final void LJII() {
        CJFkm.INSTANCE.getClass();
        CJFkm.LIZIZ();
    }

    public static ICJApiService LJIIJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICJApiService.class, false);
        if (serviceFromMap != null) {
            return (ICJApiService) serviceFromMap;
        }
        return LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final C1532430ps6 LJFF() {
        if (!LIZ.getAndSet(true)) {
            Annie.LJIIL(InterfaceC1483300oar.class, new InterfaceC1483300oar() { // from class: X.12EE
                @Override // X.InterfaceC1483300oar
                public final void LJLI(Context context, Uri uri) {
                    boolean z;
                    Activity activity;
                    boolean z2;
                    Activity activity2;
                    Activity activity3;
                    Window window;
                    Uri uriBuild;
                    Set<String> queryParameterNames;
                    String queryParameter;
                    String queryParameter2;
                    String strDecode;
                    List<String> listSplit$default;
                    String queryParameter3;
                    String queryParameter4;
                    String queryParameter5;
                    String strDecode2;
                    List<String> listSplit$default2;
                    Activity activity4;
                    Activity activity5;
                    Window window2;
                    boolean z3;
                    List<String> listSplit$default3;
                    try {
                        if (context != null && uri != null) {
                            try {
                                if (Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("is_cj_biz"))) {
                                    C12EF c12ef = C12EF.a;
                                    if (!AccountProxyService.userService().isLogin()) {
                                        ICJTagKt.i(c12ef, "user is not login");
                                        return;
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    String queryParameter6 = uri.getQueryParameter("wallet_popup_url");
                                    if (queryParameter6 == null && (queryParameter6 = uri.getQueryParameter("bill_detail_url")) == null) {
                                        queryParameter6 = uri.getQueryParameter("phone_popup_url");
                                    }
                                    String queryParameter7 = uri.getQueryParameter("cj_popup_session_id");
                                    if (queryParameter6 == null || !(!StringsKt__StringsKt.isBlank(queryParameter6))) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        if (!StringsKt__StringsJVMKt.startsWith$default(queryParameter6, "sslocal://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(queryParameter6, "aweme://", false, 2, null) && ((queryParameter6 = Uri.decode(queryParameter6)) == null || (!StringsKt__StringsJVMKt.startsWith$default(queryParameter6, "sslocal://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(queryParameter6, "aweme://", false, 2, null)))) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("schema is not in [sslocal, aweme]. schema: ");
                                            sb.append(queryParameter6);
                                            ICJTagKt.i(c12ef, StringBuilderCache.release(sb));
                                            return;
                                        }
                                        Uri.Builder builderBuildUpon = Uri.parse(queryParameter6).buildUpon();
                                        String queryParameter8 = uri.getQueryParameter("popup_scheme_query_keys");
                                        if (queryParameter8 != null && (listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) queryParameter8, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                                            for (String str : listSplit$default3) {
                                                String queryParameter9 = uri.getQueryParameter(str);
                                                if (queryParameter9 != null) {
                                                    builderBuildUpon.appendQueryParameter(str, queryParameter9);
                                                }
                                            }
                                        }
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        builderBuildUpon.appendQueryParameter("open_half_screen_time", String.valueOf(jCurrentTimeMillis2));
                                        Uri uriBuild2 = builderBuildUpon.build();
                                        if (queryParameter7 != null) {
                                            if (!StringsKt__StringsKt.isBlank(queryParameter7)) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            Boolean boolValueOf = Boolean.valueOf(z3);
                                            if (boolValueOf != null && boolValueOf.booleanValue()) {
                                                Uri.Builder builderBuildUpon2 = uriBuild2.buildUpon();
                                                builderBuildUpon2.appendQueryParameter("cj_popup_session_id", queryParameter7);
                                                uriBuild2 = builderBuildUpon2.build();
                                            }
                                        }
                                        if (Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("trans_status_bar")) && (context instanceof Activity) && (activity5 = (Activity) context) != null && (window2 = activity5.getWindow()) != null) {
                                            window2.setStatusBarColor(0);
                                        }
                                        C2249061Cth.LIZLLL();
                                        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                                        if (context instanceof Activity) {
                                            activity4 = (Activity) context;
                                        } else {
                                            activity4 = null;
                                        }
                                        c2249061Cth.LJI(activity4, uriBuild2.toString());
                                        AppLogService appLogServiceLIZ = CJHelper.LIZ();
                                        JSONObject jSONObjectLIZIZ = C12EF.LIZIZ();
                                        KtSafeMethodExtensionKt.safePut(jSONObjectLIZIZ, "popup_entry", C12EF.LIZ(queryParameter6));
                                        appLogServiceLIZ.onEventV3("wallet_homepage_open_half_screen_popup", jSONObjectLIZIZ);
                                        JSONObject jSONObjectLIZIZ2 = C12EF.LIZIZ();
                                        KtSafeMethodExtensionKt.safePut(jSONObjectLIZIZ2, "popup_url", C12EF.LIZ(queryParameter6));
                                        KtSafeMethodExtensionKt.safePut(jSONObjectLIZIZ2, "open_half_screen_time", Long.valueOf(jCurrentTimeMillis2));
                                        CJHelper.LIZ().onEventV3("wallet_homepage_open_half_screen_popup", jSONObjectLIZIZ2);
                                        CJHelper.LIZJ().i("wallet_homepage_open_half_screen_popup", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ2));
                                        return;
                                    }
                                    String queryParameter10 = uri.getQueryParameter("popup_entry");
                                    if (queryParameter10 != null && (!StringsKt__StringsKt.isBlank(queryParameter10))) {
                                        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("sslocal").authority("webcast_redirect").appendQueryParameter("entry", queryParameter10);
                                        Uri.Builder builderAuthority = new Uri.Builder().scheme("mock").authority("mock");
                                        String queryParameter11 = uri.getQueryParameter("popup_scheme_query_keys");
                                        if (queryParameter11 != null && (strDecode2 = Uri.decode(queryParameter11)) != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strDecode2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                                            for (String str2 : listSplit$default2) {
                                                String queryParameter12 = uri.getQueryParameter(str2);
                                                if (queryParameter12 != null) {
                                                    builderAppendQueryParameter.appendQueryParameter(str2, queryParameter12);
                                                }
                                            }
                                        }
                                        Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                                        if (queryParameterNames2 != null) {
                                            for (String str3 : queryParameterNames2) {
                                                if (str3 != null) {
                                                    try {
                                                        if (StringsKt__StringsJVMKt.startsWith$default(str3, "p_s_", false, 2, null) && (queryParameter5 = uri.getQueryParameter(str3)) != null) {
                                                            builderAppendQueryParameter.appendQueryParameter(StringsKt__StringsKt.removePrefix(str3, (CharSequence) "p_s_"), queryParameter5);
                                                        }
                                                        if (StringsKt__StringsJVMKt.startsWith$default(str3, "p_u_", false, 2, null) && (queryParameter4 = uri.getQueryParameter(str3)) != null) {
                                                            builderAuthority.appendQueryParameter(StringsKt__StringsKt.removePrefix(str3, (CharSequence) "p_u_"), queryParameter4);
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.CJAnnieXWebcastHelper$registerAnnieService$1", "onProvideLiveFragment", "java/lang/Throwable", ProfileManager.VERSION);
                                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                        String queryParameter13 = uri.getQueryParameter("scheme_query");
                                        if (queryParameter13 != null && (!StringsKt__StringsKt.isBlank(queryParameter13)) && (uriBuild = new Uri.Builder().scheme("mock").authority("mock").query(queryParameter13).build()) != null && (queryParameterNames = uriBuild.getQueryParameterNames()) != null) {
                                            for (String str4 : queryParameterNames) {
                                                if (str4 != null) {
                                                    if (StringsKt__StringsJVMKt.startsWith$default(str4, "p_s_", false, 2, null) && (queryParameter3 = uriBuild.getQueryParameter(str4)) != null) {
                                                        builderAppendQueryParameter.appendQueryParameter(StringsKt__StringsKt.removePrefix(str4, (CharSequence) "p_s_"), queryParameter3);
                                                    }
                                                    if (Intrinsics.areEqual(str4, "popup_scheme_query_keys") && (queryParameter2 = uriBuild.getQueryParameter(str4)) != null && (strDecode = Uri.decode(queryParameter2)) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strDecode, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                                                        for (String str5 : listSplit$default) {
                                                            String queryParameter14 = uriBuild.getQueryParameter(str5);
                                                            if (queryParameter14 != null) {
                                                                builderAppendQueryParameter.appendQueryParameter(str5, queryParameter14);
                                                            }
                                                        }
                                                    }
                                                    if (StringsKt__StringsJVMKt.startsWith$default(str4, "p_u_", false, 2, null) && (queryParameter = uriBuild.getQueryParameter(str4)) != null) {
                                                        builderAuthority.appendQueryParameter(StringsKt__StringsKt.removePrefix(str4, (CharSequence) "p_u_"), queryParameter);
                                                    }
                                                }
                                            }
                                            activity = null;
                                        } else {
                                            activity = null;
                                        }
                                        String query = builderAuthority.build().getQuery();
                                        if (query != null) {
                                            z2 = true;
                                            if (!StringsKt__StringsKt.isBlank(query)) {
                                                builderAppendQueryParameter.appendQueryParameter("url_query", query);
                                            }
                                        } else {
                                            z2 = true;
                                        }
                                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        builderAppendQueryParameter.appendQueryParameter("open_half_screen_time", String.valueOf(jCurrentTimeMillis3));
                                        Uri uriBuild3 = builderAppendQueryParameter.build();
                                        if (queryParameter7 != null) {
                                            if (StringsKt__StringsKt.isBlank(queryParameter7)) {
                                                z2 = false;
                                            }
                                            Boolean boolValueOf2 = Boolean.valueOf(z2);
                                            if (boolValueOf2 != null && boolValueOf2.booleanValue()) {
                                                Uri.Builder builderBuildUpon3 = uriBuild3.buildUpon();
                                                builderBuildUpon3.appendQueryParameter("cj_popup_session_id", queryParameter7);
                                                uriBuild3 = builderBuildUpon3.build();
                                            }
                                        }
                                        if (Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("trans_status_bar")) && (context instanceof Activity) && (activity3 = (Activity) context) != null && (window = activity3.getWindow()) != null) {
                                            window.setStatusBarColor(0);
                                        }
                                        C2249061Cth.LIZLLL();
                                        C2249061Cth c2249061Cth2 = C2249061Cth.LJFF;
                                        if (context instanceof Activity) {
                                            activity2 = (Activity) context;
                                        } else {
                                            activity2 = activity;
                                        }
                                        c2249061Cth2.LJI(activity2, uriBuild3.toString());
                                        JSONObject jSONObjectLIZIZ3 = C12EF.LIZIZ();
                                        KtSafeMethodExtensionKt.safePut(jSONObjectLIZIZ3, "popup_entry", queryParameter10);
                                        KtSafeMethodExtensionKt.safePut(jSONObjectLIZIZ3, "open_half_screen_time", Long.valueOf(jCurrentTimeMillis3));
                                        CJHelper.LIZ().onEventV3("wallet_homepage_open_half_screen_popup", jSONObjectLIZIZ3);
                                        CJHelper.LIZJ().i("wallet_homepage_open_half_screen_popup", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ3));
                                        return;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }, "webcast");
        }
        return new C1532430ps6();
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final boolean isStdUIDebugMode() {
        SharedPreferences sharedPreference;
        CJKVStoreService cJKVStoreService = (CJKVStoreService) CJServiceManager.INSTANCE.getServiceNonNull(CJKVStoreService.class);
        if (cJKVStoreService == null || (sharedPreference = cJKVStoreService.getSharedPreference("cj_std_ui_debug_sp_name", 0)) == null) {
            return false;
        }
        return sharedPreference.getBoolean("cj_std_ui_debug_enable_key", false);
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final boolean isVerifyDebuggable() {
        SharedPreferences sharedPreference;
        CJKVStoreService cJKVStoreService = (CJKVStoreService) CJServiceManager.INSTANCE.getServiceNonNull(CJKVStoreService.class);
        if (cJKVStoreService == null || (sharedPreference = cJKVStoreService.getSharedPreference("cj_std_verify_debug_sp_name", 0)) == null) {
            return false;
        }
        return sharedPreference.getBoolean("cj_std_verify_debug_enable_key", false);
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final boolean isVerifyDefaultMode() {
        SharedPreferences sharedPreference;
        CJKVStoreService cJKVStoreService = (CJKVStoreService) CJServiceManager.INSTANCE.getServiceNonNull(CJKVStoreService.class);
        if (cJKVStoreService == null || (sharedPreference = cJKVStoreService.getSharedPreference("cj_std_verify_debug_sp_name", 0)) == null) {
            return false;
        }
        return sharedPreference.getBoolean("cj_std_verify_key", false);
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final void preLoadOptConfigFromAB() {
        CJOuterPay.LIZ.getClass();
        CJOuterPay.LIZIZ();
        CJFkm.INSTANCE.getClass();
        CJFkm.LIZJ();
        CJCodeCommon.INSTANCE.preloadConfigFromAB();
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final void LIZLLL(Object resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        WXPayService wXPayService = (WXPayService) CJServiceManager.INSTANCE.getService(WXPayService.class);
        if (wXPayService != null) {
            wXPayService.receiveMiniAppResp(resp);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final boolean LJIIIIZZ(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CJOuterPay.LIZ.getClass();
        CJOuterPayApiService cJOuterPayApiService = (CJOuterPayApiService) CJServiceManager.INSTANCE.getService(CJOuterPayApiService.class);
        if (cJOuterPayApiService != null) {
            return cJOuterPayApiService.getIsDisableBack(activity);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final void LIZ(Intent intent) {
        C19523211Jr.LIZ.getClass();
        if (C19523211Jr.LJIIL) {
            String str = C19523211Jr.LJIIIZ;
            if (!StringsKt__StringsJVMKt.equals(str, "credit_sign", true) && !StringsKt__StringsJVMKt.equals(str, "Sign", true)) {
                CJOuterPay.LIZ.getClass();
                CJOuterPayApiService cJOuterPayApiService = (CJOuterPayApiService) CJServiceManager.INSTANCE.getService(CJOuterPayApiService.class);
                if (cJOuterPayApiService != null) {
                    cJOuterPayApiService.preload(intent, "launch_task");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final void initCJSDK(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C1523100pd3.LIZ().LJII() == 0) {
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(from);
            sb.append(", disable host init");
            aLogServiceLIZJ.i("CJApiServiceImpl", StringBuilderCache.release(sb));
            return;
        }
        if (C19523411Jt.LIZ.getAndSet(true)) {
            CJHelper.LIZJ().i("CJSDKInitController", "already init，return");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start init from ");
        sb2.append(from);
        aLogServiceLIZJ2.i("CJSDKInitController", StringBuilderCache.release(sb2));
        TTCJPayUtils.Companion companion = TTCJPayUtils.Companion;
        companion.getInstance().setContext(CJHelper.LIZIZ().getHostApplication());
        TTCJPayUtils companion2 = companion.getInstance();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        companion2.setAid(String.valueOf(appContextManager.getAppId()));
        companion.getInstance().setAppUpdateVersion(String.valueOf(appContextManager.getUpdateVersionCode()));
        companion.getInstance().setDid(AppLog.getServerDeviceId());
        companion.getInstance().setUid(AppLog.getUserId());
        companion.getInstance().setToastAdapter(new C835880Wjv());
        companion.getInstance().setLoadingAdapter(new AnonymousClass0415());
        companion.getInstance().setBasicModeCallback(new IBasicMode() { // from class: X.11Km
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IBasicMode
            public final boolean isBasicMode() {
                return ComplianceServiceProvider.businessService().isGuestMode();
            }
        });
        companion.getInstance().setMonitor(new TTCJPayMonitor() { // from class: X.11Ju
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayMonitor
            public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                MonitorUtils.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
            }
        });
        companion.getInstance().setFollowSystemTheme(true);
        companion.getInstance().setOpenSchemeWithContextCallback(new TTCJPayOpenSchemeWithContextInterface() { // from class: X.11KR
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayOpenSchemeWithContextInterface
            public final void openScheme(Context context, String str) {
                Intent intentLJJJLZIJ;
                ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("OpenSchemeWithContext  ");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(context);
                aLogServiceLIZJ3.i("CJSDKInitController", StringBuilderCache.release(sb3));
                CJHelper.LIZJ().i("CJSDKInitController", Log.getStackTraceString(new Error("OpenSchemeWithContext")));
                if (str != null && str.length() != 0 && context != null) {
                    if (context instanceof Activity) {
                        C2249061Cth.LIZLLL();
                        Activity activity = (Activity) context;
                        if (!C2249061Cth.LJFF.LJI(activity, str)) {
                            ILiveHostOuterService iLiveHostOuterServiceLJ = LiveHostOuterService.LJ();
                            if (iLiveHostOuterServiceLJ != null) {
                                intentLJJJLZIJ = iLiveHostOuterServiceLJ.LJJJLZIJ(context);
                            } else {
                                intentLJJJLZIJ = null;
                            }
                            ALogService aLogServiceLIZJ4 = CJHelper.LIZJ();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("OpenSchemeWithContext intent: ");
                            sb4.append(intentLJJJLZIJ);
                            aLogServiceLIZJ4.i("CJSDKInitController", StringBuilderCache.release(sb4));
                            if (intentLJJJLZIJ != null) {
                                intentLJJJLZIJ.setData(Uri.parse(str));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentLJJJLZIJ);
                                return;
                            }
                            return;
                        }
                        ALogService aLogServiceLIZJ5 = CJHelper.LIZJ();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("OpenSchemeWithContext success ");
                        sb5.append(str);
                        sb5.append(", ");
                        sb5.append(context);
                        aLogServiceLIZJ5.i("CJSDKInitController", StringBuilderCache.release(sb5));
                        return;
                    }
                    ALogService aLogServiceLIZJ6 = CJHelper.LIZJ();
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("cjContext is not  Activity OpenSchemeWithContext ");
                    sb6.append(str);
                    sb6.append(", ");
                    sb6.append(context);
                    aLogServiceLIZJ6.i("CJSDKInitController", StringBuilderCache.release(sb6));
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(str);
                }
            }
        });
        companion.getInstance().setExternalLynxServiceAdapter(new ICJExternalLynxServiceAdapter() { // from class: X.1E75
            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxServiceAdapter
            public final ICJExternalLynxCardAdapter createHybridCard(Context context, Uri uri, final ICJExternalLynxCardCallback iCJExternalLynxCardCallback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                final ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                final HybridCard hybridCardLIZIZ = iLiveOuterServiceLLLLLLIL.LLF().LIZIZ(context, uri, new CommonLifecycle() { // from class: X.1ITD
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        ICJExternalLynxCardCallback iCJExternalLynxCardCallback2;
                        if (view != null && (iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback) != null) {
                            iCJExternalLynxCardCallback2.onLoadSuccess(view);
                            iCJExternalLynxCardCallback2.onRuntimeReady(view);
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareTemplateEnd(boolean z) {
                        ICJExternalLynxCardCallback iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback;
                        if (iCJExternalLynxCardCallback2 != null) {
                            iCJExternalLynxCardCallback2.onTemplateLoaded(null, z);
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onInnerFallback(int i, String errorMessage) {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        ICJExternalLynxCardCallback iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback;
                        if (iCJExternalLynxCardCallback2 != null) {
                            iCJExternalLynxCardCallback2.onFallback();
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadStart(View view, boolean z) {
                        ICJExternalLynxCardCallback iCJExternalLynxCardCallback2;
                        if (view != null && (iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback) != null) {
                            iCJExternalLynxCardCallback2.onPageStart(view, null);
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onContainerError(View view, int i, String errorMessage) {
                        ICJExternalLynxCardCallback iCJExternalLynxCardCallback2;
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        if (view != null && (iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback) != null) {
                            iCJExternalLynxCardCallback2.onReceivedError(view, errorMessage);
                        }
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadFail(View view, String str, String str2) {
                        ICJExternalLynxCardCallback iCJExternalLynxCardCallback2;
                        if (view != null && (iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback) != null) {
                            iCJExternalLynxCardCallback2.onLoadFailed(view, str2);
                        }
                    }
                });
                if (hybridCardLIZIZ == null) {
                    return null;
                }
                hybridCardLIZIZ.registerLynxLifecycleCallback(new C1538050q1A() { // from class: X.1Eim
                    {
                        super(null);
                    }

                    @Override // X.C1538050q1A
                    public final void LJIIL(LynxView lynxView, LynxError lynxError) {
                        Integer numValueOf;
                        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                        ICJExternalLynxCardCallback iCJExternalLynxCardCallback2 = iCJExternalLynxCardCallback;
                        if (iCJExternalLynxCardCallback2 != null) {
                            String msg = null;
                            if (lynxError != null) {
                                numValueOf = Integer.valueOf(lynxError.getErrorCode());
                                msg = lynxError.getMsg();
                            } else {
                                numValueOf = null;
                            }
                            iCJExternalLynxCardCallback2.onReceivedLynxError(lynxView, new CJLynxError(numValueOf, msg));
                        }
                    }
                });
                return new ICJExternalLynxCardAdapter() { // from class: X.1E72
                    @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
                    public final View getHybridView() {
                        return hybridCardLIZIZ;
                    }

                    @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
                    public final String containerId() {
                        return hybridCardLIZIZ.containerId();
                    }

                    @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
                    public final void release() {
                        hybridCardLIZIZ.release();
                    }

                    @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
                    public final boolean isInit() {
                        return iLiveOuterServiceLLLLLLIL.LLF().LIZLLL();
                    }

                    @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
                    public final void updateGlobalProps(Map<String, ? extends Object> map) {
                        hybridCardLIZIZ.updateGlobalProps(map);
                    }

                    @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
                    public final void checkLiveAvailableAndInstall(final ICJExternalLivePluginCallback callback) {
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        iLiveOuterServiceLLLLLLIL.LLIILZL();
                        C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.1E74
                            @Override // X.InterfaceC2270331Dmu
                            public final void onSuccess() {
                                callback.onSuccess();
                            }

                            @Override // X.InterfaceC2270331Dmu
                            public final void onFail(int i) {
                                callback.onFail(i);
                            }
                        }, null);
                    }

                    @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
                    public final void load(String str, Map<String, ? extends Object> map) {
                        hybridCardLIZIZ.load(str, map);
                    }

                    @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
                    public final void loadSchema(Uri schema, Map<String, ? extends Object> map) {
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        hybridCardLIZIZ.loadSchema(schema, map);
                    }

                    @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter
                    public final <T> void sendJsEvent(String name, T data) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(data, "data");
                        hybridCardLIZIZ.sendJsEvent(name, data);
                    }
                };
            }
        });
        companion.getInstance().setExternalEventCenterAdapter(new ICJExternalEventCenterAdapter() { // from class: X.0g1q
            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalEventCenterAdapter
            public final void unregisterJsEventSubscriber(String eventName, Object obj) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (obj instanceof JsEventSubscriber) {
                    EventCenter.unregisterJsEventSubscriber(eventName, (JsEventSubscriber) obj);
                }
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalEventCenterAdapter
            public final Object registerJsEventSubscriber(String eventName, final ICJExternalEventCenterCallback callback) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(callback, "callback");
                JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: X.0esj
                    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                        Map<String, ? extends Object> map;
                        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                        ICJExternalEventCenterCallback iCJExternalEventCenterCallback = callback;
                        String eventName2 = jsEvent.getEventName();
                        XReadableMap params = jsEvent.getParams();
                        if (params != null) {
                            map = params.toMap();
                        } else {
                            map = null;
                        }
                        iCJExternalEventCenterCallback.onReceiveEvent(eventName2, map);
                    }
                };
                EventCenter.registerJsEventSubscriber(eventName, jsEventSubscriber);
                return jsEventSubscriber;
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalEventCenterAdapter
            public final void enqueueEvent(String eventName, long j, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                EventCenter.enqueueEvent(new Event(eventName, j, new DefaultXReadableMapImpl(jSONObject)));
            }

            @Override // com.android.ttcjpaysdk.base.adapter.ICJExternalEventCenterAdapter
            public final void registerSubscriber(String containerId, long j, String eventName, final ICJExternalEventCenterCallback callback) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(callback, "callback");
                EventCenter.registerSubscriber(new Subscriber(containerId, j, new XBridgeMethod.JsEventDelegate() { // from class: X.0g1p
                    @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
                    public final void sendJsEvent(String eventName2, XReadableMap xReadableMap) {
                        Map<String, ? extends Object> map;
                        Intrinsics.checkNotNullParameter(eventName2, "eventName");
                        ICJExternalEventCenterCallback iCJExternalEventCenterCallback = callback;
                        if (xReadableMap != null) {
                            map = xReadableMap.toMap();
                        } else {
                            map = null;
                        }
                        iCJExternalEventCenterCallback.onReceiveEvent(eventName2, map);
                    }
                }, null), eventName);
            }
        });
        try {
            companion.getInstance().setNetworkInterceptor(new TTTokenInterceptor());
            TTCJPayUtils companion3 = companion.getInstance();
            CJAwemeDeviceInterceptorHostConfig cJAwemeDeviceInterceptorHostConfig = CJAwemeDeviceInterceptorHostConfig.LIZ;
            companion3.setNetworkInterceptor(new C813940Vpd());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.ini.cjs2", "incjsdk", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        TTCJPayUtils.Companion companion4 = TTCJPayUtils.Companion;
        TTCJPayUtils companion5 = companion4.getInstance();
        HashMap map = new HashMap();
        map.put("channel", AppContextManager.INSTANCE.getChannel());
        map.put("iid", DeviceRegisterManager.getInstallId());
        companion5.setRiskInfoParams(map);
        companion4.getInstance().setPhoneCarrierService(new ITTCJPayPhoneCarrierService() { // from class: X.1HEq
            @Override // com.android.ttcjpaysdk.ttcjpayapi.ITTCJPayPhoneCarrierService
            public final String getCurrentPhoneCarrier() {
                C02YY c02yyCarrierService;
                IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                if (iAccountServiceLIZLLL != null && (c02yyCarrierService = iAccountServiceLIZLLL.carrierService()) != null) {
                    return ((TelecomCarrierService) c02yyCarrierService).LIZIZ();
                }
                return null;
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.ITTCJPayPhoneCarrierService
            public final void getAuthToken(final OnTTCJPayAuthTokenResult callback) {
                C02YY c02yyCarrierService;
                Intrinsics.checkNotNullParameter(callback, "callback");
                IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                if (iAccountServiceLIZLLL != null && (c02yyCarrierService = iAccountServiceLIZLLL.carrierService()) != null) {
                    ((TelecomCarrierService) c02yyCarrierService).LIZ(new InterfaceC2358611HEi() { // from class: X.1HEr
                        @Override // X.InterfaceC2358611HEi
                        public final void onResult(String str, String str2, String str3, String str4, String str5) {
                            callback.onResult(str, str2, str3, str4, str5);
                        }
                    });
                }
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.ITTCJPayPhoneCarrierService
            public final void getMaskedPhoneInfo(final OnTTCJPayMaskedPhoneResult callback) {
                C02YY c02yyCarrierService;
                Intrinsics.checkNotNullParameter(callback, "callback");
                IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
                if (iAccountServiceLIZLLL != null && (c02yyCarrierService = iAccountServiceLIZLLL.carrierService()) != null) {
                    ((TelecomCarrierService) c02yyCarrierService).LIZJ(new InterfaceC2358681HEp() { // from class: X.1HEv
                        @Override // X.InterfaceC2358681HEp
                        public final void onResult(String str, String str2, String str3) {
                            callback.onResult(str, str2, str3);
                        }
                    });
                }
            }
        });
        companion4.getInstance().setHostLoginService(new ICJHostLoginService() { // from class: X.0Vby
            @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJHostLoginService
            public final void openLoginPage(Activity activity, Bundle params, final ICJHostLoginCallback iCJHostLoginCallback) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(params, "params");
                String string = params.getString("enterFrom", "");
                String string2 = params.getString("enterMethod", "");
                if (!StringUtilsKt.isNonNullOrEmpty(string2)) {
                    string2 = null;
                }
                if (string2 == null) {
                    string2 = "outer_pay";
                }
                String string3 = params.getString("loginDesc", "");
                boolean zEquals = TextUtils.equals(string, "outer_pay");
                CJHelper.LIZJ().i("CJSDKInitController", "CJPAY login");
                Bundle bundle = new Bundle();
                bundle.putBoolean("only_login", true);
                Intrinsics.checkNotNull(string3);
                if (string3.length() > 0) {
                    bundle.putString("loginDesc", string3);
                }
                bundle.putBoolean("show_half_page", zEquals);
                AccountProxyService.showLogin(activity, string, string2, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0KrZ
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        User curUser;
                        String str;
                        List<String> urlList;
                        ICJHostLoginCallback iCJHostLoginCallback2 = iCJHostLoginCallback;
                        if (iCJHostLoginCallback2 != null) {
                            Bundle bundle2 = new Bundle();
                            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                            if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
                                bundle2.putString("nickname", curUser.getNickname());
                                bundle2.putString("bindPhone", curUser.getBindPhone());
                                UrlModel avatarThumb = curUser.getAvatarThumb();
                                if (avatarThumb == null || (urlList = avatarThumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                                    str = "";
                                }
                                bundle2.putString("avatar", str);
                            }
                            iCJHostLoginCallback2.onLoginSuccess(bundle2);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle2) {
                        ICJHostLoginCallback iCJHostLoginCallback2 = iCJHostLoginCallback;
                        if (iCJHostLoginCallback2 != null) {
                            iCJHostLoginCallback2.onLoginCanceled(bundle2);
                        }
                    }
                });
            }
        });
        companion4.getInstance().setHostJSBMethodsInterface(new TTCJPayHostJSBMethodsInterface() { // from class: X.0qEy
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayHostJSBMethodsInterface
            public final HashMap<String, ICJPayJSBMethod> getJSBMethods(final Context context, final WebView webView, final String url) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url, "url");
                HashMap<String, ICJPayJSBMethod> map2 = new HashMap<>();
                IESJsBridge iESJsBridgeCreate = IESJsBridge.create(webView);
                iESJsBridgeCreate.setJsBridge("javascript:Native2JSBridge");
                iESJsBridgeCreate.setHandleMessageMethod("_handleMessageFromApp");
                for (final Map.Entry<String, Object> entry : PoiServiceImpl.LLJJJJLIIL().LLILL(iESJsBridgeCreate).entrySet()) {
                    map2.put(entry.getKey(), new ICJPayJSBMethod() { // from class: X.0qEw
                        @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayJSBMethod
                        public final void invoke(String callbackId, JSONObject jsonParams) throws JSONException {
                            Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                            Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
                            JsMsg jsMsg = new JsMsg();
                            jsMsg.callback_id = callbackId;
                            jsMsg.params = jsonParams;
                            if (entry.getValue() instanceof BaseCommonJavaMethod) {
                                Object value = entry.getValue();
                                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod");
                                BaseCommonJavaMethod baseCommonJavaMethod = (BaseCommonJavaMethod) value;
                                baseCommonJavaMethod.attach(new WeakReference<>(context));
                                baseCommonJavaMethod.call(jsMsg, new JSONObject());
                            }
                        }
                    });
                }
                IOpenplatformService iOpenplatformServiceLJJIII = OpenPlatformServiceImpl.LJJIII();
                Intrinsics.checkNotNull(iESJsBridgeCreate);
                Map<String, BaseCommonJavaMethod> mapLJIJJ = iOpenplatformServiceLJJIII.LJIJJ(iESJsBridgeCreate);
                Intrinsics.checkNotNull(mapLJIJJ, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod>");
                for (final Map.Entry<String, BaseCommonJavaMethod> entry2 : mapLJIJJ.entrySet()) {
                    map2.put(entry2.getKey(), new ICJPayJSBMethod() { // from class: X.0qEt
                        @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayJSBMethod
                        public final void invoke(String callbackId, JSONObject jsonParams) throws JSONException {
                            boolean zLIZLLL;
                            Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                            Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
                            JsMsg jsMsg = new JsMsg();
                            jsMsg.callback_id = callbackId;
                            jsMsg.params = jsonParams;
                            BaseCommonJavaMethod value = entry2.getValue();
                            C1546420qEf c1546420qEf = new C1546420qEf();
                            WebView webView2 = webView;
                            String str = url;
                            Lazy<MonitorSessionManager> lazy = MonitorSessionManager.LJII;
                            MonitorSessionManager monitorSessionManagerLIZ = C1512960pMh.LIZ();
                            if (webView2.getParent() == null) {
                                zLIZLLL = false;
                            } else {
                                zLIZLLL = monitorSessionManagerLIZ.LIZLLL(str);
                            }
                            final C1555040qSZ c1555040qSZLIZ = monitorSessionManagerLIZ.LIZ(zLIZLLL);
                            c1546420qEf.LIZIZ(C1555040qSZ.class, new InterfaceC1546430qEg<C1555040qSZ>() { // from class: X.0qEm
                                @Override // X.InterfaceC1546430qEg
                                public final void release() {
                                }

                                @Override // X.InterfaceC1546430qEg
                                public final C1555040qSZ provideInstance() {
                                    return c1555040qSZLIZ;
                                }
                            });
                            value.attach(c1546420qEf);
                            value.attach(new WeakReference<>(context));
                            value.call(jsMsg, new JSONObject());
                        }
                    });
                }
                HashMap<String, BaseCommonJavaMethod> cJPayHostJsbMethod = CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).getCJPayHostJsbMethod((Activity) context, webView, iESJsBridgeCreate);
                if (cJPayHostJsbMethod != null) {
                    for (final Map.Entry<String, BaseCommonJavaMethod> entry3 : cJPayHostJsbMethod.entrySet()) {
                        map2.put(entry3.getKey(), new ICJPayJSBMethod() { // from class: X.0qEx
                            @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayJSBMethod
                            public final void invoke(String callbackId, JSONObject jsonParams) throws JSONException {
                                Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                                Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
                                JsMsg jsMsg = new JsMsg();
                                jsMsg.callback_id = callbackId;
                                jsMsg.params = jsonParams;
                                if (entry3.getValue() != null) {
                                    BaseCommonJavaMethod value = entry3.getValue();
                                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod");
                                    BaseCommonJavaMethod baseCommonJavaMethod = value;
                                    baseCommonJavaMethod.attach(new WeakReference<>(context));
                                    baseCommonJavaMethod.call(jsMsg, new JSONObject());
                                }
                            }
                        });
                    }
                }
                return map2;
            }
        });
        ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Init task which from ");
        sb3.append(from);
        sb3.append(" is end, cost ");
        sb3.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        aLogServiceLIZJ3.i("CJSDKInitController", StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016f A[Catch: Exception -> 0x021f, TryCatch #0 {Exception -> 0x021f, blocks: (B:38:0x014e, B:40:0x016f, B:41:0x0181, B:43:0x0189, B:45:0x018d, B:47:0x01e9, B:48:0x01f8), top: B:53:0x014e }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f8 A[Catch: Exception -> 0x021f, TRY_LEAVE, TryCatch #0 {Exception -> 0x021f, blocks: (B:38:0x014e, B:40:0x016f, B:41:0x0181, B:43:0x0189, B:45:0x018d, B:47:0x01e9, B:48:0x01f8), top: B:53:0x014e }] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.11Jp] */
    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final android.content.Intent r15) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl.LJ(android.content.Intent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005f  */
    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.content.Context r5, com.bytedance.ttcjpaysdk.code.skm.api.bean.CodeVerifyData r6) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "codeVerifyData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r2 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleCodeScanResult codeVerifyData:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CJApiServiceImpl"
            r2.i(r0, r1)
            com.bytedance.ttcjpaysdk.code.skm.api.CJSkm r0 = com.bytedance.ttcjpaysdk.code.skm.api.CJSkm.INSTANCE
            r0.getClass()
            java.lang.String r2 = r6.getCodeUrl()
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = "https://qr.douyinpay.com/.*"
            r1.<init>(r0)
            boolean r0 = r1.matches(r2)
            r3 = 0
            if (r0 == 0) goto L5f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "verifyCodeSync: codeVerifyData="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ttcjpaysdk.code.skm.api.CJSkm.LIZJ(r0)
            boolean r0 = com.bytedance.ttcjpaysdk.code.skm.api.CJSkm.LIZIZ()
            if (r0 == 0) goto L5f
            com.bytedance.ttcjpaysdk.code.skm.api.CJSkmService r0 = com.bytedance.ttcjpaysdk.code.skm.api.CJSkm.LIZ()
            boolean r0 = r0.verifyCodeSync(r5, r6)
        L5b:
            r2 = 1
            if (r0 == 0) goto L61
            return r2
        L5f:
            r0 = 0
            goto L5b
        L61:
            com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$Companion r0 = com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils.Companion
            com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils r1 = r0.getInstance()
            java.lang.String r0 = r6.getCodeUrl()
            boolean r0 = r1.handleCodeScanResult(r5, r0)
            if (r0 == 0) goto L72
            return r2
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl.LIZIZ(android.content.Context, com.bytedance.ttcjpaysdk.code.skm.api.bean.CodeVerifyData):boolean");
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final void LIZJ(String triggerFrom, CJCallback<PluginState> callback, String str) {
        Intrinsics.checkNotNullParameter(triggerFrom, "triggerFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CJHostEnvController.LIZ.LIZLLL(triggerFrom, callback, str);
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final boolean shouldOverrideUrlLoading(WebView webView, String str, Function0<Unit> function0) {
        return new CJPayOverrideUrlLoading().LIZLLL(webView, str, function0);
    }

    @Override // com.ss.android.ugc.aweme.api.ICJApiService
    public final void receiveQrCodeScanImg(Bitmap bitmap, List<? extends PointF> list, JSONObject extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        CJSkm.INSTANCE.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receiveQrCodeScanImg: scanImg=");
        sb.append(bitmap);
        sb.append(", coordinates=");
        sb.append(list);
        CJSkm.LIZJ(StringBuilderCache.release(sb));
        if (CJSkm.LIZIZ()) {
            CJSkm.LIZ().receiveQrCodeScanImg(bitmap, list, extras);
        }
    }
}
