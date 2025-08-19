package com.tt.miniapp.manager;

import android.app.Application;
import android.net.Uri;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.appbase.network.preconnect.PreConnectManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InnerDomainPreConnect {
    public static long preConnectTs;
    public static final InnerDomainPreConnect INSTANCE = new InnerDomainPreConnect();
    public static final Lazy ttpkgDownloadConfigAB$delegate = LazyKt__LazyJVMKt.lazy((InnerDomainPreConnect$ttpkgDownloadConfigAB$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.manager.InnerDomainPreConnect$ttpkgDownloadConfigAB$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_ttpkg_download_config");
        }
    });
    public static final Lazy hostTag$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(557));
    public static final ConcurrentHashMap<String, Long> preConnectedDomainMap = new ConcurrentHashMap<>();
    public static final Lazy process$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(559));
    public static final Lazy preConnectCallback$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(558));

    private final InnerDomainPreConnect$preConnectCallback$2$1 getPreConnectCallback() {
        return (InnerDomainPreConnect$preConnectCallback$2$1) preConnectCallback$delegate.getValue();
    }

    public final String getHostTag() {
        return (String) hostTag$delegate.getValue();
    }

    public final String getProcess() {
        return (String) process$delegate.getValue();
    }

    public final JSONObject getTtpkgDownloadConfigAB() {
        return (JSONObject) ttpkgDownloadConfigAB$delegate.getValue();
    }

    public final void preConnect() {
        JSONArray jSONArrayOptJSONArray;
        BdpRequestType bdpRequestType;
        BdpRequestType bdpRequestTypeFrom;
        ArrayList arrayList = new ArrayList();
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (!ProcessUtil.isMainProcess(application)) {
            if (ProcessUtil.isMiniGameProcess(application)) {
                getPreConnectInfos("minigame", arrayList, null);
            } else {
                getPreConnectInfos("miniapp", arrayList, (AnonymousClass1) new Function1<JSONObject, Boolean>() { // from class: com.tt.miniapp.manager.InnerDomainPreConnect.preConnect.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(JSONObject jSONObject) {
                        JSONObject it = jSONObject;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Intrinsics.checkNotNullExpressionValue(it.optString("url"), "it.optString(\"url\")");
                        return Boolean.valueOf(!StringsKt__StringsJVMKt.endsWith$default(r4, "mgsdk-sign.dailygn.com", false, 2, null));
                    }
                });
            }
        }
        if (!arrayList.isEmpty() && System.currentTimeMillis() - preConnectTs > 600000) {
            preConnectTs = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = (JSONObject) it.next();
                String strOptString = jSONObject.optString("url");
                if (strOptString != null && (getTtpkgDownloadConfigAB() == null || !StringsKt__StringsJVMKt.endsWith$default(strOptString, "open-ma-pkg-sign.bytemastatic.com", false, 2, null))) {
                    boolean zOptBoolean = jSONObject.optBoolean("http2", true);
                    boolean zOptBoolean2 = jSONObject.optBoolean("httpdns", true);
                    if (StringsKt__StringsJVMKt.endsWith$default(strOptString, "stark-cdn.bdgp.cc", false, 2, null)) {
                        bdpRequestTypeFrom = BdpRequestType.OK;
                    } else {
                        BdpRequestType.Companion companion = BdpRequestType.Companion;
                        String strOptString2 = jSONObject.optString("type");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "info.optString(\"type\")");
                        bdpRequestTypeFrom = companion.from(strOptString2);
                    }
                    executePreConnect(strOptString, zOptBoolean, zOptBoolean2, bdpRequestTypeFrom, jSONObject.optBoolean("need_record_time", false));
                }
            }
        }
        JSONObject ttpkgDownloadConfigAB = getTtpkgDownloadConfigAB();
        if (ttpkgDownloadConfigAB != null && (jSONArrayOptJSONArray = ttpkgDownloadConfigAB.optJSONArray("domains")) != null && ProcessUtil.isMiniAppProcess(application)) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String url = jSONArrayOptJSONArray.optString(i);
                InnerDomainPreConnect innerDomainPreConnect = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(url, "url");
                if (StringsKt__StringsJVMKt.endsWith$default(url, "stark-cdn.bdgp.cc", false, 2, null)) {
                    bdpRequestType = BdpRequestType.OK;
                } else {
                    bdpRequestType = BdpRequestType.OK;
                }
                innerDomainPreConnect.executePreConnect(url, true, false, bdpRequestType, true);
            }
        }
    }

    public final String getSchema(String str) {
        Uri uri = Uri.parse(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getScheme());
        sb.append("://");
        sb.append(uri.getAuthority());
        return StringBuilderCache.release(sb);
    }

    public final void sortUrls(String[] urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        if (!preConnectedDomainMap.isEmpty() && urls.length > 1) {
            ArraysKt___ArraysJvmKt.sortWith(urls, new Comparator() { // from class: com.tt.miniapp.manager.InnerDomainPreConnect$sortUrls$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    ConcurrentHashMap<String, Long> concurrentHashMap = InnerDomainPreConnect.preConnectedDomainMap;
                    InnerDomainPreConnect innerDomainPreConnect = InnerDomainPreConnect.INSTANCE;
                    Long l = concurrentHashMap.get(innerDomainPreConnect.getSchema((String) t2));
                    Long l2 = Long.MAX_VALUE;
                    if (l == null) {
                        l = l2;
                    }
                    Long l3 = concurrentHashMap.get(innerDomainPreConnect.getSchema((String) t3));
                    if (l3 != null) {
                        l2 = l3;
                    }
                    return ComparisonsKt__ComparisonsKt.compareValues(l, l2);
                }
            });
        }
    }

    public final List<String> sortUrls(List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        if (preConnectedDomainMap.isEmpty()) {
            return urls;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(urls, 10));
        for (String str : urls) {
            Long l = preConnectedDomainMap.get(INSTANCE.getSchema(str));
            if (l == null) {
                l = Long.MAX_VALUE;
            }
            Intrinsics.checkNotNullExpressionValue(l, "preConnectedDomainMap[schema] ?: Long.MAX_VALUE");
            arrayList.add(TuplesKt.to(str, Long.valueOf(l.longValue())));
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.tt.miniapp.manager.InnerDomainPreConnect$sortUrls$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Long) ((Pair) t2).getSecond(), (Long) ((Pair) t3).getSecond());
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Pair) it.next()).getFirst());
        }
        return arrayList2;
    }

    private final BdpRequestType updateRequestTypeByPkgDomain(String str, Function0<? extends BdpRequestType> function0) {
        if (StringsKt__StringsJVMKt.endsWith$default(str, "stark-cdn.bdgp.cc", false, 2, null)) {
            return BdpRequestType.OK;
        }
        return function0.invoke();
    }

    private final void getPreConnectInfos(String str, List<JSONObject> list, Function1<? super JSONObject, Boolean> function1) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_inner_request_config", str);
        if (settings != null && (jSONArrayOptJSONArray = settings.optJSONArray("preconnect_infos")) != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (function1 == null || function1.invoke(jSONObjectOptJSONObject).booleanValue())) {
                    list.add(jSONObjectOptJSONObject);
                }
            }
        }
    }

    private final void executePreConnect(String str, boolean z, boolean z2, BdpRequestType bdpRequestType, boolean z3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executePreConnect: ");
        sb.append(str);
        sb.append(", type:");
        sb.append(bdpRequestType);
        BdpLogger.i("InnerDomainPreConnect", StringBuilderCache.release(sb));
        PreConnectManager.INSTANCE.preConnect(null, BdpFromSource.preconnect_sdk, CollectionsKt__CollectionsJVMKt.listOf(str), bdpRequestType, z2, z, z3, getPreConnectCallback());
    }
}
