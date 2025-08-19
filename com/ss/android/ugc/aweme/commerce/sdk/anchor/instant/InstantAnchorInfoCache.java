package com.ss.android.ugc.aweme.commerce.sdk.anchor.instant;

import X.C01X0;
import X.C1029030cmA;
import X.C1029610cn6;
import X.C1029630cn8;
import X.C407840FsB;
import X.C780860UdN;
import X.C781680Ueh;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.AnchorDetailResponse;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorInfoCache;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.model.InstantAnchorStoreResponse;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.model.SCENE;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0500000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class InstantAnchorInfoCache {
    public static Disposable LIZIZ;
    public static Disposable LIZJ;
    public static final Map<String, AnchorInfo> LIZ = new LinkedHashMap();
    public static final HashSet<String> LIZLLL = new HashSet<>();

    public static AnchorInfo LIZJ(String str) {
        if (ABManager.getInstance().getIntValue(true, "ec_instant_anchor_cache_opt", 31744, 1) == 1) {
            return (AnchorInfo) ((LinkedHashMap) LIZ).get(str);
        }
        return (AnchorInfo) ((LinkedHashMap) LIZ).getOrDefault(str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.commerce.sdk.anchor.AnchorDetailResponse r6, java.lang.String r7, kotlin.jvm.functions.Function0 r8, kotlin.jvm.functions.Function0 r9) {
        /*
            r5 = 0
            r4 = 1
            if (r7 == 0) goto L28
            int r0 = r7.length()
            if (r0 == 0) goto L28
            r0 = 0
        Lb:
            java.lang.String r2 = "InstantAnchorInfoCache"
            if (r0 == 0) goto L2a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleAnchorDetail itemId is "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.e(r2, r0)
            if (r8 == 0) goto L27
            r8.invoke()
        L27:
            return
        L28:
            r0 = 1
            goto Lb
        L2a:
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "ec_instant_anchor_cache_opt"
            r0 = 31744(0x7c00, float:4.4483E-41)
            int r0 = r3.getIntValue(r4, r1, r0, r4)
            if (r0 != r4) goto L39
            r5 = 1
        L39:
            r1 = 0
            if (r5 == 0) goto L6f
            X.01eZ r0 = r6.getData()
            if (r0 == 0) goto L64
            java.util.Map r0 = r0.LIZ()
            if (r0 == 0) goto L64
            java.lang.Object r1 = r0.get(r7)
        L4c:
            if (r1 == 0) goto L64
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = LIZJ(r7)
            if (r0 != 0) goto L5b
            if (r7 == 0) goto L5b
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.feed.model.AnchorInfo> r0 = com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorInfoCache.LIZ
            r0.put(r7, r1)
        L5b:
            if (r9 == 0) goto L64
            r9.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L6e
        L64:
            java.lang.String r0 = "handleAnchorDetail anchorInfo is null"
            com.ss.android.agilelogger.ALog.e(r2, r0)
            if (r8 == 0) goto L6e
            r8.invoke()
        L6e:
            return
        L6f:
            X.01eZ r0 = r6.getData()
            if (r0 == 0) goto L64
            java.util.Map r0 = r0.LIZ()
            if (r0 == 0) goto L64
            java.lang.Object r1 = r0.getOrDefault(r7, r1)
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorInfoCache.LIZLLL(com.ss.android.ugc.aweme.commerce.sdk.anchor.AnchorDetailResponse, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final com.ss.android.ugc.aweme.feed.model.Aweme r17, final android.view.View r18, final kotlin.jvm.functions.Function0 r19, final kotlin.jvm.functions.Function0 r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchor.instant.InstantAnchorInfoCache.LJ(com.ss.android.ugc.aweme.feed.model.Aweme, android.view.View, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }

    public static void LIZ(View view, C1029030cmA c1029030cmA, Aweme aweme, final Function0 function0, Function0 function02) throws JSONException {
        JSONObject jSONObject;
        String strLJ;
        String strLJII;
        Observable<InstantAnchorStoreResponse> observableFetchStoreList;
        Observable<InstantAnchorStoreResponse> observableSubscribeOn;
        Observable<InstantAnchorStoreResponse> observableObserveOn;
        AddressResult address$default;
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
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
            strLJII = null;
        }
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        final ALambdaS34S0500000_24 aLambdaS34S0500000_24 = new ALambdaS34S0500000_24(function0, (Function0<Unit>) jSONObject, (JSONObject) view, (View) aweme, (Aweme) function02, (Function0<Unit>) 2);
        ALog.i("InstantAnchorInfoCache", "开始请求地址和门店信息");
        if (strLJ != null && strLJ.length() != 0 && strLJII != null && strLJII.length() != 0 && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() != 0) {
            InstantAnchorApi.LIZ.getClass();
            InstantAnchorApi instantAnchorApi = C1029630cn8.LIZIZ;
            if (instantAnchorApi != null && (observableFetchStoreList = instantAnchorApi.fetchStoreList(new C407840FsB(SCENE.VIDEO_ANCHOR.getScene(), strLJII, strLJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null))) != null && (observableSubscribeOn = observableFetchStoreList.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new Observer<InstantAnchorStoreResponse>() { // from class: X.0cn5
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                        Disposable disposable = InstantAnchorInfoCache.LIZIZ;
                        if (disposable != null && !disposable.isDisposed()) {
                            disposable.dispose();
                        }
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                        InstantAnchorInfoCache.LIZIZ = d;
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getStoreList onError: ");
                        sb.append(e);
                        ALog.e("InstantAnchorInfoCache", StringBuilderCache.release(sb));
                        Function0<Unit> function03 = function0;
                        if (function03 != null) {
                            function03.invoke();
                        }
                        Disposable disposable = InstantAnchorInfoCache.LIZIZ;
                        if (disposable != null && !disposable.isDisposed()) {
                            disposable.dispose();
                        }
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(InstantAnchorStoreResponse instantAnchorStoreResponse) {
                        Function1<C319350CXa, Unit> function1;
                        InstantAnchorStoreResponse t2 = instantAnchorStoreResponse;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        C319350CXa data = t2.getData();
                        if (data != null && (function1 = aLambdaS34S0500000_24) != null) {
                            function1.invoke(data);
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                        Function0<Unit> function03 = function0;
                        ALog.e("InstantAnchorInfoCache", "getStoreList onNext: data is null");
                        if (function03 != null) {
                            function03.invoke();
                        }
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStoreList params error productId: ");
        sb.append(strLJ);
        sb.append(" shopId: ");
        sb.append(strLJII);
        sb.append(" address: ");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        ALog.e("InstantAnchorInfoCache", StringBuilderCache.release(sb));
        function0.invoke();
    }

    public static void LIZIZ(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, final Function1 function1, final Function0 function0) {
        Observable<AnchorDetailResponse> observableFetchAnchorDetail;
        Observable<AnchorDetailResponse> observableSubscribeOn;
        Observable<AnchorDetailResponse> observableObserveOn;
        ALog.i("InstantAnchorInfoCache", "开始请求锚点详细信息");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("address", str);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C781680Ueh(i, str7, new C780860UdN(i, str2), new C1029610cn6(str3, str4, str5, str6, str8)));
        InstantAnchorApi.LIZ.getClass();
        InstantAnchorApi instantAnchorApi = C1029630cn8.LIZIZ;
        if (instantAnchorApi != null && (observableFetchAnchorDetail = instantAnchorApi.fetchAnchorDetail(new C01X0(i, arrayList, linkedHashMap), AppContextManager.INSTANCE.getBussinessVersionName())) != null && (observableSubscribeOn = observableFetchAnchorDetail.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<AnchorDetailResponse>() { // from class: X.0cn3
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    Disposable disposable = InstantAnchorInfoCache.LIZJ;
                    if (disposable != null && !disposable.isDisposed()) {
                        disposable.dispose();
                    }
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    InstantAnchorInfoCache.LIZJ = d;
                }

                @Override // io.reactivex.Observer
                public final void onNext(AnchorDetailResponse t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Function1<AnchorDetailResponse, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(t2);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getAnchorDetail onError: ");
                    sb.append(e);
                    ALog.e("InstantAnchorInfoCache", StringBuilderCache.release(sb));
                    Disposable disposable = InstantAnchorInfoCache.LIZJ;
                    if (disposable != null && !disposable.isDisposed()) {
                        disposable.dispose();
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            });
        }
    }
}
