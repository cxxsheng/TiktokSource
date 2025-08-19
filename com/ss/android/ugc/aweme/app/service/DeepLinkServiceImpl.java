package com.ss.android.ugc.aweme.app.service;

import X.AbstractC1270940j4L;
import X.C01G9;
import X.C025L;
import X.C1236000i9z;
import X.C1255410ifI;
import X.C1255420ifJ;
import X.C1256760ihT;
import X.C1256770ihU;
import X.C1270350j3O;
import X.C1270370j3Q;
import X.C1270410j3U;
import X.C1270480j3b;
import X.C1271430j58;
import X.C1271690j5Y;
import X.C1278980jHJ;
import X.C1279480jI7;
import X.C348101Gq;
import X.C8207032k;
import X.InterfaceC1252720iax;
import X.InterfaceC1255480ifP;
import X.InterfaceC1270330j3M;
import X.InterfaceC1271790j5i;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.client.ClientDataSource;
import com.bytedance.dataplatform.client.ClientGroup;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.router.ExperimentConfig;
import com.bytedance.router.IEventAbility;
import com.bytedance.router.ILogAbility;
import com.bytedance.router.RouteManager;
import com.bytedance.router.interceptor.IBizRouteInterceptorProvider;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALogHelper;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.AppLinkHandler;
import com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.app.experiment.DeeplinkFeedRequestOptimExperiment;
import com.ss.android.ugc.aweme.app.experiment.FeedRequestCacheOptimExperiment;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventInterceptor;
import com.ss.android.ugc.aweme.app.tea.launch_log.SchemaEventReport$ChengFeng;
import com.ss.android.ugc.aweme.app.valuablelaunch.ValuableLaunchUploader;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.deeplink.IDeepLinkService;
import com.ss.android.ugc.aweme.deeplink.UGLibraQueryParamHandler;
import com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyManager;
import com.ss.android.ugc.aweme.deeplink.ab.material.MaterialAbAbility;
import com.ss.android.ugc.aweme.deeplink.replace.TransDeeplinkActivityReplaceTask;
import com.ss.android.ugc.aweme.deeplink.replace.TransDeeplinkHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.smartrouter.SmartRouterAddInterceptorOptExp;
import com.ss.android.ugc.aweme.smartrouter.SmartRouterInterceptorArchRefactorExp;
import com.ss.android.ugc.aweme.zlink.ZlinkUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class DeepLinkServiceImpl implements IDeepLinkService {
    public static C1255420ifJ LIZJ;
    public static final Object LIZLLL = new Object();
    public DeepLinkImpl LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static DeepLinkServiceImpl LIZIZ() {
        return new DeepLinkServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void deeplinkCommonPreload() {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Interceptor createUGLibraQueryNetworkPartner() {
        return UGLibraQueryParamHandler.a;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final InterfaceC1252720iax getDeeplinkBizLaunchModeInfoGetter() {
        return new InterfaceC1252720iax() { // from class: X.0fta
            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
                return null;
            }

            @Override // X.InterfaceC1252720iax
            public final String getName() {
                return "DeeplinkBizLaunchModeInfoGetter";
            }

            public static C1148920ftX LJ(Uri uri, String str) {
                String host;
                String host2;
                if (uri != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                if (Intrinsics.areEqual(host, "m.douyin.com")) {
                    return new C1148920ftX("link_direct_seo");
                }
                if (uri != null && (host2 = uri.getHost()) != null && StringsKt__StringsKt.contains$default((CharSequence) host2, (CharSequence) "m.douyin.com", false, 2, (Object) null)) {
                    return new C1148920ftX("link_direct_serp");
                }
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "iesdouyin.com", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "v.douyin.com", false, 2, (Object) null)) {
                    return new C1148920ftX("default_applink");
                }
                return new C1148920ftX("link_direct_share");
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
            
                if (r1.equals("shortcut") == false) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
            
                if (r1.equals("shortcuts") == false) goto L23;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static X.C1148920ftX LJFF(X.C1251120iYN r5, android.net.Uri r6, android.app.Activity r7) {
                /*
                    java.lang.String r0 = "origin_activity_intent"
                    java.lang.Object r4 = r5.LIZJ(r0)
                    boolean r0 = r4 instanceof android.content.Intent
                    r3 = 0
                    if (r0 == 0) goto Lf
                    android.content.Intent r4 = (android.content.Intent) r4
                    if (r4 != 0) goto L13
                Lf:
                    android.content.Intent r4 = r7.getIntent()
                L13:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                    java.lang.String r1 = ""
                    java.lang.String r0 = "gd_label"
                    if (r6 == 0) goto L22
                    java.lang.String r5 = X.C1148960ftb.LIZ(r6, r0)
                    if (r5 != 0) goto L29
                L22:
                    java.lang.String r5 = r4.getStringExtra(r0)
                    if (r5 != 0) goto L29
                    r5 = r1
                L29:
                    java.lang.String r2 = "launch_mode"
                    if (r6 == 0) goto Lb3
                    java.lang.String r0 = X.C1148960ftb.LIZ(r6, r2)
                    if (r0 == 0) goto Lb3
                    r1 = r0
                L34:
                    int r0 = r1.length()
                    r4 = 0
                    if (r0 <= 0) goto L7a
                    int r0 = r1.hashCode()
                    switch(r0) {
                        case -2027574035: goto L71;
                        case -788047292: goto L61;
                        case -342500282: goto L58;
                        case 103890628: goto L48;
                        default: goto L42;
                    }
                L42:
                    X.0ftX r3 = new X.0ftX
                    r3.<init>(r1)
                L47:
                    return r3
                L48:
                    java.lang.String r0 = "micro"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L42
                    X.0ftX r3 = new X.0ftX
                    java.lang.String r0 = "desktop_micro"
                    r3.<init>(r0)
                    return r3
                L58:
                    java.lang.String r0 = "shortcut"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto Lbc
                    goto L42
                L61:
                    java.lang.String r0 = "widget"
                    boolean r0 = r1.equals(r0)
                    if (r0 == 0) goto L42
                    X.0ftX r3 = new X.0ftX
                    java.lang.String r0 = "desktop_widget"
                    r3.<init>(r0)
                    return r3
                L71:
                    java.lang.String r0 = "shortcuts"
                    boolean r0 = r1.equals(r0)
                    if (r0 != 0) goto Lbc
                    goto L42
                L7a:
                    java.lang.String r0 = "click_schema_lhft_"
                    r2 = 2
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r5, r0, r4, r2, r3)
                    if (r0 == 0) goto L97
                    java.lang.String r1 = java.lang.String.valueOf(r6)
                    java.lang.String r0 = "host=m.douyin.com"
                    boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r2, r3)
                    if (r0 == 0) goto Lc4
                    X.0ftX r3 = new X.0ftX
                    java.lang.String r0 = "link_direct_serp"
                    r3.<init>(r0)
                    return r3
                L97:
                    java.lang.String r1 = "click_wap"
                    boolean r0 = kotlin.text.StringsKt.contains$default(r5, r1, r4, r2, r3)
                    if (r0 == 0) goto La5
                    X.0ftX r3 = new X.0ftX
                    r3.<init>(r1)
                    return r3
                La5:
                    int r0 = r5.length()
                    if (r0 <= 0) goto L47
                    X.0ftX r3 = new X.0ftX
                    java.lang.String r0 = "default_deeplink"
                    r3.<init>(r0)
                    return r3
                Lb3:
                    java.lang.String r0 = r4.getStringExtra(r2)
                    if (r0 == 0) goto L34
                    r1 = r0
                    goto L34
                Lbc:
                    X.0ftX r3 = new X.0ftX
                    java.lang.String r0 = "desktop_shortcut"
                    r3.<init>(r0)
                    return r3
                Lc4:
                    X.0ftX r3 = new X.0ftX
                    java.lang.String r0 = "fdslh"
                    r3.<init>(r0)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1148950fta.LJFF(X.0iYN, android.net.Uri, android.app.Activity):X.0ftX");
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZ(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                String str;
                String strLIZ;
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                Uri data = Uri.parse(launchInfo.LJ);
                if (data == null) {
                    data = launchedActivity.getIntent().getData();
                }
                String str2 = "";
                Uri uri = null;
                if (Intrinsics.areEqual(launchedActivity.getClass().getName(), AppLinkHandler.class.getName())) {
                    if (data != null && (strLIZ = C1148960ftb.LIZ(data, "origin_short_url")) != null) {
                        str2 = strLIZ;
                    }
                    try {
                        uri = Uri.parse(str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.lau14.dee16", "gcol3orext2laumod1ifac", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    return LJ(uri, str2);
                }
                Object objLIZJ = launchInfo.LIZJ("origin_launched_activity");
                if ((objLIZJ instanceof String) && (str = (String) objLIZJ) != null) {
                    str2 = str;
                }
                if (!DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(str2)) {
                    String name = launchedActivity.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(name)) {
                        return null;
                    }
                }
                if (launchInfo.LJFF()) {
                    return new C1148920ftX("push");
                }
                return LJFF(launchInfo, data, launchedActivity);
            }

            @Override // X.InterfaceC1252720iax
            public final C1148920ftX LIZLLL(Activity launchedActivity, C1251120iYN launchInfo, List launchComponentList) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(launchComponentList, "launchComponentList");
                Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
                Intrinsics.checkNotNullParameter(launchedActivity, "launchedActivity");
                String name = launchedActivity.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Uri uri = null;
                if (!DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(name)) {
                    return null;
                }
                Uri data = Uri.parse(launchInfo.LJ);
                if (data == null) {
                    data = launchedActivity.getIntent().getData();
                }
                Intent intent = launchedActivity.getIntent();
                if (intent != null && intent.getBooleanExtra("is_zlink", false)) {
                    C1148920ftX c1148920ftXLJFF = LJFF(launchInfo, data, launchedActivity);
                    if (c1148920ftXLJFF == null) {
                        return new C1148920ftX("default_deeplink");
                    }
                    return c1148920ftXLJFF;
                }
                if (data != null && (strLIZ = C1148960ftb.LIZ(data, "origin_short_url")) != null) {
                    try {
                        uri = Uri.parse(strLIZ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.lau14.dee16", "ghotinnlaumod1ifac", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    return LJ(uri, strLIZ);
                }
                if (launchInfo.LJFF()) {
                    return new C1148920ftX("push");
                }
                return LJFF(launchInfo, data, launchedActivity);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final String getLastDeeplinkSchema() {
        return DeepLinkImpl.fromOuterSchema;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final IEventAbility getSmartRouterEventAbility() {
        return new IEventAbility() { // from class: X.0fhA
            @Override // com.bytedance.router.IEventAbility
            public final void report(String str, JSONObject jSONObject) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.utils.SmartRouterEventAbility", "com.ss.android.ugc.aweme.utils.SmartRouterEventAbility", "report", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final ILogAbility getSmartRouterLogAbility() {
        return new ILogAbility() { // from class: X.0g4S
            public static final C1155670g4Q LIZIZ;

            static {
                C1155670g4Q c1155670g4Q = new C1155670g4Q();
                c1155670g4Q.LIZIZ("smartrouter", "smartrouter");
                LIZIZ = c1155670g4Q;
            }

            @Override // com.bytedance.router.ILogAbility
            public final void printException(Exception exc) {
                if (exc == null) {
                    return;
                }
                Gson gson = C1155680g4R.LIZ;
                String message = exc.getMessage();
                if (message == null) {
                    message = "";
                }
                String strLIZIZ = C1155680g4R.LIZIZ(message, null, LIZIZ);
                LuckyDogALogHelper.LJI.getClass();
                LuckyDogALogHelper.LIZ(6, "UGLog_smartrouter", strLIZIZ, exc);
                CrashlyticsWrapper.logException(exc);
            }

            @Override // com.bytedance.router.ILogAbility
            public final void d(String tag, String message, Map<String, ? extends Object> map) {
                String string;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                Gson gson = C1155680g4R.LIZ;
                String strLIZIZ = C1155680g4R.LIZIZ(message, map, LIZIZ);
                LuckyDogALogHelper.LJI.getClass();
                LuckyDogALogHelper.LIZ(3, "UGLog_smartrouter", strLIZIZ, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(message);
                if (map == null || (string = map.toString()) == null) {
                    string = "";
                }
                sb.append(string);
                CrashlyticsWrapper.log(4, "UGLog_smartrouter", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.router.ILogAbility
            public final void e(String tag, String message, Map<String, ? extends Object> map) {
                String string;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                Gson gson = C1155680g4R.LIZ;
                C1155680g4R.LIZ("UGLog_smartrouter", message, map, LIZIZ, 16);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(message);
                if (map == null || (string = map.toString()) == null) {
                    string = "";
                }
                sb.append(string);
                CrashlyticsWrapper.log(6, "UGLog_smartrouter", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.router.ILogAbility
            public final void i(String tag, String message, Map<String, ? extends Object> map) {
                String string;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                Gson gson = C1155680g4R.LIZ;
                C1155680g4R.LIZJ("UGLog_smartrouter", message, map, LIZIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(message);
                if (map == null || (string = map.toString()) == null) {
                    string = "";
                }
                sb.append(string);
                CrashlyticsWrapper.log(4, "UGLog_smartrouter", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.router.ILogAbility
            public final void w(String tag, String message, Map<String, ? extends Object> map) {
                String string;
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(message, "message");
                Gson gson = C1155680g4R.LIZ;
                String strLIZIZ = C1155680g4R.LIZIZ(message, map, LIZIZ);
                LuckyDogALogHelper.LJI.getClass();
                LuckyDogALogHelper.LIZ(5, "UGLog_smartrouter", strLIZIZ, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(message);
                if (map == null || (string = map.toString()) == null) {
                    string = "";
                }
                sb.append(string);
                CrashlyticsWrapper.log(5, "UGLog_smartrouter", StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void initValuableLaunchMonitor() {
        ValuableLaunchUploader.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final boolean isJumped() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void setLoaded() {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Object getBackToFeedReportListener() {
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final InterfaceC1271790j5i getLowUserPopInterceptor() {
        return new InterfaceC1271790j5i() { // from class: X.0j5g
            @Override // X.InterfaceC1271790j5i
            public final String getId() {
                return "LOW_USER_INTERCEPTOR";
            }

            @Override // X.InterfaceC1271790j5i
            public final void LIZJ(C112J context, Trigger trigger) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(trigger, "trigger");
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x011f  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x0164  */
            @Override // X.InterfaceC1271790j5i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZLLL(X.C112J r14, java.lang.String r15, com.bytedance.ies.popviewmanager.Trigger r16, X.AbstractC19823412aT r17) {
                /*
                    Method dump skipped, instructions count: 412
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1271770j5g.LIZLLL(X.112J, java.lang.String, com.bytedance.ies.popviewmanager.Trigger, X.12aT):boolean");
            }

            @Override // X.InterfaceC1271790j5i
            public final Map<String, String> LIZIZ(C112J context, String id, int i, Trigger trigger, AbstractC19823412aT condition) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Intrinsics.checkNotNullParameter(condition, "condition");
                return null;
            }

            @Override // X.InterfaceC1271790j5i
            public final boolean LIZ(C112J context, String id, int i, Trigger trigger, AbstractC19823412aT condition, C856490Xc4 interceptorHandler) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Intrinsics.checkNotNullParameter(condition, "condition");
                Intrinsics.checkNotNullParameter(interceptorHandler, "interceptorHandler");
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final JsonElement getNormalizePopupInfo() {
        MaterialAbAbility.LIZ.getClass();
        return MaterialAbAbility.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final List<String> getZlinkHostList() {
        return C8207032k.LIZIZ.getHostList();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final LegoTask provideDeeplinkActivityReplaceTask() {
        return new TransDeeplinkActivityReplaceTask();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final boolean enableFeedRequestCache() {
        Lazy lazy = FeedRequestCacheOptimExperiment.LIZ;
        return ((Boolean) FeedRequestCacheOptimExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void handleUriV2() {
        LIZLLL();
        this.LIZ.handleUriV2();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void initZlinkSdk() {
        ZlinkUtils.LIZ.getClass();
        ZlinkUtils.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Boolean isNormalizePopup() {
        MaterialAbAbility.LIZ.getClass();
        boolean z = MaterialAbAbility.LIZIZ;
        MaterialAbAbility.LIZIZ = false;
        return Boolean.valueOf(z);
    }

    public static IDeepLinkService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDeepLinkService.class, false);
        if (serviceFromMap != null) {
            return (IDeepLinkService) serviceFromMap;
        }
        return new DeepLinkServiceImpl();
    }

    public static C1255420ifJ LIZJ() {
        if (LIZJ == null) {
            synchronized (LIZLLL) {
                if (LIZJ == null) {
                    LIZJ = new C1255420ifJ();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZLLL() {
        if (this.LIZIZ.compareAndSet(false, true)) {
            this.LIZ = new DeepLinkImpl();
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final List<String> allDeeplinkActivityName() {
        TransDeeplinkHelper transDeeplinkHelper = TransDeeplinkHelper.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity", "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity"});
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Integer feedRequestMaxRequestNumber() {
        C025L.LIZ.getClass();
        return Integer.valueOf(C025L.LIZIZ().LIZIZ());
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final String getMaterialAbSchema() {
        MaterialAbAbility.LIZ.getClass();
        if (MaterialAbAbility.LJFF()) {
            MaterialAbAbility.LJII = "";
            String str = (String) MaterialAbAbility.LJII().get(MaterialAbAbility.LJI);
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final boolean isEnableHookAMS() {
        C348101Gq c348101GqLIZ = C01G9.LIZ("isHookAMSEnabled");
        if (c348101GqLIZ != null && c348101GqLIZ.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final List<IInterceptor> getSmartRouterCommonInterceptor() {
        ArrayList arrayList = new ArrayList();
        if (RouteManager.getInstance().getExpConfig().enableInterceptorArchOpt) {
            SecurityServiceImpl.LJIIIIZZ().LIZLLL();
            C1236000i9z c1236000i9z = C1236000i9z.LIZ;
            C1270370j3Q c1270370j3Q = C1236000i9z.LIZLLL;
            Intrinsics.checkNotNull(c1270370j3Q, "null cannot be cast to non-null type com.bytedance.router.interceptor.IInterceptor");
            arrayList.add(c1270370j3Q);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final List<IInterceptor> getSmartRouterCommonListenInterceptor() {
        ArrayList arrayList = new ArrayList();
        if (RouteManager.getInstance().getExpConfig().enableInterceptorArchOpt) {
            IInterceptor iInterceptorLIZLLL = RouteMonitor.LJJJJLL().LIZLLL();
            if (iInterceptorLIZLLL != null) {
                arrayList.add(iInterceptorLIZLLL);
            }
            arrayList.add(new SchemaEventInterceptor());
            SecurityServiceImpl.LJIIIIZZ().LIZLLL();
            C1236000i9z c1236000i9z = C1236000i9z.LIZ;
            arrayList.add(C1236000i9z.LJ);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final ExperimentConfig getSmartRouterExperimentConfig() {
        ExperimentConfig experimentConfig = new ExperimentConfig();
        experimentConfig.enableInterceptorArchOpt = ((Boolean) SmartRouterInterceptorArchRefactorExp.LIZ.getValue()).booleanValue();
        experimentConfig.enableAddInterceptorOpt = ((Boolean) SmartRouterAddInterceptorOptExp.LIZ.getValue()).booleanValue();
        return experimentConfig;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void preloadUGLibraQueryNetworkPartnerTask() {
        UGLibraQueryParamHandler.b = UGLibraQueryParamHandler.a.LIZ();
        long j = UGLibraQueryParamHandler.c;
        if (j <= 0) {
            j = ((Keva) UGLibraQueryParamHandler.f.getValue()).getLong("gd_label_active_timestamp", 0L);
        }
        UGLibraQueryParamHandler.c = j;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Class<?> DeepLinkHandlerActivity_class() {
        Class<?> clsLIZIZ;
        TransDeeplinkHelper transDeeplinkHelper = TransDeeplinkHelper.LIZ;
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (TransDeeplinkHelper.LJFF == null) {
            synchronized (transDeeplinkHelper) {
                if (TransDeeplinkHelper.LJFF == null) {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    ComponentName componentName = new ComponentName(applicationContext, "com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity");
                    ComponentName componentName2 = new ComponentName(applicationContext, "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity");
                    boolean zLIZJ = C1270350j3O.LIZJ(componentName, applicationContext);
                    boolean zLIZJ2 = C1270350j3O.LIZJ(componentName2, applicationContext);
                    if (zLIZJ && zLIZJ2) {
                        clsLIZIZ = TransDeeplinkHelper.LIZIZ(applicationContext);
                    } else if (!zLIZJ) {
                        if (zLIZJ2) {
                            clsLIZIZ = (Class) TransDeeplinkHelper.LIZJ.getValue();
                        } else {
                            clsLIZIZ = TransDeeplinkHelper.LIZIZ(applicationContext);
                        }
                    } else {
                        clsLIZIZ = (Class) TransDeeplinkHelper.LIZIZ.getValue();
                    }
                    TransDeeplinkHelper.LJFF = clsLIZIZ;
                }
            }
        }
        Class<?> cls = TransDeeplinkHelper.LJFF;
        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<*>");
        return cls;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Boolean canShowMaterialRetryDialogSync() {
        boolean z;
        MaterialAbAbility.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowRetryGuideDialogSync stayFallbackPage ");
        sb.append(MaterialAbAbility.LJIIIIZZ);
        sb.append(" isRetrying ");
        AtomicBoolean atomicBoolean = MaterialAbAbility.LJIIJ;
        sb.append(atomicBoolean);
        sb.append(" guideDialog ");
        sb.append(MaterialAbAbility.LJIIIZ);
        CrashlyticsWrapper.log(4, "MaterialAbAbility", StringBuilderCache.release(sb));
        if (MaterialAbAbility.LJIIIIZZ && (atomicBoolean.get() || MaterialAbAbility.LJIIIZ != null)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void feedRequestOptimExposeVid() {
        Lazy lazy = DeeplinkFeedRequestOptimExperiment.LIZ;
        Class cls = Integer.TYPE;
        String[] strArr = {"expose_deeplink_feed_request_optim_vid"};
        ClientGroup[] clientGroupArr = new ClientGroup[1];
        String str = "";
        String string = Keva.getRepo("deeplink_feed_request_optim_vid").getString("vid", "");
        Lazy lazy2 = DeeplinkFeedRequestOptimExperiment.LIZ;
        if (Intrinsics.areEqual(string, lazy2.getValue())) {
            Intrinsics.checkNotNull(string);
            str = string;
        } else if (Intrinsics.areEqual(lazy2.getValue(), "")) {
            Keva.getRepo("deeplink_feed_request_optim_vid").clear();
        }
        clientGroupArr[0] = new ClientGroup(str, 1.0d, 0);
        ExperimentManager.getExperimentValue("expose_deeplink_feed_request_optim_vid", cls, 0, false, true, new ClientDataSource("com.ss.android.ugc.aweme.app.experiment.DeeplinkFeedRequestOptimExperiment", 0.0d, "feed", strArr, clientGroupArr));
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final boolean isDeeplinkHandlerActivity(Context context) {
        return context instanceof DeepLinkHandlerActivity;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void setForceBackMainActivity(boolean z) {
        C1255410ifI.LJFF = z;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final boolean isEnableUGLinkProxy(Intent intent) {
        return UGLinkProxyManager.LIZIZ(intent);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final boolean isMaterialAbSchema(Intent intent) {
        return C1270410j3U.LIZ.isMaterialAbSchema(intent);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void reportChengfengSchema(Uri uri) {
        if (uri == null) {
            return;
        }
        SchemaEventReport$ChengFeng.LIZ(uri);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void afterDeeplinkAction(Intent intent) throws JSONException, NumberFormatException {
        LIZLLL();
        this.LIZ.afterDeeplink(intent, intent.getData());
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final boolean enableUseFeedRequestCache(String str) {
        C025L.LIZ.getClass();
        return C025L.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void getMaterialRetryGuideDialogAsync(Function1<JsonObject, Unit> function1) {
        MaterialAbAbility.LIZ.getClass();
        MaterialAbAbility.LJIIIIZZ(function1);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void initOnceDeeplink(Intent intent) {
        LIZLLL();
        this.LIZ.setLauncherIntent(intent);
        this.LIZ.setInvokeCallback(true);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final String getShortLinkShareType(String str) {
        try {
            return C1278980jHJ.LIZIZ(Uri.parse(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.se.dee4", "gsho2linshty", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.getMessage());
            return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final boolean isDeeplinkHandlerActivity(String str) {
        TransDeeplinkHelper transDeeplinkHelper = TransDeeplinkHelper.LIZ;
        if (!TextUtils.equals(str, "com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity") && !TextUtils.equals(str, "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final boolean removeBackStrategyInterceptor(InterfaceC1255480ifP interfaceC1255480ifP) {
        boolean zRemove;
        C1255410ifI c1255410ifI = LIZJ().LIZJ;
        synchronized (c1255410ifI.LIZLLL) {
            zRemove = ((ArrayList) c1255410ifI.LIZLLL).remove(interfaceC1255480ifP);
        }
        return zRemove;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void stopFinishDeeplinkActivityAfterResume(Context context) {
        if (context instanceof DeepLinkHandlerActivity) {
            C1256760ihT c1256760ihT = ((DeepLinkHandlerActivity) context).c;
            C1256770ihU c1256770ihU = c1256760ihT.LIZ;
            if (c1256770ihU != null) {
                c1256770ihU.b = true;
            } else {
                c1256760ihT.LIZIZ = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void addBackStrategyInterceptor(InterfaceC1255480ifP interfaceC1255480ifP) {
        C1255410ifI c1255410ifI = LIZJ().LIZJ;
        synchronized (c1255410ifI.LIZLLL) {
            if (((ArrayList) c1255410ifI.LIZLLL).contains(interfaceC1255480ifP)) {
                return;
            }
            ((ArrayList) c1255410ifI.LIZLLL).add(interfaceC1255480ifP);
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final List<IInterceptor> getSmartRouterBizInterceptor(String hostPath) {
        List<IInterceptor> bizInterceptorList;
        Intrinsics.checkNotNullParameter(hostPath, "hostPath");
        if (!C1270480j3b.LIZIZ) {
            synchronized (C1270480j3b.LIZ) {
                if (!C1270480j3b.LIZIZ) {
                    C1270480j3b.LIZ();
                }
            }
        }
        IBizRouteInterceptorProvider iBizRouteInterceptorProvider = (IBizRouteInterceptorProvider) ((HashMap) C1270480j3b.LIZ).get(hostPath);
        if (iBizRouteInterceptorProvider == null || (bizInterceptorList = iBizRouteInterceptorProvider.getBizInterceptorList()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return bizInterceptorList;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void tryConvertToImplicitIntent(Intent intent) {
        TransDeeplinkHelper transDeeplinkHelper = TransDeeplinkHelper.LIZ;
        Intrinsics.checkNotNullParameter(intent, "intent");
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        try {
            if (!SettingsManager.getInstance().getBooleanValue("deeplink_convert_implicit_setting", true)) {
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.ex.DeeplinkConvertImplicitSettings", "gena", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            String className = component.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            String strLIZ = TransDeeplinkHelper.LIZ(component);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getPackageName(...)");
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (Intrinsics.areEqual(strLIZ, appContextManager.getApplicationContext().getPackageName())) {
                if (TextUtils.equals(className, "com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity") || TextUtils.equals(className, "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("convertToImplicitIntent ");
                    sb.append(component);
                    CrashlyticsWrapper.log(4, "TransDeeplinkHelper", StringBuilderCache.release(sb));
                    intent.setComponent(null);
                    intent.setPackage(TransDeeplinkHelper.LIZ(component));
                    Uri data = intent.getData();
                    if (data != null) {
                        Uri.Builder builderBuildUpon = data.buildUpon();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("snssdk");
                        sb2.append(appContextManager.getAppId());
                        intent.setData(builderBuildUpon.scheme(StringBuilderCache.release(sb2)).build());
                    }
                    intent.setAction("android.intent.action.VIEW");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void execDeeplinkWithOnCreateTask(Activity activity, Intent intent) throws JSONException, NumberFormatException {
        LIZLLL();
        initOnceDeeplink(intent);
        this.LIZ.deeplink(activity, intent, DeepLinkEnv$FromScene.DEEPLINK_CUT_OPTIMIZE, false);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void deeplink(Activity activity, Intent intent, DeepLinkEnv$FromScene deepLinkEnv$FromScene) throws JSONException, NumberFormatException {
        LIZLLL();
        if (deepLinkEnv$FromScene != DeepLinkEnv$FromScene.APP_LINK && deepLinkEnv$FromScene != DeepLinkEnv$FromScene.Z_LINK) {
            this.LIZ.deeplink(activity, intent, deepLinkEnv$FromScene, true);
        } else {
            this.LIZ.setInvokeCallback(true);
            this.LIZ.deeplink(activity, intent, deepLinkEnv$FromScene, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void jumpMarketByZLink(Context context, String str, final InterfaceC1270330j3M interfaceC1270330j3M) {
        if (context != null && str != null && interfaceC1270330j3M != null) {
            ZlinkApi zlinkApi = ZlinkApi.INSTANCE;
            if (!zlinkApi.isInited()) {
                ZlinkUtils.LIZ.getClass();
                ZlinkUtils.LIZIZ();
            }
            zlinkApi.tryOpenMarket(context, str, new OpenMarketCallback() { // from class: X.0j3L
                @Override // com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback
                public final void openMarketFail(String str2) {
                    interfaceC1270330j3M.openMarketFail(str2);
                }

                @Override // com.bytedance.ug.sdk.deeplink.market.OpenMarketCallback
                public final void startActivity(Context context2, Intent intent) {
                    interfaceC1270330j3M.startActivity(context2, intent);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Intent buildIntentByDetailCommand(Context context, String str, boolean z) {
        try {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            String path = uri.getPath();
            C1271690j5Y c1271690j5Y = new C1271690j5Y();
            if (host == null || path == null || !c1271690j5Y.match(host, path)) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(c1271690j5Y, context, uri, host, path, "", z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.se.dee4", "buint2bdetcom5", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Intent buildIntentByPushDetailCommand(Context context, String str, boolean z) {
        try {
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            String path = uri.getPath();
            C1271430j58 c1271430j58 = new C1271430j58();
            if (host == null || path == null || !c1271430j58.match(host, path)) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent(c1271430j58, context, uri, host, path, "", z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.se.dee4", "buint2bpusdetcom5", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Pair<Intent, Boolean> buildIntentFromCommandV2(Context context, Intent intent, DeepLinkEnv$FromScene deepLinkEnv$FromScene, boolean z) {
        LIZLLL();
        return this.LIZ.buildIntentWithCommandV2(context, intent, deepLinkEnv$FromScene, z);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final void deeplink(Activity activity, Intent intent, DeepLinkEnv$FromScene deepLinkEnv$FromScene, IDeepLinkService.OpenResult openResult) throws JSONException, NumberFormatException {
        LIZLLL();
        deeplink(activity, intent, deepLinkEnv$FromScene);
        openResult.onResult(!this.LIZ.mNoMatched);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final String matchCommandV2(Context context, Intent intent, Uri uri, List<String> list) {
        LIZLLL();
        return this.LIZ.matchCommandV2(context, intent, uri, list);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IDeepLinkService
    public final Intent getChallengeDetailIntent(Activity activity, Uri uri, String str, String str2, String str3, boolean z) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent((AbstractC1270940j4L) new C1279480jI7(), activity, uri, str, str2, str3, z);
    }
}
