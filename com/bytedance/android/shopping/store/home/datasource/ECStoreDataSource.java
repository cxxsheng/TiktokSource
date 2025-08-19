package com.bytedance.android.shopping.store.home.datasource;

import X.C0NVJ;
import X.C0NVU;
import X.C598430NSk;
import X.C599500NWn;
import X.C599530NWq;
import X.C599580NWv;
import X.InterfaceC599590NWw;
import Y.AFunctionS447S0100000_14;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeConfig;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.moments.dto.ECStoreMomentResponse;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.internal.observers.FutureObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECStoreDataSource implements InterfaceC599590NWw {
    public static Observable LJIIJ(ECStoreParam storeParam) {
        Observable<ECStorePreloadInfoResponse> shopPreloadFrameInfo;
        Observable<R> map;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(storeParam.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJJJ();
        }
        C0NVJ.LIZ("/shop/preload/frame/info/", storeParam.getSecShopId());
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZJ;
        if (eCStoreApi != null && (shopPreloadFrameInfo = eCStoreApi.getShopPreloadFrameInfo(storeParam.getSecShopId(), (String) storeParam.getPassThroughParam("pass_through_api"), ECHybridGsonUtilKt.toJSONString(ECShopABSettings.LIZ.LIZJ()))) != null && (map = shopPreloadFrameInfo.map(new AFunctionS447S0100000_14(new ALambdaS898S0100000_14(storeParam, 284), 4))) != 0) {
            return map;
        }
        Observable observableError = Observable.error(new Throwable("getShopPreloadFrameInfo failed : network service not found"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public static Observable LJIIJJI(ECStoreParam storeParam) {
        Observable<ECStorePreloadInfoResponse> preloadInfo;
        Observable<R> map;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(storeParam.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            c599500NWnLIZ.LJIIJ();
        }
        C0NVJ.LIZ("/shop/preload/info/", storeParam.getSecShopId());
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
        if (eCStoreApi != null && (preloadInfo = eCStoreApi.getPreloadInfo(storeParam.getSecShopId(), storeParam.getTabId(), (String) storeParam.getPassThroughParam("pass_through_api"), storeParam.getEntranceLocation(), storeParam.getStoreSourcePage(), storeParam.getStoreGroupType(), storeParam.getFlagSupportNestedTab())) != null && (map = preloadInfo.map(new AFunctionS447S0100000_14(new ALambdaS898S0100000_14(storeParam, 285), 4))) != 0) {
            return map;
        }
        Observable observableError = Observable.error(new Throwable("getPreloadInfo failed : network service not found"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public final Observable<ECStorePreloadInfoResponse> LJI(ECStoreParam storeParam) {
        String secShopId;
        FutureObserver<ECStorePreloadInfoResponse> futureObserver;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Lazy<ECStoreDataFutureManager> lazy = ECStoreDataFutureManager.LJIIIIZZ;
        ECStoreDataFutureManager eCStoreDataFutureManagerLIZ = C599530NWq.LIZ();
        eCStoreDataFutureManagerLIZ.getClass();
        String secShopId2 = storeParam.getSecShopId();
        ECStoreParam eCStoreParam = eCStoreDataFutureManagerLIZ.LIZIZ;
        if (eCStoreParam != null) {
            secShopId = eCStoreParam.getSecShopId();
        } else {
            secShopId = null;
        }
        if (Intrinsics.areEqual(secShopId2, secShopId) && (futureObserver = eCStoreDataFutureManagerLIZ.LJII) != null && (!futureObserver.isCancelled())) {
            ECStoreDataFutureManager eCStoreDataFutureManagerLIZ2 = C599530NWq.LIZ();
            Observable<ECStorePreloadInfoResponse> observableFromFuture = Observable.fromFuture(eCStoreDataFutureManagerLIZ2.LJII);
            eCStoreDataFutureManagerLIZ2.LJII = null;
            Intrinsics.checkNotNullExpressionValue(observableFromFuture, "apply(...)");
            return observableFromFuture;
        }
        return LJIIJ(storeParam);
    }

    public final Observable<ECStorePreloadInfoResponse> LJII(ECStoreParam storeParam) {
        String secShopId;
        FutureObserver<ECStorePreloadInfoResponse> futureObserver;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Lazy<ECStoreDataFutureManager> lazy = ECStoreDataFutureManager.LJIIIIZZ;
        ECStoreDataFutureManager eCStoreDataFutureManagerLIZ = C599530NWq.LIZ();
        eCStoreDataFutureManagerLIZ.getClass();
        String secShopId2 = storeParam.getSecShopId();
        ECStoreParam eCStoreParam = eCStoreDataFutureManagerLIZ.LIZIZ;
        if (eCStoreParam != null) {
            secShopId = eCStoreParam.getSecShopId();
        } else {
            secShopId = null;
        }
        if (Intrinsics.areEqual(secShopId2, secShopId) && (futureObserver = eCStoreDataFutureManagerLIZ.LJ) != null && (!futureObserver.isCancelled())) {
            ECStoreDataFutureManager eCStoreDataFutureManagerLIZ2 = C599530NWq.LIZ();
            Observable<ECStorePreloadInfoResponse> observableFromFuture = Observable.fromFuture(eCStoreDataFutureManagerLIZ2.LJ);
            eCStoreDataFutureManagerLIZ2.LJ = null;
            Intrinsics.checkNotNullExpressionValue(observableFromFuture, "apply(...)");
            return observableFromFuture;
        }
        return LJIIJJI(storeParam);
    }

    public static Map LIZJ(Object obj) {
        boolean z;
        Object obj2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        String json = GsonUtil.toJson(obj);
        Object obj3 = null;
        if (!(!Intrinsics.areEqual(json, "{}"))) {
            json = null;
        }
        if (json != null && !StringsKt__StringsKt.isBlank(json)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(json, JsonObject.class);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                CharSequence charSequence = (CharSequence) entry.getKey();
                if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        String asString = ((JsonElement) entry.getValue()).getAsString();
                        if (asString != null && !StringsKt__StringsKt.isBlank(asString)) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (!(!z8)) {
                            asString = null;
                        }
                        if (asString != null) {
                            linkedHashMap.put(entry.getKey(), asString);
                        }
                    }
                }
                CharSequence charSequence2 = (CharSequence) entry.getKey();
                if (charSequence2 != null && !StringsKt__StringsKt.isBlank(charSequence2)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    JsonElement jsonElement2 = (JsonElement) entry.getValue();
                    if (jsonElement2 != null && jsonElement2.isJsonObject()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        String json2 = GsonUtil.toJson(entry.getValue());
                        if (json2 != null && !StringsKt__StringsKt.isBlank(json2)) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (!z5 && !Intrinsics.areEqual(json2, "{}")) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z6) {
                            json2 = null;
                        }
                        if (json2 != null) {
                            linkedHashMap.put(entry.getKey(), json2);
                        }
                    }
                }
            }
            boolean z9 = !linkedHashMap.isEmpty();
            Object obj4 = linkedHashMap;
            if (!z9) {
                obj4 = null;
            }
            Result.m1866constructorimpl(obj4);
            obj2 = obj4;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hom.dat3.ecs73", "con14maornu", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj2 = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj2)) {
            obj3 = obj2;
        }
        return (Map) obj3;
    }

    public static Observable LJFF(ECStoreParam storeParam, long j) {
        Observable<ECStoreMomentResponse> moments;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C0NVJ.LIZ("/shop/moments/", storeParam.getSecShopId());
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
        if (eCStoreApi == null || (moments = eCStoreApi.getMoments(storeParam.getSecShopId(), Long.valueOf(j), 20, storeParam.getSearchParams())) == null) {
            Observable observableError = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return moments;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.bytedance.android.shopping.store.home.entity.ECStoreHomeActivityResponse> LIZLLL(com.bytedance.android.shopping.store.home.api.ECStoreParam r15, java.lang.String r16) {
        /*
            r14 = this;
            java.lang.String r0 = "storeParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            java.lang.String r1 = r15.getSecShopId()
            java.lang.String r0 = "/shop/home/activity/"
            X.C0NVJ.LIZ(r0, r1)
            com.bytedance.android.shopping.store.settings.ECShopABSettings r2 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LIZ
            r2.getClass()
            boolean r0 = com.bytedance.android.shopping.store.settings.ECShopABSettings.LJFF()
            java.lang.String r12 = ""
            java.lang.String r1 = "pass_through_api"
            r13 = 0
            r10 = r16
            if (r0 == 0) goto L8b
            X.0NSk r0 = com.bytedance.android.shopping.store.home.api.ECStoreApi.LIZ
            r0.getClass()
            com.bytedance.android.shopping.store.home.api.ECStoreApi r3 = X.C598430NSk.LIZIZ
            if (r3 == 0) goto L7a
            java.lang.String r4 = r15.getSecShopId()
            X.0NWx r0 = com.bytedance.android.shopping.store.home.entity.ECStoreActivityConfig.Companion
            r0.getClass()
            com.bytedance.android.shopping.store.home.entity.ECStoreActivityConfig r0 = X.C599600NWx.LIZ(r15)
            java.util.Map r5 = LIZJ(r0)
            if (r5 != 0) goto L41
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
        L41:
            java.lang.Object r6 = r15.getPassThroughParam(r1)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r7 = r15.getExtraSchema()
            com.bytedance.android.ec.store.common.param.ProductBasicRequestParam r0 = r15.getProductBasicRequestParam()
            java.lang.String r8 = r0.getCustomIds()
            com.bytedance.android.ec.store.common.param.ProductBasicRequestParam r0 = r15.getProductBasicRequestParam()
            java.lang.Integer r9 = r0.getCustomIdType()
            java.util.Map r0 = r2.LIZJ()
            java.lang.String r11 = com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt.toJSONString(r0)
            java.lang.String r0 = r15.getMarketInfo()
            if (r0 == 0) goto L6a
            r12 = r0
        L6a:
            com.bytedance.android.marketing.sdk.api.IMarketingServiceV2 r0 = com.bytedance.android.marketing.sdk.api.ECMarketingSDK.LIZIZ()
            if (r0 == 0) goto L74
            java.lang.String r13 = r0.LIZIZ()
        L74:
            io.reactivex.Observable r1 = r3.getHomeActivityByPost(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L78:
            if (r1 != 0) goto L8a
        L7a:
            java.lang.Throwable r1 = new java.lang.Throwable
            java.lang.String r0 = "getHomeActivity failed : network service not found"
            r1.<init>(r0)
            io.reactivex.Observable r1 = io.reactivex.Observable.error(r1)
            java.lang.String r0 = "error(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L8a:
            return r1
        L8b:
            X.0NSk r0 = com.bytedance.android.shopping.store.home.api.ECStoreApi.LIZ
            r0.getClass()
            com.bytedance.android.shopping.store.home.api.ECStoreApi r3 = X.C598430NSk.LIZIZ
            if (r3 == 0) goto L7a
            java.lang.String r4 = r15.getSecShopId()
            X.0NWx r0 = com.bytedance.android.shopping.store.home.entity.ECStoreActivityConfig.Companion
            r0.getClass()
            com.bytedance.android.shopping.store.home.entity.ECStoreActivityConfig r0 = X.C599600NWx.LIZ(r15)
            java.util.Map r5 = LIZJ(r0)
            java.lang.Object r6 = r15.getPassThroughParam(r1)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r7 = r15.getExtraSchema()
            com.bytedance.android.ec.store.common.param.ProductBasicRequestParam r0 = r15.getProductBasicRequestParam()
            java.lang.String r8 = r0.getCustomIds()
            com.bytedance.android.ec.store.common.param.ProductBasicRequestParam r0 = r15.getProductBasicRequestParam()
            java.lang.Integer r9 = r0.getCustomIdType()
            java.util.Map r0 = r2.LIZJ()
            java.lang.String r11 = com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt.toJSONString(r0)
            java.lang.String r0 = r15.getMarketInfo()
            if (r0 == 0) goto Lce
            r12 = r0
        Lce:
            com.bytedance.android.marketing.sdk.api.IMarketingServiceV2 r0 = com.bytedance.android.marketing.sdk.api.ECMarketingSDK.LIZIZ()
            if (r0 == 0) goto Ld8
            java.lang.String r13 = r0.LIZIZ()
        Ld8:
            io.reactivex.Observable r1 = r3.postHomeActivity(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto L78
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource.LIZLLL(com.bytedance.android.shopping.store.home.api.ECStoreParam, java.lang.String):io.reactivex.Observable");
    }

    public static Observable LJ(ECStoreParam storeParam, String path, Map extraParams) {
        Observable<ECShopHeadInfoBlock> homeBlock;
        Observable<R> map;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        ECStoreHomeConfig.Companion.getClass();
        Map mapLIZJ = LIZJ(C599580NWv.LIZ(storeParam));
        if (mapLIZJ == null) {
            mapLIZJ = MapsKt__MapsKt.emptyMap();
        }
        Map mapPlus = MapsKt__MapsKt.plus(mapLIZJ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("sec_shop_id", storeParam.getSecShopId())));
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZJ;
        if (eCStoreApi != null && (homeBlock = eCStoreApi.getHomeBlock(path, ECHybridGsonUtilKt.toJSONString(mapPlus), (String) storeParam.getPassThroughParam("pass_through_api"), ECHybridGsonUtilKt.toJSONString(ECShopABSettings.LIZ.LIZJ()), extraParams, "", null)) != null && (map = homeBlock.map(new AFunctionS447S0100000_14(AFLambdaS368S0000000_14.get$arr$(140), 4))) != 0) {
            return map;
        }
        Observable observableError = Observable.error(new Throwable("getLiveTabHomeInfo failed : network service not found"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8  */
    @Override // X.InterfaceC599590NWw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit> LIZ(com.bytedance.android.shopping.store.home.api.ECStoreParam r17, int r18, java.lang.String r19) {
        /*
            r16 = this;
            java.lang.String r0 = "storeParam"
            r3 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "path"
            r2 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.Lazy<com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager> r0 = com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager.LIZJ
            com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager r8 = X.C598980NUn.LIZ()
            r8.getClass()
            com.bytedance.android.shopping.store.home.preload.data.ECStoreTabKitAPIDataCacheManager r6 = r8.LIZLLL()
            java.lang.String r5 = com.bytedance.android.shopping.store.router.ShopHelper.LIZLLL(r3)
            r6.getClass()
            java.lang.String r0 = "uniqueId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.util.LruCache<java.lang.String, kotlin.Triple<com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit, java.lang.Long, com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig>> r0 = r6.LIZLLL
            java.lang.Object r4 = r0.get(r5)
            kotlin.Triple r4 = (kotlin.Triple) r4
            r12 = 0
            if (r4 == 0) goto L7f
            java.lang.Object r0 = r4.getThird()
            com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig r0 = (com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig) r0
            com.bytedance.android.ec.model.entity.ShopAPIPreloadType r0 = r0.getPreloadType()
            r3.setApiPreloadType(r0)
            java.lang.Object r0 = r4.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            java.lang.Object r7 = r4.getThird()
            com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig r7 = (com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig) r7
            boolean r0 = com.bytedance.android.shopping.store.home.preload.data.ECStoreTabKitAPIDataCacheManager.LIZ(r0, r7)
            if (r0 != 0) goto L91
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r1 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            boolean r0 = r1.isDebug()
            if (r0 != 0) goto L63
            boolean r0 = r1.isLocalTest()
            if (r0 == 0) goto L70
        L63:
            com.bytedance.android.ec.sdk.helper.ECLocalError r9 = com.bytedance.android.ec.sdk.helper.ECLocalError.INSTANCE
            java.lang.String r10 = "EC_STORE_TAB_KIT_API_DATA_CACHE_MANAGER_TOAST"
            java.lang.String r11 = "preload tab success | ai | valid"
            r14 = 12
            r13 = r12
            r15 = r12
            com.bytedance.android.ec.sdk.helper.ECLocalError.i$default(r9, r10, r11, r12, r13, r14, r15)
        L70:
            com.bytedance.android.shopping.store.home.preload.data.AIPreloadType r0 = com.bytedance.android.shopping.store.home.preload.data.AIPreloadType.AI_PRELOAD_SUCCESS
            r3.setTabAIPreloadType(r0)
            java.lang.Object r0 = r4.getFirst()
            io.reactivex.Observable r1 = io.reactivex.Observable.just(r0)
            if (r1 != 0) goto Ld0
        L7f:
            com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager r0 = r8.LJ()
            boolean r0 = r0.LIZIZ(r3)
            if (r0 == 0) goto Lc8
            com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager r3 = r8.LJ()
            java.lang.Object r2 = r3.LJI
            monitor-enter(r2)
            goto Lb7
        L91:
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r1 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            boolean r0 = r1.isDebug()
            if (r0 != 0) goto L9f
            boolean r0 = r1.isLocalTest()
            if (r0 == 0) goto Lac
        L9f:
            com.bytedance.android.ec.sdk.helper.ECLocalError r9 = com.bytedance.android.ec.sdk.helper.ECLocalError.INSTANCE
            java.lang.String r10 = "EC_STORE_TAB_KIT_API_DATA_CACHE_MANAGER_TOAST"
            java.lang.String r11 = "preload tab success | ai | invalid"
            r14 = 12
            r13 = r12
            r15 = r12
            com.bytedance.android.ec.sdk.helper.ECLocalError.i$default(r9, r10, r11, r12, r13, r14, r15)
        Lac:
            com.bytedance.android.shopping.store.home.preload.data.AIPreloadType r0 = com.bytedance.android.shopping.store.home.preload.data.AIPreloadType.AI_PRELOAD_EXPIRED
            r3.setTabAIPreloadType(r0)
            android.util.LruCache<java.lang.String, kotlin.Triple<com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit, java.lang.Long, com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig>> r0 = r6.LIZLLL
            r0.remove(r5)
            goto L7f
        Lb7:
            io.reactivex.internal.observers.FutureObserver<com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit> r0 = r3.LJFF     // Catch: java.lang.Throwable -> Lc5
            io.reactivex.Observable r1 = io.reactivex.Observable.fromFuture(r0)     // Catch: java.lang.Throwable -> Lc5
            r3.LJFF = r12     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r0 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Lc5
            goto Lcf
        Lc5:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        Lc8:
            r0 = r18
            io.reactivex.Observable r1 = LJIIIZ(r3, r0, r2)
            return r1
        Lcf:
            monitor-exit(r2)
        Ld0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource.LIZ(com.bytedance.android.shopping.store.home.api.ECStoreParam, int, java.lang.String):io.reactivex.Observable");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
    @Override // X.InterfaceC599590NWw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock> LIZIZ(com.bytedance.android.shopping.store.home.api.ECStoreParam r17, int r18, java.lang.String r19) {
        /*
            r16 = this;
            java.lang.String r0 = "storeParam"
            r1 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "path"
            r2 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.Lazy<com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager> r0 = com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager.LIZJ
            com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager r8 = X.C598980NUn.LIZ()
            r8.getClass()
            com.bytedance.android.shopping.store.home.preload.data.ECStoreTabKitAPIDataCacheManager r7 = r8.LIZLLL()
            java.lang.String r6 = com.bytedance.android.shopping.store.router.ShopHelper.LIZLLL(r1)
            r7.getClass()
            java.lang.String r0 = "uniqueId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.util.LruCache<java.lang.String, kotlin.Triple<com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock, java.lang.Long, com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig>> r0 = r7.LIZJ
            java.lang.Object r5 = r0.get(r6)
            kotlin.Triple r5 = (kotlin.Triple) r5
            r12 = 0
            if (r5 == 0) goto L72
            java.lang.Object r0 = r5.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            java.lang.Object r0 = r5.getThird()
            com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig r0 = (com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig) r0
            boolean r0 = com.bytedance.android.shopping.store.home.preload.data.ECStoreTabKitAPIDataCacheManager.LIZ(r3, r0)
            if (r0 != 0) goto L84
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r3 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            boolean r0 = r3.isDebug()
            if (r0 != 0) goto L56
            boolean r0 = r3.isLocalTest()
            if (r0 == 0) goto L63
        L56:
            com.bytedance.android.ec.sdk.helper.ECLocalError r9 = com.bytedance.android.ec.sdk.helper.ECLocalError.INSTANCE
            java.lang.String r10 = "EC_STORE_TAB_KIT_API_DATA_CACHE_MANAGER_TOAST"
            java.lang.String r11 = "preload info success | ai | valid"
            r14 = 12
            r13 = r12
            r15 = r12
            com.bytedance.android.ec.sdk.helper.ECLocalError.i$default(r9, r10, r11, r12, r13, r14, r15)
        L63:
            com.bytedance.android.shopping.store.home.preload.data.AIPreloadType r0 = com.bytedance.android.shopping.store.home.preload.data.AIPreloadType.AI_PRELOAD_SUCCESS
            r1.setInfoAIPreloadType(r0)
            java.lang.Object r0 = r5.getFirst()
            io.reactivex.Observable r3 = io.reactivex.Observable.just(r0)
            if (r3 != 0) goto Lc2
        L72:
            com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager r0 = r8.LJ()
            boolean r0 = r0.LIZ(r1)
            if (r0 == 0) goto Lbc
            com.bytedance.android.shopping.store.home.preload.data.ECStoreDataFutureManager r4 = r8.LJ()
            java.lang.Object r2 = r4.LIZLLL
            monitor-enter(r2)
            goto Laa
        L84:
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r3 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            boolean r0 = r3.isDebug()
            if (r0 != 0) goto L92
            boolean r0 = r3.isLocalTest()
            if (r0 == 0) goto L9f
        L92:
            com.bytedance.android.ec.sdk.helper.ECLocalError r9 = com.bytedance.android.ec.sdk.helper.ECLocalError.INSTANCE
            java.lang.String r10 = "EC_STORE_TAB_KIT_API_DATA_CACHE_MANAGER_TOAST"
            java.lang.String r11 = "preload info success | ai | invalid"
            r14 = 12
            r13 = r12
            r15 = r12
            com.bytedance.android.ec.sdk.helper.ECLocalError.i$default(r9, r10, r11, r12, r13, r14, r15)
        L9f:
            com.bytedance.android.shopping.store.home.preload.data.AIPreloadType r0 = com.bytedance.android.shopping.store.home.preload.data.AIPreloadType.AI_PRELOAD_EXPIRED
            r1.setInfoAIPreloadType(r0)
            android.util.LruCache<java.lang.String, kotlin.Triple<com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock, java.lang.Long, com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig>> r0 = r7.LIZJ
            r0.remove(r6)
            goto L72
        Laa:
            io.reactivex.internal.observers.FutureObserver<com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock> r0 = r4.LIZJ     // Catch: java.lang.Throwable -> Lb9
            io.reactivex.Observable r3 = io.reactivex.Observable.fromFuture(r0)     // Catch: java.lang.Throwable -> Lb9
            r4.LIZJ = r12     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r0 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> Lb9
            monitor-exit(r2)
            goto Lc2
        Lb9:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        Lbc:
            r0 = r18
            io.reactivex.Observable r3 = LJIIIIZZ(r1, r0, r2)
        Lc2:
            kotlin.jvm.internal.ALambdaS898S0100000_14 r2 = new kotlin.jvm.internal.ALambdaS898S0100000_14
            r0 = 281(0x119, float:3.94E-43)
            r2.<init>(r1, r0)
            Y.AFunctionS447S0100000_14 r1 = new Y.AFunctionS447S0100000_14
            r0 = 4
            r1.<init>(r2, r0)
            io.reactivex.Observable r1 = r3.map(r1)
            java.lang.String r0 = "map(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource.LIZIZ(com.bytedance.android.shopping.store.home.api.ECStoreParam, int, java.lang.String):io.reactivex.Observable");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.Observable LJIIIIZZ(com.bytedance.android.shopping.store.home.api.ECStoreParam r11, int r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource.LJIIIIZZ(com.bytedance.android.shopping.store.home.api.ECStoreParam, int, java.lang.String):io.reactivex.Observable");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.Observable LJIIIZ(com.bytedance.android.shopping.store.home.api.ECStoreParam r19, int r20, java.lang.String r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource.LJIIIZ(com.bytedance.android.shopping.store.home.api.ECStoreParam, int, java.lang.String):io.reactivex.Observable");
    }
}
