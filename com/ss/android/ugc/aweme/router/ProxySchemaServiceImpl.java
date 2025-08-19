package com.ss.android.ugc.aweme.router;

import X.C1126810fJs;
import X.C1138850fdI;
import X.C1138860fdJ;
import X.C1138940fdR;
import X.C1139270fdy;
import X.C1565560qjX;
import X.C966280b8x;
import X.InterfaceC518780KGb;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.IProxySchemaService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeActivitySettingsManager;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeServerTimeServiceImpl;
import com.ss.android.ugc.aweme.experiment.RewardPluginPreloadEnableExp;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.ProxySchemaDummyServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes19.dex */
public final class ProxySchemaServiceImpl implements IProxySchemaService {
    public static final C1138860fdJ Companion = new Object() { // from class: X.0fdJ
    };

    public IInterceptor proxySchemaInterceptor() {
        return new IInterceptor() { // from class: X.0fcU
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "ProxySchemaInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                return ((Boolean) callScope.getCallResult().value).booleanValue();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String url;
                if (routeIntent != null) {
                    url = routeIntent.getUrl();
                } else {
                    url = null;
                }
                if (url != null && url.length() != 0) {
                    IProxySchemaService iProxySchemaServiceLIZ = ProxySchemaDummyServiceImpl.LIZ();
                    url.toString();
                    routeIntent.setUrl(iProxySchemaServiceLIZ.replaceSchema(url));
                }
                return false;
            }
        };
    }

    private final String adaptionLocalTestCdnUrl(String str) {
        C1565560qjX.LIZIZ();
        return str;
    }

    private final void checkIfNeedPreloadRewardPlugin(String str) {
        if (Intrinsics.areEqual(str, "task_page_widget") && ((Boolean) RewardPluginPreloadEnableExp.LIZ.getValue()).booleanValue()) {
            GoldBoosterDowngradeImpl.LIZ().luckyCatTaskPagePreShowChange().onNext(Boolean.TRUE);
        }
    }

    private final Map<String, String> splitParams(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                linkedHashMap.put(listSplit$default.get(0), listSplit$default.get(1));
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.IProxySchemaService
    public String replaceSchema(String origin) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Uri uri = Uri.parse(origin);
        if (!needReplace(uri.getHost(), uri.getPath())) {
            ALog.d("ProxySchemaService", "no need replace");
            return origin;
        }
        String queryParameter = uri.getQueryParameter("enter_from");
        if (queryParameter == null) {
            queryParameter = "unknown";
        }
        String proxyId = uri.getQueryParameter("_proxy_id_");
        if (proxyId != null && proxyId.length() != 0) {
            Intrinsics.checkNotNullParameter(proxyId, "proxyId");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("phase", "will_start");
            eventMapBuilderNewBuilder.appendParam("proxy_id", proxyId);
            eventMapBuilderNewBuilder.appendParam("enter_from", queryParameter);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_proxy_router", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.RouterProxyMob", "com.ss.android.ugc.aweme.utils.RouterProxyMob", "mobStart", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "online";
            String proxySchema = getProxySchema(proxyId, new ALambdaS888S0100000_4(objectRef, (Ref.ObjectRef<CharSequence>) 666));
            if (proxySchema != null && proxySchema.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realSchema = ");
                sb.append(proxySchema);
                ALog.d("ProxySchemaService", StringBuilderCache.release(sb));
                Intrinsics.checkNotNull(uri);
                Map<String, String> schemaParamsMap = getSchemaParamsMap(uri, proxyId);
                Uri uri2 = Uri.parse(proxySchema);
                HashSet hashSet = ArraysKt___ArraysKt.toHashSet(C966280b8x.LIZ().LIZ());
                for (String str : uri2.getQueryParameterNames()) {
                    String queryParameter2 = uri2.getQueryParameter(str);
                    if (Intrinsics.areEqual(str, "surl")) {
                        C1565560qjX.LIZIZ();
                    }
                    if (hashSet.contains(str)) {
                        schemaParamsMap.put(str, queryParameter2);
                    } else {
                        String str2 = GoldBoosterKtxKt.LIZ;
                        Intrinsics.checkNotNullParameter(schemaParamsMap, "<this>");
                        if (schemaParamsMap.get(str) == null) {
                            schemaParamsMap.put(str, queryParameter2);
                        }
                    }
                }
                Uri.Builder builderBuildUpon = uri2.buildUpon();
                builderBuildUpon.clearQuery();
                for (Map.Entry<String, String> entry : schemaParamsMap.entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                }
                if (Intrinsics.areEqual(proxyId, "luckycat_task_page")) {
                    InterfaceC518780KGb.LIZ.getClass();
                    InterfaceC518780KGb interfaceC518780KGbLIZ = C1126810fJs.LIZ();
                    if (interfaceC518780KGbLIZ != null && (strLIZ = ((UgLocalCacheService) interfaceC518780KGbLIZ).LIZ("client_local_cache")) != null && strLIZ.length() != 0) {
                        builderBuildUpon.appendQueryParameter("client_local_cache", strLIZ);
                    }
                    checkIfNeedPreloadRewardPlugin(queryParameter);
                }
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ALog.d("ProxySchemaService", "finalSchema = " + string);
                String resolveFrom = (String) objectRef.element;
                Intrinsics.checkNotNullParameter(resolveFrom, "resolveFrom");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("phase", "did_resolve");
                eventMapBuilderNewBuilder2.appendParam("proxy_id", proxyId);
                eventMapBuilderNewBuilder2.appendParam("target_router", string);
                eventMapBuilderNewBuilder2.appendParam("resolved_from", resolveFrom);
                eventMapBuilderNewBuilder2.appendParam("enter_from", queryParameter);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_proxy_router", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.utils.RouterProxyMob", "com.ss.android.ugc.aweme.utils.RouterProxyMob", "mobParseSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                return string;
            }
            ALog.d("ProxySchemaService", "realSchema is null or empty");
            C1138850fdI.LIZ(proxyId, "fail_resolve", queryParameter);
            return origin;
        }
        ALog.d("ProxySchemaService", "proxyId is null or empty");
        C1138850fdI.LIZ("", "no_proxyid", queryParameter);
        return origin;
    }

    public String appendBulletParams(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        return C1138940fdR.LIZIZ(url, z);
    }

    private final boolean needReplace(String str, String str2) {
        String strSubstring;
        if (str != null && str2 != null) {
            String[] strArrLIZJ = C966280b8x.LIZ().LIZJ();
            int length = strArrLIZJ.length;
            for (int i = 0; i < length; i++) {
                String strSubstring2 = strArrLIZJ[i];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                if (!TextUtils.isEmpty(str2) && StringsKt___StringsKt.last(str2) == '/') {
                    strSubstring = StringsKt__StringsKt.substring(str2, new IntRange(0, str2.length() - 2));
                } else {
                    strSubstring = str2;
                }
                sb.append(strSubstring);
                String strRelease = StringBuilderCache.release(sb);
                if (!TextUtils.isEmpty(strSubstring2) && StringsKt___StringsKt.last(strSubstring2) == '/') {
                    strSubstring2 = StringsKt__StringsKt.substring(strSubstring2, new IntRange(0, strSubstring2.length() - 2));
                }
                if (Intrinsics.areEqual(strRelease, strSubstring2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String appendParams(String url, String params) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
        for (Map.Entry<String, String> entry : splitParams(params).entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final Map<String, String> getSchemaParamsMap(Uri uri, String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (StringsKt__StringsJVMKt.equals("router", uri.getHost(), true) && StringsKt__StringsJVMKt.equals("/proxy", uri.getPath(), true)) {
            String queryParameter = uri.getQueryParameter("_schema_params_");
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (!TextUtils.isEmpty(queryParameter)) {
                for (Map.Entry<String, String> entry : splitParams(queryParameter).entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                linkedHashMap.put("_proxy_redef_id_", str);
                return linkedHashMap;
            }
        }
        HashSet hashSet = ArraysKt___ArraysKt.toHashSet(C966280b8x.LIZ().LIZIZ());
        for (String str2 : uri.getQueryParameterNames()) {
            if (!hashSet.contains(str2)) {
                if (Intrinsics.areEqual(str2, "_proxy_id_")) {
                    linkedHashMap.put("_proxy_redef_id_", uri.getQueryParameter(str2));
                } else {
                    linkedHashMap.put(str2, uri.getQueryParameter(str2));
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.IProxySchemaService
    public String getProxySchema(String proxyId, Function1<? super String, Unit> function1) {
        boolean z;
        Intrinsics.checkNotNullParameter(proxyId, "proxyId");
        DowngradeActivitySettingsManager.LIZIZ().getSettings();
        DowngradeServerTimeServiceImpl.LIZJ().getServerTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1currentServiceTime is ");
        sb.append(0L);
        ALog.d("ProxySchemaService", StringBuilderCache.release(sb));
        if (!"luckycat_task_page".equals(proxyId) && !"luckycat_task_page_half_screen".equals(proxyId)) {
            z = false;
        } else {
            z = true;
        }
        DowngradeActivitySettingsManager.LIZIZ().getSettings();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("schema from common = ");
        sb2.append((String) null);
        ALog.d("ProxySchemaService", StringBuilderCache.release(sb2));
        Object obj = ((Map) ProxySchemaSettingsKt.LIZLLL.getValue()).get(proxyId);
        if (function1 != null) {
            function1.invoke("local");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("schema from local = ");
        sb3.append((String) obj);
        ALog.d("ProxySchemaService", StringBuilderCache.release(sb3));
        if (z) {
            ALog.i("ProxySchemaService", "getProxySchema() 为任务页的proxy，判断是否命中ug容器，走替换ug容器的schema");
            String str = C1139270fdy.LIZIZ;
            return C1139270fdy.LJIIIIZZ((String) obj);
        }
        return (String) obj;
    }
}
