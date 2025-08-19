package com.ss.android.ugc.aweme.deeplink.route;

import X.C1117860f5R;
import X.C1118480f6R;
import X.C1118510f6U;
import X.C1118740f6r;
import X.C1119160f7X;
import X.C1181130gjU;
import X.C776920USx;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetRefactorToUGExperiment;
import com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS115S1300000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public final class SearchWidgetDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1118740f6r Companion = new Object() { // from class: X.0f6r
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsKt.mapOf(TuplesKt.to("search", "com.ss.android.ugc.aweme.search.activity.SearchResultActivity"), TuplesKt.to("homepage", "com.ss.android.ugc.aweme.main.MainActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "homepage";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        return super.parseParamsFromUri(uri);
    }

    public final boolean needLogin(String str) {
        if (!Intrinsics.areEqual(str, "notification") && !Intrinsics.areEqual(str, "openRecord")) {
            return false;
        }
        return true;
    }

    private final Intent getHomepageIntent(Context context) {
        Uri.Builder builderBuildUpon = Uri.parse("aweme://main").buildUpon();
        if (context != null) {
            ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return iSearchServiceLIZ.LLLIIIL(context, uriBuild);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.net.Uri getSearchUri(java.lang.String r6) {
        /*
            r5 = this;
            if (r6 == 0) goto La
            int r0 = r6.length()     // Catch: java.lang.Exception -> L21
            if (r0 == 0) goto La
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            if (r0 == 0) goto L1c
            java.lang.String r0 = "aweme://search"
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L21
            android.net.Uri$Builder r0 = r0.buildUpon()     // Catch: java.lang.Exception -> L21
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Exception -> L21
            return r0
        L1c:
            android.net.Uri r0 = android.net.Uri.parse(r6)     // Catch: java.lang.Exception -> L21
            return r0
        L21:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.dee.rou.sea110"
            java.lang.String r0 = "gseauri"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "search widget parse url error"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.deeplink.route.SearchWidgetDeeplinkRoute.getSearchUri(java.lang.String):android.net.Uri");
    }

    public final void startActivityByIntent(Context context, Intent intent) {
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    private final Intent getSearchIntent(Context context, String str) {
        Uri searchUri;
        if (context != null && (searchUri = getSearchUri(str)) != null) {
            return ISearchService.Companion.LIZ(ISearchService.LIZ).LLLIIIL(context, searchUri);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.Pair<java.lang.String, java.lang.Boolean> handleUrlExtra(java.lang.String r9, android.content.Context r10) {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.search.api.appwidget.ISearchWidgetService r0 = com.ss.android.ugc.aweme.search.widget.service.DySearchWidgetServiceImpl.LIZ()
            r3 = 1
            r0.setFirstClickOpenApp(r3)
            android.net.Uri r4 = android.net.Uri.parse(r9)
            java.lang.String r0 = "search_widget_extras"
            java.lang.String r2 = r4.getQueryParameter(r0)
            if (r9 != 0) goto L16
            java.lang.String r9 = ""
        L16:
            java.lang.String r1 = "search_widget"
            java.lang.String r0 = "handleWidgetClick"
            X.C513801sb.LIZ(r1, r0, r9)
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isTeenModeON()
            r7 = 0
            if (r0 == 0) goto L94
            kotlin.jvm.internal.ALambdaS856S0100000_25 r1 = new kotlin.jvm.internal.ALambdaS856S0100000_25
            r0 = 148(0x94, float:2.07E-43)
            r1.<init>(r10, r0)
            com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt.runOnMainThread(r1)
        L32:
            r6 = 0
        L33:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r5 = r0.isLogin()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "widget uri = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", user is login = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "raomengyang"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            if (r5 != 0) goto L65
            java.lang.String r0 = r4.getAuthority()
            boolean r0 = r8.needLogin(r0)
            if (r0 == 0) goto L65
            r6 = 0
        L65:
            java.lang.String r1 = r4.getAuthority()
            java.lang.String r0 = "openRecord"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L92
            com.bytedance.android.xrtc.api.proxy.IXrtcProxyService r0 = com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl.LJJIJ()
            if (r0 == 0) goto L92
            boolean r0 = r0.isInAvCall()
            if (r0 != r3) goto L92
            if (r10 == 0) goto L88
            java.lang.String r0 = "当前正在通话中，请稍后再试"
            android.widget.Toast r0 = android.widget.Toast.makeText(r10, r0, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(r0)
        L88:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            r1.<init>(r2, r0)
            return r1
        L92:
            r7 = r6
            goto L88
        L94:
            com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.businessService()
            boolean r0 = r0.isGuestMode()
            if (r0 == 0) goto La9
            kotlin.jvm.internal.ALambdaS856S0100000_25 r1 = new kotlin.jvm.internal.ALambdaS856S0100000_25
            r0 = 149(0x95, float:2.09E-43)
            r1.<init>(r10, r0)
            com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt.runOnMainThread(r1)
            goto L32
        La9:
            r6 = 1
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.deeplink.route.SearchWidgetDeeplinkRoute.handleUrlExtra(java.lang.String, android.content.Context):kotlin.Pair");
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        return super.open(context, str, bundle);
    }

    public final void goToPageForDYLite(boolean z, Context context, String str) {
        Intent intentBuildIntent = buildIntent(z, context, str);
        C1181130gjU.LIZIZ("raomengyang", "open by search widget", null);
        startActivityByIntent(context, intentBuildIntent);
    }

    public final Intent buildIntent(boolean z, Context context, String str) {
        if (z) {
            ALog.e("raomengyang", "buildIntent, getSearchIntent --->");
            Intent searchIntent = getSearchIntent(context, str);
            if (searchIntent == null) {
                return null;
            }
            return searchIntent.addFlags(268468224);
        }
        ALog.e("raomengyang", "buildIntent, getHomepageIntent --->");
        Intent homepageIntent = getHomepageIntent(context);
        if (homepageIntent == null) {
            return null;
        }
        return homepageIntent.addFlags(268468224);
    }

    private final boolean extraParamsAndReportEvent(String str, Context context, boolean z) {
        boolean z2;
        if (str != null && str.length() != 0) {
            try {
                Map map = (Map) new Gson().fromJson(str, new TypeToken<Map<String, ? extends String>>() { // from class: X.01n2
                }.getType());
                Bundle bundle = new Bundle();
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        FragmentBundleDataDelegateKt.put(bundle, (String) entry.getKey(), entry.getValue());
                    }
                }
                C1118510f6U.LIZIZ(bundle);
                int iLIZJ = C1118510f6U.LIZJ(bundle);
                if (context != null) {
                    if (iLIZJ == C776920USx.LIZ.LIZIZ()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    updateWidget(bundle, context, z2);
                    return true;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.sea110", "expandre", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "raomengyang", "search widget parse extra error");
                ALog.e("raomengyang", "handleWidgetExtra: search widget parse extra error", e);
                EnsureManager.ensureNotReachHere(e, "search widget parse extra error");
                return false;
            }
        }
        return z;
    }

    private final Intent getIntentInnerV2ForDY(Context context, String str, Bundle bundle) {
        Pair<String, Boolean> pairHandleUrlExtra = handleUrlExtra(str, context);
        String first = pairHandleUrlExtra.getFirst();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean zBooleanValue = pairHandleUrlExtra.getSecond().booleanValue();
        booleanRef.element = zBooleanValue;
        booleanRef.element = extraParamsAndReportEvent(first, context, zBooleanValue);
        if (AppContextManager.INSTANCE.isPreinstall()) {
            ISearchService.LIZ.getClass();
            if (ISearchService.Companion.LIZIZ() == null) {
                ALog.e("raomengyang", "ISearchService.getOrNull() == null");
                Hive.INSTANCE.loadServiceByUser(ISearchService.class, "search", new ALambdaS115S1300000_25(this, booleanRef, context, str, 1));
                return null;
            }
        }
        return buildIntent(booleanRef.element, context, str);
    }

    private final Intent getIntentInnerV2ForDYLite(Context context, String str, Bundle bundle) {
        Pair<String, Boolean> pairHandleUrlExtra = handleUrlExtra(str, context);
        String first = pairHandleUrlExtra.getFirst();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = pairHandleUrlExtra.getSecond().booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldJumpToSearch: searchWidgetExtras: ");
        sb.append(first);
        ALog.i("raomengyang", StringBuilderCache.release(sb));
        booleanRef.element = extraParamsAndReportEvent(first, context, booleanRef.element);
        ISearchService.LIZ.getClass();
        if (ISearchService.Companion.LIZIZ() == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("抖极插件未加载，定向到主页，url = ");
            sb2.append(str);
            C1181130gjU.LIZJ("raomengyang", StringBuilderCache.release(sb2));
            Hive.INSTANCE.loadServiceByUser(ISearchService.class, "search", new ALambdaS115S1300000_25(this, booleanRef, context, str, 2));
            return null;
        }
        Intent intentBuildIntent = buildIntent(booleanRef.element, context, str);
        C1181130gjU.LIZIZ("raomengyang", "open by search widget", null);
        if (intentBuildIntent != null) {
            intentBuildIntent.addFlags(268468224);
        }
        return intentBuildIntent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, android.content.Intent] */
    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getIntent: extra: ");
        sb.append(bundle);
        sb.append(", url: ");
        sb.append(str);
        ALog.i("raomengyang", StringBuilderCache.release(sb));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C1119160f7X.LIZ(1);
            callResult.value = getIntentInnerV2ForDY(context, str, bundle);
        }
        return (Intent) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    private final void updateWidget(Bundle bundle, Context context, boolean z) throws NumberFormatException {
        AppWidgetProviderInfo appWidgetInfo;
        ComponentName componentName;
        String className;
        String value;
        int i;
        String value2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        String string = bundle.getString("widget_id");
        if (string != null) {
            int i2 = Integer.parseInt(string);
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            if (appWidgetManager != null && (appWidgetInfo = appWidgetManager.getAppWidgetInfo(i2)) != null && (componentName = appWidgetInfo.provider) != null && (className = componentName.getClassName()) != null) {
                AppWidgetKey appWidgetKeyLIZ = C1117860f5R.LIZ(className);
                if (appWidgetKeyLIZ != null) {
                    value = appWidgetKeyLIZ.getValue();
                } else {
                    value = null;
                }
                if (Intrinsics.areEqual(value, "search_widget_with_tools_widget_v2") && zBooleanValue) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateWidget: key: ");
                    sb.append(value);
                    sb.append(", ");
                    if (appWidgetKeyLIZ != null) {
                        value2 = appWidgetKeyLIZ.getValue();
                    } else {
                        value2 = null;
                    }
                    sb.append(value2);
                    sb.append(", needUpdateRedDot: ");
                    sb.append(z);
                    StringBuilderCache.release(sb);
                    if (appWidgetKeyLIZ != null) {
                        String string2 = bundle.getString("widget_click_type");
                        if (!Intrinsics.areEqual(string2, "click_style_v2_smart") && !Intrinsics.areEqual(string2, "click_style_v2_tool") && !Intrinsics.areEqual(string2, "click_setting")) {
                            if (!z) {
                                C1118480f6R.LIZLLL(appWidgetKeyLIZ, bundle);
                                C1118480f6R.LIZIZ(bundle.getString("group_id"), bundle.getString("key_word"), bundle.getString("impr_id"), bundle.getString("words_position"), bundle.getString("request_id"), string, bundle.getString("widget_hot_pos"), bundle.getString("widget_red_point_pos"), bundle.getString("widget_words_reason"));
                            }
                        } else if (!z) {
                            return;
                        }
                        DySearchWidgetServiceImpl.LIZ().updateStyleV2AppWidgetByBroadCast(context, "type_task_click", "click");
                        return;
                    }
                    return;
                }
                if (SearchWidgetRefactorToUGExperiment.LIZ()) {
                    return;
                }
                C1118480f6R.LIZLLL(appWidgetKeyLIZ, bundle);
                C1118480f6R.LIZIZ(bundle.getString("group_id"), bundle.getString("key_word"), bundle.getString("impr_id"), bundle.getString("words_position"), bundle.getString("request_id"), string, bundle.getString("widget_hot_pos"), bundle.getString("widget_red_point_pos"), bundle.getString("widget_words_reason"));
                String string3 = bundle.getString("widget_type");
                String str = "";
                if (string3 == null) {
                    string3 = "";
                }
                String string4 = bundle.getString("add_widget_type");
                if (string4 == null) {
                    string4 = "";
                }
                String string5 = bundle.getString("widget_tool_type");
                if (string5 != null) {
                    str = string5;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("widget_type", string3);
                linkedHashMap.put("add_widget_type", string4);
                linkedHashMap.put("widget_tool_type", str);
                String string6 = bundle.getString("layout_id");
                if (string6 != null) {
                    i = Integer.parseInt(string6);
                } else {
                    i = -1;
                }
                DySearchWidgetServiceImpl.LIZ().updateAppWidget(context, i2, i, linkedHashMap, "click");
            }
        }
    }
}
