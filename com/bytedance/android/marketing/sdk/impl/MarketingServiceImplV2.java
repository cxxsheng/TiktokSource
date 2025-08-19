package com.bytedance.android.marketing.sdk.impl;

import X.C11I0;
import X.C2339071GaU;
import X.C2339091GaW;
import X.C2339241Gal;
import X.C431501fK;
import X.C496101pk;
import X.C616710O0s;
import X.InterfaceC2339261Gan;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.marketing.sdk.impl.api.GrowthApi;
import com.bytedance.android.marketing.sdk.impl.api.MarketingResourceRequestBody;
import com.bytedance.android.marketing.sdk.impl.api.MarketingResourceResponse;
import com.bytedance.android.marketing.sdk.impl.api.StorageValue;
import com.bytedance.android.marketing.sdk.impl.data.ECMarketingConfigData;
import com.bytedance.android.marketing.sdk.impl.data.ECMarketingDataCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS273S0300000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class MarketingServiceImplV2 implements IMarketingServiceV2 {
    public static volatile MarketingServiceImplV2 LIZIZ;
    public Function1<? super Map<String, ? extends Object>, ? extends Map<String, ? extends Object>> LIZ = (MarketingServiceImplV2$getCardPosition$1) new Function1<Map<String, ? extends Object>, Map<String, Object>>() { // from class: com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2$getCardPosition$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Map<String, Object> invoke(Map<String, ? extends Object> map) {
            Map<String, ? extends Object> params = map;
            Intrinsics.checkNotNullParameter(params, "params");
            return new LinkedHashMap();
        }
    };

    public static MarketingServiceImplV2 LJIIJ() {
        if (LIZIZ == null) {
            synchronized (MarketingServiceImplV2.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MarketingServiceImplV2();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingServiceV2
    public final Function1<Map<String, ? extends Object>, Map<String, Object>> LIZJ() {
        return this.LIZ;
    }

    public static IMarketingServiceV2 LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMarketingServiceV2.class, false);
        if (serviceFromMap != null) {
            return (IMarketingServiceV2) serviceFromMap;
        }
        return LJIIJ();
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingServiceV2
    public final String LIZIZ() {
        SharedPreferences sharedPreferences;
        List<String> listEmptyList;
        String value;
        ECMarketingConfigData eCMarketingConfigDataLIZ = C431501fK.LIZ();
        Activity activityLIZJ = C616710O0s.LIZJ();
        if (activityLIZJ == null || (sharedPreferences = KevaSpAopHook.getSharedPreferences(activityLIZJ, "xbridge-storage", 0)) == null) {
            return "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (eCMarketingConfigDataLIZ == null || (listEmptyList = eCMarketingConfigDataLIZ.getEcMarketingStorageKeyConfig()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listEmptyList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String string = sharedPreferences.getString(str, "{}");
            Gson gson = C496101pk.LIZ;
            MarketingStorageValue marketingStorageValue = (MarketingStorageValue) C496101pk.LIZ(string, MarketingStorageValue.class);
            if (marketingStorageValue == null || (value = marketingStorageValue.getValue()) == null) {
                value = "";
            }
            linkedHashMap.put(str, value);
        }
        return C496101pk.LIZLLL(linkedHashMap);
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingServiceV2
    public final void LJII(Function1<? super Map<String, ? extends Object>, ? extends Map<String, ? extends Object>> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.LIZ = function1;
    }

    public static String LJIIL(MarketingResourceResponse marketingResourceResponse) {
        Unit unit;
        Map<String, String> bizParamsMap;
        JsonObject jsonObject = new JsonObject();
        try {
            MarketingResourceResponse.Data data = marketingResourceResponse.getData();
            if (data != null && (bizParamsMap = data.getBizParamsMap()) != null) {
                for (Map.Entry<String, String> entry : bizParamsMap.entrySet()) {
                    String key = entry.getKey();
                    Gson gson = C496101pk.LIZ;
                    jsonObject.add(key, (JsonElement) C496101pk.LIZ(entry.getValue(), JsonObject.class));
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.mar7", "paapid", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingServiceV2
    public final void LJI(Context context, String str) {
        try {
            String strLJIIJJI = LJIIJJI(context, str);
            if (ECMarketingDataCenter.LIZJ(strLJIIJJI)) {
                ECMarketingDataCenter.LIZ(strLJIIJJI).LJFF();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.mar7", "remcom2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LJIIJJI(Context context, String str) {
        String string;
        if (str != null && str.length() != 0) {
            return str;
        }
        if (((!(context instanceof Activity) || context == null) && (context = C616710O0s.LIZJ()) == null) || (string = Integer.valueOf(context.hashCode()).toString()) == null) {
            return "";
        }
        return string;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.1GaT] */
    @Override // com.bytedance.android.marketing.sdk.api.IMarketingServiceV2
    public final String LJ(final ServiceBuilder serviceBuilder, final Function2<? super String, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(serviceBuilder, "serviceBuilder");
        IECHostALogService iECHostALogService = C2339241Gal.LIZ;
        Map<String, Object> bizParams = serviceBuilder.LJIIL;
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        C2339241Gal.LIZIZ("[LIFECYCLE][REGISTER]");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bizParams ==>  ");
        sb.append(new JSONObject(bizParams));
        C2339241Gal.LIZIZ(StringBuilderCache.release(sb));
        final String strLIZLLL = C2339071GaU.LIZLLL(serviceBuilder);
        final C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(strLIZLLL);
        c2339091GaWLIZ.LJII = false;
        c2339091GaWLIZ.LJIIIIZZ.setEnterFrom(C2339071GaU.LIZIZ(serviceBuilder));
        c2339091GaWLIZ.LJIIIIZZ.setPageName(C2339071GaU.LJ(serviceBuilder));
        c2339091GaWLIZ.LJIIIIZZ.setHitCache(1);
        c2339091GaWLIZ.LJIIIIZZ.setTRegisterTime(System.currentTimeMillis());
        c2339091GaWLIZ.LJIIIIZZ.setTNetStart(System.currentTimeMillis());
        ECMarketingDataCenter.LIZIZ.put(strLIZLLL, serviceBuilder);
        new Object() { // from class: X.1GaT
            public final GrowthApi LIZ = (GrowthApi) ECNetworkService.INSTANCE.create("https://growth.ecombdapi.com", GrowthApi.class);

            public final void LIZ(ServiceBuilder serviceBuilder2, final Function2<? super MarketingResourceResponse, ? super String, Unit> onSuccess, final Function1<? super String, Unit> onError) {
                String str;
                List<String> listEmptyList;
                Context contextLIZJ;
                List<String> ecMarketingStorageKeyConfig;
                String value;
                Map<String, List<String>> ecMarketingRitsConfig;
                Map<String, List<String>> ecMarketingRitsConfig2;
                Intrinsics.checkNotNullParameter(serviceBuilder2, "serviceBuilder");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onError, "onError");
                ECMarketingConfigData eCMarketingConfigDataLIZ = C431501fK.LIZ();
                Object obj = serviceBuilder2.LJIIL.get("page_name");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                ArrayList arrayList = new ArrayList();
                if (eCMarketingConfigDataLIZ == null || (ecMarketingRitsConfig2 = eCMarketingConfigDataLIZ.getEcMarketingRitsConfig()) == null || (listEmptyList = ecMarketingRitsConfig2.get(serviceBuilder2.LJIIJJI)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList.isEmpty() && (eCMarketingConfigDataLIZ == null || (ecMarketingRitsConfig = eCMarketingConfigDataLIZ.getEcMarketingRitsConfig()) == null || (listEmptyList = ecMarketingRitsConfig.get(str)) == null)) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList.isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append("_widget");
                    arrayList.add(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append("_popup");
                    arrayList.add(StringBuilderCache.release(sb3));
                } else {
                    Iterator<T> it = listEmptyList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                }
                MarketingResourceRequestBody.CommonCtx commonCtx = new MarketingResourceRequestBody.CommonCtx(new MarketingResourceRequestBody.SceneInfo(0, "", arrayList, C2339071GaU.LIZIZ(serviceBuilder2)));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C616710O0s.LIZIZ());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                HashMap map = new HashMap(serviceBuilder2.LJIIL);
                map.put("ec_marketing_page_id", C2339071GaU.LIZLLL(serviceBuilder2));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(ECHybridGsonUtilKt.toJSONObject(map));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                MarketingResourceRequestBody.ExtraInfo extraInfo = new MarketingResourceRequestBody.ExtraInfo(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                if (serviceBuilder2.getActivity() != null) {
                    contextLIZJ = serviceBuilder2.getActivity();
                } else {
                    Fragment fragment = serviceBuilder2.LIZIZ;
                    if (fragment != null) {
                        contextLIZJ = fragment.getContext();
                    } else {
                        contextLIZJ = C616710O0s.LIZJ();
                    }
                }
                String strLIZLLL2 = "{}";
                if (contextLIZJ != null) {
                    ECMarketingConfigData eCMarketingConfigDataLIZ2 = C431501fK.LIZ();
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(contextLIZJ, "xbridge-storage", 0);
                    if (sharedPreferences != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (eCMarketingConfigDataLIZ2 != null && (ecMarketingStorageKeyConfig = eCMarketingConfigDataLIZ2.getEcMarketingStorageKeyConfig()) != null) {
                            for (String str2 : ecMarketingStorageKeyConfig) {
                                String string = sharedPreferences.getString(str2, "{}");
                                Gson gson = C496101pk.LIZ;
                                StorageValue storageValue = (StorageValue) C496101pk.LIZ(string, StorageValue.class);
                                if (storageValue == null || (value = storageValue.getValue()) == null) {
                                    value = "";
                                }
                                linkedHashMap.put(str2, value);
                            }
                        }
                        strLIZLLL2 = C496101pk.LIZLLL(linkedHashMap);
                    }
                }
                this.LIZ.getMarketingResource(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("Content-Type", "application/json")), new MarketingResourceRequestBody(commonCtx, 1, extraInfo, strLIZLLL2)).enqueue(new Callback<MarketingResourceResponse>() { // from class: X.0Hpk
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<MarketingResourceResponse> call, Throwable t2) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        Function1<String, Unit> function1 = onError;
                        String message = t2.getMessage();
                        if (message == null) {
                            message = "fetch error";
                        }
                        function1.invoke(message);
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<MarketingResourceResponse> call, SsResponse<MarketingResourceResponse> response) {
                        Object next;
                        String value2;
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(response, "response");
                        List<Header> listHeaders = response.headers();
                        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
                        Iterator<T> it2 = listHeaders.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (Intrinsics.areEqual(((Header) next).getName(), "x-tt-logid")) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Header header = (Header) next;
                        if (header == null || (value2 = header.getValue()) == null) {
                            value2 = "";
                        }
                        Function2<MarketingResourceResponse, String, Unit> function22 = onSuccess;
                        MarketingResourceResponse marketingResourceResponseBody = response.body();
                        Intrinsics.checkNotNullExpressionValue(marketingResourceResponseBody, "body(...)");
                        function22.invoke(marketingResourceResponseBody, value2);
                    }
                });
            }
        }.LIZ(serviceBuilder, new Function2<MarketingResourceResponse, String, Unit>() { // from class: com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2$registerAsync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(MarketingResourceResponse marketingResourceResponse, String str) {
                Map<String, String> bizParamsMap;
                Integer num;
                MarketingResourceResponse res = marketingResourceResponse;
                String logId = str;
                Intrinsics.checkNotNullParameter(res, "res");
                Intrinsics.checkNotNullParameter(logId, "logId");
                c2339091GaWLIZ.LJII = true;
                IECHostALogService iECHostALogService2 = C2339241Gal.LIZ;
                C2339241Gal.LIZIZ("[LIFECYCLE][REQUEST]");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("logId ==>  ");
                sb2.append(logId);
                C2339241Gal.LIZIZ(StringBuilderCache.release(sb2));
                ServiceBuilder serviceBuilder2 = serviceBuilder;
                this.getClass();
                serviceBuilder2.setPageData(MarketingServiceImplV2.LJIIL(res));
                Map<String, C2339091GaW> map = ECMarketingDataCenter.LIZ;
                ECMarketingDataCenter.LJFF(serviceBuilder);
                c2339091GaWLIZ.LJIIIIZZ.setLogId(logId);
                c2339091GaWLIZ.LJIIIIZZ.setTNetEnd(System.currentTimeMillis());
                Map<String, Function0<Unit>> map2 = ECMarketingDataCenter.LIZJ;
                if (map2.containsKey(strLIZLLL)) {
                    c2339091GaWLIZ.LJIIIIZZ.setHitCache(2);
                    Function0 function0 = (Function0) ((LinkedHashMap) map2).get(strLIZLLL);
                    if (function0 != null) {
                        function0.invoke();
                    }
                    map2.remove(strLIZLLL);
                }
                MarketingResourceResponse.Data data = res.getData();
                if (data != null && (bizParamsMap = data.getBizParamsMap()) != null && !bizParamsMap.isEmpty()) {
                    if (function2 != null) {
                        if (serviceBuilder.LJIIL.containsKey("need_page_data")) {
                            Object obj = serviceBuilder.LJIIL.get("need_page_data");
                            if ((obj instanceof Integer) && (num = (Integer) obj) != null && num.intValue() == 1) {
                                Function2<String, String, Unit> function22 = function2;
                                String str2 = strLIZLLL;
                                this.getClass();
                                function22.invoke(str2, MarketingServiceImplV2.LJIIL(res));
                            } else {
                                function2.invoke(strLIZLLL, null);
                            }
                        } else {
                            function2.invoke(strLIZLLL, null);
                        }
                    }
                } else {
                    Function2<String, String, Unit> function23 = function2;
                    if (function23 != null) {
                        function23.invoke("errorRequest", null);
                    }
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS273S0300000_51(c2339091GaWLIZ, (C2339091GaW) serviceBuilder, (ServiceBuilder) function2, (Function2<? super String, ? super String, Unit>) 3));
        return strLIZLLL;
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingServiceV2
    public final void changeComponentVisible(Context context, String str, boolean z) {
        try {
            String strLJIIJJI = LJIIJJI(context, str);
            if (ECMarketingDataCenter.LIZJ(strLJIIJJI)) {
                ECMarketingDataCenter.LIZ(strLJIIJJI).LIZ(null, null, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.mar7", "chacom2vis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIIIIZZ(String str, String str2, String str3, boolean z, Function1 callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (str != null) {
            try {
                if (str.length() != 0) {
                    if (!ECMarketingDataCenter.LIZJ(str)) {
                        callBack.invoke("error: pageData is null or empty");
                    }
                    ECMarketingDataCenter.LIZ(str).LIZ(str2, str3, z);
                    callBack.invoke("success");
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.mar7", "changeComponentVisibleJsb", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        callBack.invoke("error: pageId is null or empty");
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingServiceV2
    public final String LIZ(ServiceBuilder serviceBuilder, long j, Map<String, ? extends Object> map, String str, String str2) {
        Intrinsics.checkNotNullParameter(serviceBuilder, "serviceBuilder");
        IECHostALogService iECHostALogService = C2339241Gal.LIZ;
        Map<String, Object> bizParams = serviceBuilder.LJIIL;
        Intrinsics.checkNotNullParameter(bizParams, "bizParams");
        C2339241Gal.LIZIZ("[LIFECYCLE][LOAD]");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bizParams ==>  ");
        sb.append(new JSONObject(bizParams));
        C2339241Gal.LIZIZ(StringBuilderCache.release(sb));
        String strLIZLLL = C2339071GaU.LIZLLL(serviceBuilder);
        try {
            ECMarketingDataCenter.LIZIZ.put(strLIZLLL, serviceBuilder);
            ECMarketingDataCenter.LJFF(serviceBuilder);
            C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(strLIZLLL);
            c2339091GaWLIZ.LJIIIIZZ.setTOpenTime(j);
            long j2 = serviceBuilder.LJIILIIL;
            if (j2 > 0) {
                c2339091GaWLIZ.LJIIIIZZ.setTShowAction(j2);
            }
            c2339091GaWLIZ.LJIIIIZZ.setEnterFrom(C2339071GaU.LIZIZ(serviceBuilder));
            c2339091GaWLIZ.LJIIIIZZ.setPageName(C2339071GaU.LJ(serviceBuilder));
            c2339091GaWLIZ.LIZLLL(serviceBuilder, map, str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.mar7", "lo", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            if (serviceBuilder.getActivity() == null && C616710O0s.LIZJ() == null) {
                return strLIZLLL;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return strLIZLLL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.mar7", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return strLIZLLL;
        }
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingServiceV2
    public final void LIZLLL(Context context, String eventName, Object obj, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            String strLJIIJJI = LJIIJJI(context, str3);
            if (!ECMarketingDataCenter.LIZIZ(strLJIIJJI, eventName)) {
                return;
            }
            C2339241Gal.LJFF(obj, eventName);
            if (ECMarketingDataCenter.LIZJ(strLJIIJJI)) {
                ECMarketingDataCenter.LIZ(strLJIIJJI).LJII(obj, eventName, str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.mar7", "senetfe", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.marketing.sdk.api.IMarketingServiceV2
    public final void LJFF(final String pageId, final FrameLayout frameLayout, InterfaceC2339261Gan interfaceC2339261Gan, final String str, final String str2, final Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        C2339241Gal.LIZIZ("[LIFECYCLE][SHOW]");
        if (interfaceC2339261Gan != null) {
            Map<String, InterfaceC2339261Gan> map2 = C11I0.LIZ;
            if (map2.containsKey(pageId)) {
                map2.remove(pageId);
            }
            if (!map2.containsKey(pageId)) {
                map2.put(pageId, interfaceC2339261Gan);
            }
        }
        ServiceBuilder serviceBuilder = (ServiceBuilder) ((LinkedHashMap) ECMarketingDataCenter.LIZIZ).get(pageId);
        C2339091GaW c2339091GaWLIZ = ECMarketingDataCenter.LIZ(pageId);
        c2339091GaWLIZ.LJIIIIZZ.setTOpenTime(System.currentTimeMillis());
        if (!c2339091GaWLIZ.LJII) {
            ECMarketingDataCenter.LIZJ.put(pageId, new Function0<Unit>() { // from class: com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2$showAsync$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    ServiceBuilder serviceBuilder2 = (ServiceBuilder) ((LinkedHashMap) ECMarketingDataCenter.LIZIZ).get(pageId);
                    if (serviceBuilder2 != null) {
                        MarketingServiceImplV2 marketingServiceImplV2 = this;
                        String str3 = pageId;
                        String str4 = str;
                        String str5 = str2;
                        FrameLayout frameLayout2 = frameLayout;
                        Map<String, ? extends Object> map3 = map;
                        marketingServiceImplV2.getClass();
                        if (frameLayout2 != null) {
                            serviceBuilder2.setPageContainer(frameLayout2);
                        }
                        ECMarketingDataCenter.LIZ(str3).LIZLLL(serviceBuilder2, map3, str4, str5);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else if (serviceBuilder != null) {
            if (frameLayout != null) {
                serviceBuilder.setPageContainer(frameLayout);
            }
            ECMarketingDataCenter.LIZ(pageId).LIZLLL(serviceBuilder, map, str, str2);
        }
    }
}
