package com.bytedance.android.shopping.mall.preload;

import X.C614170NwC;
import X.C614180NwD;
import Y.AConsumerS101S0100000_14;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.mall.preload.DistributionData;
import com.bytedance.android.shopping.mall.preload.DistributionResp;
import com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootExecutor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS42S0100100_14;
import kotlin.jvm.internal.ALambdaS65S1000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECMallSubsidyBootExecutor {
    public static String LJFF;
    public static String LJI;
    public static int LJII;
    public final JSONObject LIZ = new JSONObject();
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final String LJ;

    public ECMallSubsidyBootExecutor() {
        this.LJ = "0";
        int i = LJII;
        if (i == 0) {
            this.LIZIZ = LJI;
        } else if (i == 1) {
            this.LIZJ = LJI;
        }
        this.LJ = String.valueOf(i);
    }

    public final Map<String, String> LIZ() {
        Uri uri = Uri.parse(this.LIZJ);
        String queryParameter = uri.getQueryParameter("ecom_cf_report");
        String queryParameter2 = uri.getQueryParameter("ecom_cf_track");
        if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter) && queryParameter2 != null && queryParameter2.length() != 0) {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("ecom_cf_report", queryParameter), TuplesKt.to("ecom_cf_track", queryParameter2));
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final void LJ() {
        try {
            LIZLLL(ECMallSubsidyBootTiming.SHORT_LINK, this.LJ);
            ECMallSubsidyBootTiming eCMallSubsidyBootTiming = ECMallSubsidyBootTiming.BOOT_TYPE;
            ECMallSubsidyBootHelper.LIZ.getClass();
            LIZLLL(eCMallSubsidyBootTiming, ECMallSubsidyBootHelper.LIZJ());
            LIZLLL(ECMallSubsidyBootTiming.BOOT_TIME, ECMallSubsidyBootHelper.LJFF());
            LIZLLL(ECMallSubsidyBootTiming.TASK_START_TIME, null);
            LIZIZ(new ALambdaS42S0100100_14(this, System.currentTimeMillis(), 2));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZJ(String str) {
        Observable<Boolean> liveInitObservable;
        Observable<Boolean> observableSubscribeOn;
        ECSdk eCSdk = ECSdk.INSTANCE;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iEShoppingHostService.registerExternalBrowserService();
        }
        IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
        if (iEShoppingHostService2 != null && (liveInitObservable = iEShoppingHostService2.getLiveInitObservable()) != null && (observableSubscribeOn = liveInitObservable.subscribeOn(Schedulers.io())) != null) {
            observableSubscribeOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS65S1000000_14(str, 3), 43));
        }
    }

    public final String LJFF(DistributionData distributionData) {
        try {
            Uri uri = Uri.parse(distributionData.getRedirectUrl());
            Intrinsics.checkNotNull(uri);
            HashMap<String, String> queryMap = SchemaUtilsKt.getQueryMap(uri);
            String strRemove = queryMap.remove("delivery_extra_params");
            if (strRemove == null) {
                strRemove = "{}";
            }
            Integer urlType = distributionData.getUrlType();
            if (urlType != null && urlType.intValue() == 1) {
                String redirectUrl = distributionData.getRedirectUrl();
                if (redirectUrl == null || !(!StringsKt__StringsJVMKt.startsWith$default(redirectUrl, "http", false, 2, null))) {
                    return null;
                }
                return redirectUrl;
            }
            Map<String, String> mapLIZ = LIZ();
            queryMap.putAll(mapLIZ);
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : mapLIZ.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
            StringExtensionsKt.LIZIZ(jSONObject, new JSONObject(strRemove));
            queryMap.put("delivery_extra_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (Map.Entry<String, String> entry2 : queryMap.entrySet()) {
                builderClearQuery.appendQueryParameter(entry2.getKey(), entry2.getValue());
            }
            return builderClearQuery.build().toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm3", "tra2sc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            Integer urlType2 = distributionData.getUrlType();
            if (urlType2 != null && urlType2.intValue() == 1) {
                String redirectUrl2 = distributionData.getRedirectUrl();
                if (redirectUrl2 == null || !(!StringsKt__StringsJVMKt.startsWith$default(redirectUrl2, "http", false, 2, null))) {
                    return null;
                }
                return redirectUrl2;
            }
            return distributionData.getRedirectUrl();
        }
    }

    public final void LIZIZ(final Function1<? super String, Unit> function1) {
        boolean z;
        String str = this.LIZIZ;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            function1.invoke(str);
            return;
        }
        String str2 = this.LIZJ;
        if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
            Uri uri = Uri.parse(str2);
            String queryParameter = uri.getQueryParameter("token");
            String queryParameter2 = uri.getQueryParameter("distribution_ab");
            if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                function1.invoke(null);
                return;
            }
            if (Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION)) {
                String queryParameter3 = uri.getQueryParameter("distribution_type");
                String queryParameter4 = uri.getQueryParameter("schemeParams");
                if (queryParameter4 != null && !StringsKt__StringsKt.isBlank(queryParameter4)) {
                    try {
                        String strOptString = new JSONObject(Uri.decode(queryParameter4)).optString("distribution_type");
                        if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                            queryParameter3 = strOptString;
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm3", "gmalur", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                Map<String, Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("abtest", 1), TuplesKt.to("token", queryParameter), TuplesKt.to("distribution_type", queryParameter3));
                DistributionApi.LIZ.getClass();
                C614170NwC.LIZIZ.fetch(mapMapOf).subscribeOn(Schedulers.io()).subscribe(new Observer<DistributionResp>() { // from class: X.0Nw8
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                        Intrinsics.checkNotNullParameter(disposable, "disposable");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        function1.invoke(null);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(DistributionResp distributionResp) {
                        DistributionResp resp = distributionResp;
                        Intrinsics.checkNotNullParameter(resp, "resp");
                        DistributionData data = resp.getData();
                        if (data != null) {
                            ECMallSubsidyBootExecutor eCMallSubsidyBootExecutor = this;
                            Function1<String, Unit> function12 = function1;
                            String strLJFF = eCMallSubsidyBootExecutor.LJFF(data);
                            if (strLJFF != null && !StringsKt__StringsKt.isBlank(strLJFF)) {
                                function12.invoke(strLJFF);
                                return;
                            }
                        }
                        function1.invoke(null);
                    }
                });
            } else {
                Map<String, Object> mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("token", queryParameter));
                DistributionReportApi.LIZ.getClass();
                C614180NwD.LIZIZ.fetch(mapMapOf2).subscribeOn(Schedulers.io()).subscribe(new Observer<DistributionResp>() { // from class: X.0Nw9
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                        Intrinsics.checkNotNullParameter(disposable, "disposable");
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        function1.invoke(null);
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(DistributionResp distributionResp) {
                        DistributionResp resp = distributionResp;
                        Intrinsics.checkNotNullParameter(resp, "resp");
                        DistributionData data = resp.getData();
                        if (data != null) {
                            ECMallSubsidyBootExecutor eCMallSubsidyBootExecutor = this;
                            Function1<String, Unit> function12 = function1;
                            String strLJFF = eCMallSubsidyBootExecutor.LJFF(data);
                            if (strLJFF != null && !StringsKt__StringsKt.isBlank(strLJFF)) {
                                function12.invoke(strLJFF);
                                return;
                            }
                        }
                        function1.invoke(null);
                    }
                });
            }
            LIZLLL(ECMallSubsidyBootTiming.PRELOAD_SHORT_GECKO_START, null);
            ECMallSubsidyBootHelper.LIZ.getClass();
            List<String> shortLinkPreloadGeckoResource = ((TabKitDeeplinkPrefetchConfig) ECMallSubsidyBootHelper.LIZIZ.getValue()).getShortLinkPreloadGeckoResource();
            if (shortLinkPreloadGeckoResource == null) {
                shortLinkPreloadGeckoResource = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<T> it = shortLinkPreloadGeckoResource.iterator();
            while (it.hasNext()) {
                LIZJ((String) it.next());
            }
            LIZLLL(ECMallSubsidyBootTiming.PRELOAD_SHORT_GECKO_END, null);
        }
    }

    public final void LIZLLL(ECMallSubsidyBootTiming eCMallSubsidyBootTiming, String str) {
        JSONObject jSONObject = this.LIZ;
        String value = eCMallSubsidyBootTiming.getValue();
        if (str == null) {
            str = String.valueOf(System.currentTimeMillis());
        }
        jSONObject.putOpt(value, str);
    }
}
