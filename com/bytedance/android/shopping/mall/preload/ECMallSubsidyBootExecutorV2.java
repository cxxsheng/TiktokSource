package com.bytedance.android.shopping.mall.preload;

import X.C603520Nf1;
import X.C614170NwC;
import X.C614180NwD;
import Y.AConsumerS101S0100000_14;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.mall.preload.DistributionData;
import com.bytedance.android.shopping.mall.preload.DistributionResp;
import com.bytedance.android.shopping.mall.preload.ECMallSubsidyBootExecutorV2;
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
import java.util.UUID;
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
public final class ECMallSubsidyBootExecutorV2 {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public final JSONObject LJIIIIZZ;

    public final Map<String, String> LIZ() {
        Uri uri = Uri.parse(this.LJFF);
        String queryParameter = uri.getQueryParameter("ecom_cf_report");
        String queryParameter2 = uri.getQueryParameter("ecom_cf_track");
        if (queryParameter != null && !StringsKt__StringsKt.isBlank(queryParameter) && queryParameter2 != null && queryParameter2.length() != 0) {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("ecom_cf_report", queryParameter), TuplesKt.to("ecom_cf_track", queryParameter2));
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final void LJFF() {
        try {
            LIZJ();
            ECMallSubsidyBootHelper eCMallSubsidyBootHelper = ECMallSubsidyBootHelper.LIZ;
            String str = this.LJFF;
            String str2 = this.LJ;
            boolean z = this.LIZJ;
            eCMallSubsidyBootHelper.getClass();
            ECMallSubsidyBootHelper.LJIIIIZZ(str, str2, z);
            if (this.LIZJ) {
                LJ(ECMallSubsidyBootTiming.REQUEST_FROM, "mall_deeplink");
                LJ(ECMallSubsidyBootTiming.TASK_START_TIME, null);
                LIZIZ(new ALambdaS42S0100100_14(this, System.currentTimeMillis(), 3));
            } else {
                ECMallSubsidyBootHelper.LJIIJ(this.LJFF, this.LJ, this.LJI, this.LIZIZ);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZJ() {
        Object objCreateFailure;
        Object value;
        Object value2;
        String str = this.LIZIZ;
        boolean z = true;
        boolean zBooleanValue = false;
        String str2 = "0";
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    this.LIZJ = false;
                    break;
                }
                break;
            case 49:
                if (str.equals(ProfileManager.VERSION)) {
                    String str3 = this.LIZ;
                    this.LJ = str3;
                    ECMallSubsidyBootHelper.LIZ.getClass();
                    if (str3 != null) {
                        if (ECMallSubsidyBootHelper.LJII(str3) <= 0) {
                            z = false;
                        }
                        zBooleanValue = z;
                    }
                    this.LIZJ = zBooleanValue;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    this.LJFF = this.LIZ;
                    ECMallSubsidyBootHelper.LIZ.getClass();
                    if (C603520Nf1.LIZJ() <= 0 && !((TabKitDeeplinkPrefetchConfig) ECMallSubsidyBootHelper.LIZIZ.getValue()).getEnableCFShortLinkTransform()) {
                        z = false;
                    }
                    this.LIZJ = z;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    String str4 = this.LIZ;
                    this.LJ = str4;
                    ECMallSubsidyBootHelper.LIZ.getClass();
                    if (str4 != null) {
                        try {
                            Object hostSettings = 0;
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_enable_na_redirect_prefetch", hostSettings, true)) == null) {
                                    value2 = hostSettings;
                                }
                                hostSettings = OptSettingManager.getHostSettings("ec_enable_na_redirect_prefetch", value2, hostSettings);
                            } else {
                                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_enable_na_redirect_prefetch", hostSettings, true)) != null) {
                                    hostSettings = value;
                                }
                            }
                            if (((Number) hostSettings).intValue() <= 0 || ECMallSubsidyBootHelper.LJI(str4) <= 0) {
                                z = false;
                            }
                            objCreateFailure = Boolean.valueOf(z);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm1", "enableNaRedirect", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        Boolean bool = (Boolean) objCreateFailure;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    this.LIZJ = zBooleanValue;
                    break;
                }
                break;
        }
        ECMallSubsidyBootTiming eCMallSubsidyBootTiming = ECMallSubsidyBootTiming.SHORT_LINK;
        if (Intrinsics.areEqual(this.LIZIZ, "2")) {
            str2 = ProfileManager.VERSION;
        }
        LJ(eCMallSubsidyBootTiming, str2);
        LJ(ECMallSubsidyBootTiming.LINK_TYPE, this.LIZIZ);
        ECMallSubsidyBootTiming eCMallSubsidyBootTiming2 = ECMallSubsidyBootTiming.BOOT_TYPE;
        ECMallSubsidyBootHelper.LIZ.getClass();
        LJ(eCMallSubsidyBootTiming2, ECMallSubsidyBootHelper.LIZJ());
        LJ(ECMallSubsidyBootTiming.BOOT_TIME, ECMallSubsidyBootHelper.LJFF());
    }

    public static void LIZLLL(String str) {
        Observable<Boolean> liveInitObservable;
        Observable<Boolean> observableSubscribeOn;
        ECSdk eCSdk = ECSdk.INSTANCE;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iEShoppingHostService.registerExternalBrowserService();
        }
        IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) eCSdk.getService(IEShoppingHostService.class);
        if (iEShoppingHostService2 != null && (liveInitObservable = iEShoppingHostService2.getLiveInitObservable()) != null && (observableSubscribeOn = liveInitObservable.subscribeOn(Schedulers.io())) != null) {
            observableSubscribeOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS65S1000000_14(str, 4), 42));
        }
    }

    public final String LJI(DistributionData distributionData) {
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
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm4", "tra2sc", "java/lang/Throwable", ProfileManager.VERSION);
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
        if (!Intrinsics.areEqual(this.LIZIZ, "2")) {
            function1.invoke(this.LJ);
            return;
        }
        Uri uri = Uri.parse(this.LJFF);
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
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.pre1.ecm4", "gmalur", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Map<String, Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("abtest", 1), TuplesKt.to("token", queryParameter), TuplesKt.to("distribution_type", queryParameter3));
            DistributionApi.LIZ.getClass();
            C614170NwC.LIZIZ.fetch(mapMapOf).subscribeOn(Schedulers.io()).subscribe(new Observer<DistributionResp>() { // from class: X.0NwA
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
                        ECMallSubsidyBootExecutorV2 eCMallSubsidyBootExecutorV2 = this;
                        Function1<String, Unit> function12 = function1;
                        String strLJI = eCMallSubsidyBootExecutorV2.LJI(data);
                        if (strLJI != null && !StringsKt__StringsKt.isBlank(strLJI)) {
                            function12.invoke(strLJI);
                            return;
                        }
                    }
                    function1.invoke(null);
                }
            });
        } else {
            Map<String, Object> mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("token", queryParameter));
            DistributionReportApi.LIZ.getClass();
            C614180NwD.LIZIZ.fetch(mapMapOf2).subscribeOn(Schedulers.io()).subscribe(new Observer<DistributionResp>() { // from class: X.0NwB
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
                        ECMallSubsidyBootExecutorV2 eCMallSubsidyBootExecutorV2 = this;
                        Function1<String, Unit> function12 = function1;
                        String strLJI = eCMallSubsidyBootExecutorV2.LJI(data);
                        if (strLJI != null && !StringsKt__StringsKt.isBlank(strLJI)) {
                            function12.invoke(strLJI);
                            return;
                        }
                    }
                    function1.invoke(null);
                }
            });
        }
        LJ(ECMallSubsidyBootTiming.PRELOAD_SHORT_GECKO_START, null);
        ECMallSubsidyBootHelper.LIZ.getClass();
        List<String> shortLinkPreloadGeckoResource = ((TabKitDeeplinkPrefetchConfig) ECMallSubsidyBootHelper.LIZIZ.getValue()).getShortLinkPreloadGeckoResource();
        if (shortLinkPreloadGeckoResource == null) {
            shortLinkPreloadGeckoResource = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<T> it = shortLinkPreloadGeckoResource.iterator();
        while (it.hasNext()) {
            LIZLLL((String) it.next());
        }
        LJ(ECMallSubsidyBootTiming.PRELOAD_SHORT_GECKO_END, null);
    }

    public final void LJ(ECMallSubsidyBootTiming eCMallSubsidyBootTiming, String str) {
        JSONObject jSONObject = this.LJIIIIZZ;
        String value = eCMallSubsidyBootTiming.getValue();
        if (str == null) {
            str = String.valueOf(System.currentTimeMillis());
        }
        jSONObject.putOpt(value, str);
    }

    public ECMallSubsidyBootExecutorV2(String str, String linkType) {
        Intrinsics.checkNotNullParameter(linkType, "linkType");
        this.LIZ = str;
        this.LIZIZ = linkType;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZLLL = string;
        this.LJIIIIZZ = new JSONObject();
    }
}
