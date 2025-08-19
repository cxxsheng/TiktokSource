package com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout;

import X.C01X0;
import X.C1029030cmA;
import X.C1029610cn6;
import X.C1029630cn8;
import X.C407840FsB;
import X.C426801eZ;
import X.C780860UdN;
import X.C781680Ueh;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.AnchorDetailResponse;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.ECFoodTakeoutAnchorCache;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.UpdateFailReason;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.BizType;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorApi;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.model.InstantAnchorStoreResponse;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.model.SCENE;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS34S0500000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ECFoodTakeoutAnchorCache {
    public static final Map<String, AnchorInfo> LIZ = new LinkedHashMap();

    public static String LIZJ(SsResponse ssResponse) {
        int size = ssResponse.headers().size();
        for (int i = 0; i < size; i++) {
            Header header = ssResponse.headers().get(i);
            if (TextUtils.equals(header.getName(), "x-tt-logid")) {
                String value = header.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return value;
            }
        }
        return "";
    }

    public static void LIZLLL(SsResponse ssResponse, String str, Function0 function0, Function2 function2) {
        Map<String, AnchorInfo> mapLIZ;
        AnchorInfo anchorInfo;
        if (str != null) {
            String strLIZJ = LIZJ(ssResponse);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the logId  query anchor is ");
            sb.append(strLIZJ);
            ALog.i("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb));
            AnchorDetailResponse anchorDetailResponse = (AnchorDetailResponse) ssResponse.body();
            if (anchorDetailResponse == null) {
                function2.invoke(UpdateFailReason.UPDATE_ANCHOR_RESP_DATA_NULL, strLIZJ);
                return;
            }
            C426801eZ data = anchorDetailResponse.getData();
            if (data != null && (mapLIZ = data.LIZ()) != null && (anchorInfo = mapLIZ.get(str)) != null) {
                LIZ.put(str, anchorInfo);
                function0.invoke();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("the anchorInfo extra is ");
                sb2.append(anchorInfo.getExtra());
                ALog.d("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb2));
                return;
            }
            function2.invoke(UpdateFailReason.UPDATE_ANCHOR_RESP_INVALID, strLIZJ);
            return;
        }
        function2.invoke(UpdateFailReason.AID_IS_INVALID, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final com.ss.android.ugc.aweme.feed.model.Aweme r16, final android.view.View r17, final kotlin.jvm.functions.Function0 r18, final kotlin.jvm.functions.Function2 r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.ECFoodTakeoutAnchorCache.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, android.view.View, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2):void");
    }

    public static void LIZ(View view, C1029030cmA c1029030cmA, Aweme aweme, Function0 function0, final Function2 function2) throws JSONException {
        JSONObject jSONObject;
        String strLJ;
        Observable<SsResponse<InstantAnchorStoreResponse>> observableSubscribeOn;
        Observable<SsResponse<InstantAnchorStoreResponse>> observableObserveOn;
        AddressResult address$default;
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        String strLJII = null;
        if (iAddressService != null && (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, view, null, 0, 6, null)) != null) {
            jSONObject = address$default.toJSONObject(true, null, null);
        } else {
            jSONObject = null;
        }
        if (c1029030cmA != null) {
            strLJ = c1029030cmA.LJ();
            strLJII = c1029030cmA.LJII();
        } else {
            strLJ = null;
        }
        String strValueOf = String.valueOf(jSONObject);
        final ALambdaS34S0500000_24 aLambdaS34S0500000_24 = new ALambdaS34S0500000_24(jSONObject, (JSONObject) view, (View) aweme, (Aweme) function0, (Function0<Unit>) function2, (Function2<? super UpdateFailReason, ? super String, Unit>) 1);
        if (!TextUtils.isEmpty(strLJ) && !TextUtils.isEmpty(strLJII) && !TextUtils.isEmpty(strValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get store list request address ");
            sb.append(strValueOf);
            ALog.d("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb));
            InstantAnchorApi.LIZ.getClass();
            InstantAnchorApi instantAnchorApi = C1029630cn8.LIZIZ;
            if (instantAnchorApi != null) {
                Observable<SsResponse<InstantAnchorStoreResponse>> observableFetchStoreListSsRsp = instantAnchorApi.fetchStoreListSsRsp(new C407840FsB(SCENE.VIDEO_ANCHOR.getScene(), strLJII, strLJ, strValueOf, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(BizType.FoodTakeout.getScene()))));
                if (observableFetchStoreListSsRsp != null && (observableSubscribeOn = observableFetchStoreListSsRsp.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    observableObserveOn.subscribe(new Observer<SsResponse<InstantAnchorStoreResponse>>() { // from class: X.0cn4
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            function2.invoke(UpdateFailReason.GET_STORE_LIST_REQUEST_FAIL, "");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("getStoreList onError e: ");
                            sb2.append(e);
                            ALog.e("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb2));
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(SsResponse<InstantAnchorStoreResponse> ssResponse) {
                            SsResponse<InstantAnchorStoreResponse> resp = ssResponse;
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            InstantAnchorStoreResponse instantAnchorStoreResponseBody = resp.body();
                            String strLIZJ = ECFoodTakeoutAnchorCache.LIZJ(resp);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("the logId lbs  is ");
                            sb2.append(strLIZJ);
                            ALog.i("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb2));
                            if (instantAnchorStoreResponseBody != null && instantAnchorStoreResponseBody.getData() != null) {
                                List<C1029620cn7> listLIZIZ = instantAnchorStoreResponseBody.getData().LIZIZ();
                                if (listLIZIZ != null && listLIZIZ.isEmpty()) {
                                    function2.invoke(UpdateFailReason.GET_STORE_LIST_RESP_LIST_EMPTY, strLIZJ);
                                    return;
                                } else {
                                    aLambdaS34S0500000_24.invoke(instantAnchorStoreResponseBody.getData());
                                    return;
                                }
                            }
                            function2.invoke(UpdateFailReason.GET_STORE_LIST_RESP_DATA_NULL, strLIZJ);
                            ALog.e("ECFoodTakeoutAnchorCache", "getStoreList data null");
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("the productId ");
        sb2.append(strLJ);
        sb2.append(" shopId ");
        sb2.append(strLJII);
        sb2.append(" address ");
        sb2.append(strValueOf);
        ALog.e("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb2));
        function2.invoke(UpdateFailReason.GET_STORE_LIST_PARAMS_INVALID, "");
    }

    public static void LIZIZ(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, final Function1 function1, final Function2 function2) {
        Observable<SsResponse<AnchorDetailResponse>> observableFetchAnchorDetailSsRsp;
        Observable<SsResponse<AnchorDetailResponse>> observableSubscribeOn;
        Observable<SsResponse<AnchorDetailResponse>> observableObserveOn;
        ALog.i("ECFoodTakeoutAnchorCache", "begin to request anchor info");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("address", str);
        }
        if (TextUtils.isEmpty(str7)) {
            function2.invoke(UpdateFailReason.AID_IS_INVALID, "");
            return;
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C781680Ueh(i, str7, new C780860UdN(i, str2), new C1029610cn6(str3, str4, str5, str6, str8)));
        InstantAnchorApi.LIZ.getClass();
        InstantAnchorApi instantAnchorApi = C1029630cn8.LIZIZ;
        if (instantAnchorApi != null && (observableFetchAnchorDetailSsRsp = instantAnchorApi.fetchAnchorDetailSsRsp(new C01X0(i, listMutableListOf, linkedHashMap), AppContextManager.INSTANCE.getBussinessVersionName())) != null && (observableSubscribeOn = observableFetchAnchorDetailSsRsp.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<SsResponse<AnchorDetailResponse>>() { // from class: X.0cn2
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onNext(SsResponse<AnchorDetailResponse> resp) {
                    Intrinsics.checkNotNullParameter(resp, "resp");
                    Function1<SsResponse<AnchorDetailResponse>, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(resp);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getAnchorDetail onError: ");
                    sb.append(e);
                    ALog.e("ECFoodTakeoutAnchorCache", StringBuilderCache.release(sb));
                    Function2<UpdateFailReason, String, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(UpdateFailReason.UPDATE_ANCHOR_REQUEST_FAIL, "");
                    }
                }
            });
        }
    }
}
