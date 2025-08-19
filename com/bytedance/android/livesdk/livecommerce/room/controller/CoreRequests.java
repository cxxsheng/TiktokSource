package com.bytedance.android.livesdk.livecommerce.room.controller;

import X.C0OSA;
import X.C0OSS;
import X.C0OVA;
import X.C0OWH;
import X.C0OY9;
import X.C0OYD;
import X.C0UVQ;
import X.C15Z6;
import X.C1902370zUm;
import X.C1902510zV0;
import X.C20282614Ht;
import X.C20596615bt;
import X.C2345161GkJ;
import X.C2345171GkK;
import X.C351320DjD;
import X.C620970OHc;
import X.C624970OWm;
import X.InterfaceC1445140nbJ;
import X.InterfaceC1902420zUr;
import X.InterfaceC19884712kM;
import X.InterfaceC623690ORo;
import Y.AConsumerS124S0100000_37;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.apt.IECAPTService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.model.response.ECPromotionCheckResponse;
import com.bytedance.android.ec.model.response.LivePromotionBargainResponse;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.network.response.ECEditCartResponse;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFlashPermissionInfoResponse;
import com.bytedance.android.livesdk.livecommerce.network.response.ECFlashResponse;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdk.livecommerce.room.host.network.LiveCommerceApi;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class CoreRequests {
    public static final CompositeDisposable LIZ = new CompositeDisposable();

    public static void LJI(InterfaceC1902420zUr observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        String str = C0OY9.LIZ;
        final String str2 = C0OYD.LJJIJ;
        C0OY9.LIZIZ(str2, new InterfaceC19884712kM<ECFlashResponse>() { // from class: X.0OYP
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<ECFlashResponse> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(str2, filterNullArrayList), ECFlashResponse.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new CoreRequests$queryFlashAuth$1(observer), 19), new AConsumerS124S0100000_37((Function1) new CoreRequests$queryFlashAuth$2(observer), 19));
    }

    public static void LJII(C15Z6 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0OY9.LIZIZ("/live/seller/flash/get_permission_info/", new InterfaceC19884712kM<ECFlashPermissionInfoResponse>() { // from class: X.0OYN
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<ECFlashPermissionInfoResponse> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL("/live/seller/flash/get_permission_info/", filterNullArrayList), ECFlashPermissionInfoResponse.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new CoreRequests$queryFlashPermissionInfo$1(observer), 19), new AConsumerS124S0100000_37((Function1) new CoreRequests$queryFlashPermissionInfo$2(observer), 19));
    }

    public static void LJIIJJI(final String event, final Function1 callback) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0OY9.LIZIZ("https://growth.ecombdapi.com/aweme_lite/growth/user_action_report", new InterfaceC19884712kM<C20282614Ht>() { // from class: X.0OYL
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C20282614Ht> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("event", event));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL("https://growth.ecombdapi.com/aweme_lite/growth/user_action_report", filterNullArrayList), C20282614Ht.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS899S0100000_15(callback, (Function1<? super InterfaceC1445140nbJ, Unit>) 721), 19), new AConsumerS124S0100000_37((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests$reportUserAction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                if (th2 != null) {
                    ECExceptionMonitor.ensureNotReachHere(th2);
                    callback.invoke(Boolean.FALSE);
                }
                return Unit.INSTANCE;
            }
        }, 19));
    }

    public static Disposable LJIIIZ(final String str, final String str2, C1902370zUm c1902370zUm) {
        return C0OY9.LIZIZ("https://ecom.snssdk.com/live/ecom/small_window/", new InterfaceC19884712kM<C0UVQ>() { // from class: X.0OYO
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C0UVQ> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884812kN.LIZ("room_id", str));
                filterNullArrayList.add(C19884812kN.LIZ("author_id", str2));
                Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                SsResponse<String> ssResponseLJ = C0OY9.LJ("https://ecom.snssdk.com/live/ecom/small_window/", filterNullArrayList);
                return C0OY9.LIZJ((ECApiData) C0OY9.LJII(ssResponseLJ, C0UVQ.class), mapLIZ, ssResponseLJ);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c1902370zUm, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 79), 19), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c1902370zUm, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 80), 19));
    }

    public static void LJIIJ(final String str, C0OVA c0ova, final int i) {
        String str2;
        String str3 = C0OY9.LIZ;
        if (C624970OWm.LJII()) {
            str2 = C0OYD.LJJI;
        } else {
            str2 = C0OYD.LJJ;
        }
        LIZ.add(C0OY9.LIZIZ(str2, new InterfaceC19884712kM<C620970OHc>() { // from class: X.0OXP
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C620970OHc> execute() {
                ECPromotionCampaign eCPromotionCampaign;
                IECAPTService iECAPTService;
                if (C624970OWm.LJII()) {
                    FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                    C0OV6 c0ov6LJJIJIL = C0OV6.LJJIJIL();
                    filterNullArrayList.add(C19884912kO.LIZ("promotion_ids", str));
                    filterNullArrayList.add(C19884912kO.LIZ("use_new_price", String.valueOf(1)));
                    filterNullArrayList.add(C19884912kO.LIZ("author_open_id", c0ov6LJJIJIL.LJJJJI()));
                    filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", c0ov6LJJIJIL.LJJJJIZL()));
                    filterNullArrayList.add(C19884912kO.LIZ("room_id", c0ov6LJJIJIL.LJJJJJL()));
                    filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", c0ov6LJJIJIL.LJJIIZI()));
                    filterNullArrayList.add(C19884912kO.LIZ("request_status", String.valueOf(i)));
                    Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                    SsResponse ssResponseLJI = C0OY9.LJI(C0OYD.LJJI, filterNullArrayList);
                    return C0OY9.LIZJ((ECApiData) C0OY9.LJII(ssResponseLJI, C620970OHc.class), mapLIZ, ssResponseLJI);
                }
                FilterNullArrayList filterNullArrayList2 = new FilterNullArrayList();
                C0OV6 c0ov6LJJIJIL2 = C0OV6.LJJIJIL();
                filterNullArrayList2.add(C19884912kO.LIZ("promotion_ids", str));
                filterNullArrayList2.add(C19884912kO.LIZ("use_new_price", String.valueOf(1)));
                filterNullArrayList2.add(C19884912kO.LIZ("author_id", c0ov6LJJIJIL2.LJJJJI()));
                filterNullArrayList2.add(C19884912kO.LIZ("sec_author_id", c0ov6LJJIJIL2.LJJJJIZL()));
                filterNullArrayList2.add(C19884912kO.LIZ("room_id", c0ov6LJJIJIL2.LJJJJJL()));
                filterNullArrayList2.add(C19884912kO.LIZ("request_status", String.valueOf(i)));
                Map<String, String> mapLIZ2 = C19884412kJ.LIZ(filterNullArrayList2);
                String str4 = C0OYD.LJJ;
                SsResponse<String> ssResponseLJ = C0OY9.LJ(str4, filterNullArrayList2);
                C620970OHc c620970OHc = (C620970OHc) C0OY9.LJII(ssResponseLJ, C620970OHc.class);
                if (c620970OHc != null) {
                    try {
                        String logId = c620970OHc.getLogId();
                        if (c620970OHc.a.size() == 1 && (eCPromotionCampaign = c620970OHc.a.get(0)) != null && (iECAPTService = (IECAPTService) ECSdk.INSTANCE.getService(IECAPTService.class)) != null) {
                            String str5 = eCPromotionCampaign.promotionId;
                            if (logId == null) {
                                logId = "";
                            }
                            iECAPTService.record(new C347620DdF(str4, str5, logId, null, null, null, null));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.n.ECNetworkAPI$17", "exe", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
                return C0OY9.LIZJ(c620970OHc, mapLIZ2, ssResponseLJ);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c0ova, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 81), 19), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c0ova, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 82), 19)));
    }

    public static void LJIIL(final String str, final String str2, final String str3, C2345161GkJ c2345161GkJ) {
        String str4 = C0OY9.LIZ;
        C0OY9.LIZIZ(C0OYD.LJJJ, new InterfaceC19884712kM<C2345171GkK>() { // from class: X.0OYI
            public final /* synthetic */ String LIZ = "5";
            public final /* synthetic */ String LIZIZ = "";
            public final /* synthetic */ String LIZJ = "";

            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C2345171GkK> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("bizID", this.LIZ));
                filterNullArrayList.add(C19884912kO.LIZ("uniqueID", this.LIZIZ));
                filterNullArrayList.add(C19884912kO.LIZ("extraParams", this.LIZJ));
                filterNullArrayList.add(C19884912kO.LIZ("taskMetaID", str));
                filterNullArrayList.add(C19884912kO.LIZ("taskItemID", str2));
                filterNullArrayList.add(C19884912kO.LIZ(Scene.SCENE_SERVICE, str3));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LJFF(C0OYD.LJJJ, filterNullArrayList), C2345171GkK.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c2345161GkJ, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 83), 19), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c2345161GkJ, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 84), 19));
    }

    public static void LIZLLL(final String url, final String roomId, final Map map, InterfaceC1902420zUr interfaceC1902420zUr) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        LIZ.add(C0OY9.LIZIZ(url, new InterfaceC19884712kM<C1902510zV0>() { // from class: X.0OYH
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C1902510zV0> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("room_id", roomId));
                for (Map.Entry entry : map.entrySet()) {
                    filterNullArrayList.add(C19884912kO.LIZ((String) entry.getKey(), (String) entry.getValue()));
                }
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LJFF(url, filterNullArrayList), C1902510zV0.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(interfaceC1902420zUr, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 73), 19), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(interfaceC1902420zUr, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 74), 19)));
    }

    public static void LJ(final String str, final String str2, final String str3, final int i, InterfaceC1902420zUr interfaceC1902420zUr) {
        String str4 = C0OY9.LIZ;
        final String strLIZ = C0OY9.LIZ(C0OYD.LJIJJ);
        C0OY9.LIZIZ(strLIZ, new InterfaceC19884712kM<C20596615bt>() { // from class: X.0OYJ
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<C20596615bt> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str));
                filterNullArrayList.add(C19884912kO.LIZ("author_id", str2));
                filterNullArrayList.add(C19884912kO.LIZ("enter_from", str3));
                filterNullArrayList.add(C19884912kO.LIZ("page", String.valueOf(i)));
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(strLIZ, filterNullArrayList), C20596615bt.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS926S0100000_42(interfaceC1902420zUr, (InterfaceC1902420zUr<C20596615bt>) 6), 19), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(interfaceC1902420zUr, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 75), 19));
    }

    public static void LIZIZ(final String str, final List paramList, final JSONObject editRequestBody, C351320DjD apiObserver, InterfaceC623690ORo interfaceC623690ORo) {
        Intrinsics.checkNotNullParameter(paramList, "paramList");
        Intrinsics.checkNotNullParameter(editRequestBody, "editRequestBody");
        Intrinsics.checkNotNullParameter(apiObserver, "apiObserver");
        Disposable disposableSubscribe = C0OY9.LIZIZ(str, new InterfaceC19884712kM<ECEditCartResponse>() { // from class: X.12kI
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<ECEditCartResponse> execute() throws JSONException {
                String url;
                String str2 = str;
                String str3 = "";
                if (str2 != null && str2.trim() != "") {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("https://ec.snssdk.com");
                    sb.append(str);
                    url = StringBuilderCache.release(sb);
                } else {
                    url = "https://ec.snssdk.com/cart/edit_new";
                }
                Map<String, String> mapLIZ = C19884412kJ.LIZ(paramList);
                List<C19884512kK> paramList2 = paramList;
                JSONObject paramBody = editRequestBody;
                C0OYE.LIZ(url, paramList2);
                C2214511Bf4.LIZIZ(url, "post", paramList2);
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(paramList2, "paramList");
                Intrinsics.checkNotNullParameter(paramBody, "paramBody");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("ecom_sdk_version", String.valueOf(39600));
                if (!paramList2.isEmpty()) {
                    for (C19884512kK c19884512kK : paramList2) {
                        linkedHashMap.put(c19884512kK.a, c19884512kK.b);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator<String> itKeys = paramBody.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        linkedHashSet.add(next);
                    }
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    try {
                        if (!linkedHashSet.contains(entry.getKey())) {
                            paramBody.put((String) entry.getKey(), entry.getValue());
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.hos.n.ecn10", "exepojbo", "org/json/JSONException", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                    }
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(paramBody);
                LiveCommerceApi.LIZ.getClass();
                LiveCommerceApi liveCommerceApiLIZ = C19884112kG.LIZ();
                if (liveCommerceApiLIZ != null) {
                    MediaType mediaType = MediaType.parse("application/json");
                    if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                        str3 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    }
                    SsResponse<String> ssResponseExecute = liveCommerceApiLIZ.postBody(url, RequestBody.create(mediaType, str3)).execute();
                    Intrinsics.checkNotNull(ssResponseExecute);
                    C2214511Bf4.LIZ(ssResponseExecute, url);
                    String strBody = ssResponseExecute.body();
                    if (strBody != null && strBody.length() != 0) {
                        return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, strBody, ECEditCartResponse.class), mapLIZ, null);
                    }
                    throw new IllegalArgumentException("response body is null or empty");
                }
                throw new IllegalArgumentException("LiveCommerceApi INSTANCE is null");
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(apiObserver, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 69), 19), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(apiObserver, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 70), 19));
        if (interfaceC623690ORo != null) {
            Intrinsics.checkNotNull(disposableSubscribe);
            interfaceC623690ORo.add(disposableSubscribe);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIIZZ(final String str, final String str2, final String str3, final String str4, InterfaceC1902420zUr apiObserver) {
        final String str5;
        Observable observableLIZIZ;
        Intrinsics.checkNotNullParameter(apiObserver, "apiObserver");
        ECEventUtilsV2.LIZ.getClass();
        final String strLJ = ECEventUtilsV2.LJ("live_list_card");
        final int iLIZ = C0OWH.LIZ(str3, str4);
        final int i = -1;
        final boolean z = true;
        final boolean z2 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (!TextUtils.isEmpty("")) {
            String str6 = C0OY9.LIZ;
            observableLIZIZ = C0OY9.LIZIZ(C0OYD.LJIIL, new InterfaceC19884712kM<ECPromotionList>() { // from class: X.0OYC
                public final /* synthetic */ String LJ = "";

                @Override // X.InterfaceC19884712kM
                public final C21386718g2<ECPromotionList> execute() {
                    String str7;
                    if (C624970OWm.LJII()) {
                        FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                        filterNullArrayList.add(C19884912kO.LIZ("author_open_id", str));
                        filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str2));
                        filterNullArrayList.add(C19884912kO.LIZ("room_id", str3));
                        filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", str4));
                        filterNullArrayList.add(C19884912kO.LIZ("meta_id", this.LJ));
                        filterNullArrayList.add(C19884912kO.LIZ("entrance_info", strLJ));
                        Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                        ECPromotionList eCPromotionList = (ECPromotionList) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(C0OYD.LJIILIIL, filterNullArrayList), ECPromotionList.class);
                        if (eCPromotionList != null) {
                            C0OP7.LJIILIIL(eCPromotionList.f6829t, eCPromotionList.d);
                        }
                        return C0OY9.LIZJ(eCPromotionList, mapLIZ, null);
                    }
                    FilterNullArrayList filterNullArrayList2 = new FilterNullArrayList();
                    filterNullArrayList2.add(C19884912kO.LIZ("author_id", str));
                    filterNullArrayList2.add(C19884912kO.LIZ("sec_author_id", str2));
                    filterNullArrayList2.add(C19884912kO.LIZ("room_id", str3));
                    filterNullArrayList2.add(C19884912kO.LIZ("room_unique_key", str4));
                    filterNullArrayList2.add(C19884912kO.LIZ("meta_id", this.LJ));
                    filterNullArrayList2.add(C19884912kO.LIZ("entrance_info", strLJ));
                    Map<String, String> mapLIZ2 = C19884412kJ.LIZ(filterNullArrayList2);
                    ECPromotionList eCPromotionList2 = (ECPromotionList) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL(C0OYD.LJIIL, filterNullArrayList2), ECPromotionList.class);
                    C1912900zll c1912900zll = eCPromotionList2.q;
                    if (c1912900zll != null && (str7 = c1912900zll.LJ) != null) {
                        C0OP7.LJIIL(str7, eCPromotionList2.d);
                    }
                    return C0OY9.LIZJ(eCPromotionList2, mapLIZ2, null);
                }
            });
            Intrinsics.checkNotNull(observableLIZIZ);
        } else {
            String str7 = C0OY9.LIZ;
            if (!TextUtils.isEmpty(str3) && PromotionListController.LJZL(str3, str4).LJJIJIL()) {
                if (C624970OWm.LJII()) {
                    str5 = C0OYD.LJ;
                } else {
                    str5 = C0OYD.LIZIZ;
                }
            } else {
                str5 = C0OYD.LIZJ;
            }
            final Object[] objArr3 = objArr2 == true ? 1 : 0;
            final Object[] objArr4 = objArr == true ? 1 : 0;
            observableLIZIZ = C0OY9.LIZIZ(str5, new InterfaceC19884712kM<ECPromotionList>(z2, str3, str4, str, str2, strLJ, z, i, objArr3, objArr4, iLIZ, str5) { // from class: X.0OYB
                public final /* synthetic */ boolean LIZ;
                public final /* synthetic */ String LIZIZ;
                public final /* synthetic */ String LIZJ;
                public final /* synthetic */ String LIZLLL;
                public final /* synthetic */ String LJ;
                public final /* synthetic */ String LJFF;
                public final /* synthetic */ boolean LJI;
                public final /* synthetic */ int LJII;
                public final /* synthetic */ boolean LJIIIIZZ = false;
                public final /* synthetic */ int LJIIIZ;
                public final /* synthetic */ boolean LJIIJ;
                public final /* synthetic */ int LJIIJJI;

                /* JADX WARN: Removed duplicated region for block: B:56:0x01db  */
                @Override // X.InterfaceC19884712kM
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C21386718g2<com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionList> execute() {
                    /*
                        Method dump skipped, instructions count: 497
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0OYB.execute():X.18g2");
                }
            });
            Intrinsics.checkNotNull(observableLIZIZ);
        }
        LIZ.add(observableLIZIZ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(apiObserver, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 77), 19), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(apiObserver, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 78), 19)));
    }

    public static void LIZJ(final String str, final String str2, final String str3, final String str4, String str5, C0OSS c0oss, InterfaceC623690ORo interfaceC623690ORo) {
        final String strRelease;
        String str6 = C0OY9.LIZ;
        if (TextUtils.isEmpty(str5)) {
            strRelease = C0OYD.LJJIIZI;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0OYD.LIZ);
            sb.append(str5);
            strRelease = StringBuilderCache.release(sb);
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECNetworkAPI");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("postBargainInstant path: ");
        sb2.append(strRelease);
        eCLoggerTag.i(StringBuilderCache.release(sb2));
        Disposable disposableSubscribe = C0OY9.LIZIZ(strRelease, new InterfaceC19884712kM<LivePromotionBargainResponse>() { // from class: X.0OXn
            @Override // X.InterfaceC19884712kM
            public final C21386718g2<LivePromotionBargainResponse> execute() {
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.add(C19884912kO.LIZ("room_id", str));
                filterNullArrayList.add(C19884912kO.LIZ("promotion_id", str2));
                if (C624970OWm.LJII()) {
                    filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str4));
                } else {
                    filterNullArrayList.add(C19884912kO.LIZ("author_id", str3));
                }
                return C0OY9.LIZJ((ECApiData) C0OY9.LJII(C0OY9.LJI(strRelease, filterNullArrayList), LivePromotionBargainResponse.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c0oss, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 71), 19), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c0oss, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 72), 19));
        if (interfaceC623690ORo != null) {
            Intrinsics.checkNotNull(disposableSubscribe);
            interfaceC623690ORo.add(disposableSubscribe);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, X.InterfaceC1902420zUr r21) {
        /*
            r10 = 0
            com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2 r0 = com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2.LIZ
            r0.getClass()
            java.lang.String r8 = com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2.LIZ(r19)
            r14 = 0
            r7 = r18
            r6 = r17
            r5 = r16
            r9 = r20
            r4 = r15
            r11 = r10
            r12 = r10
            r13 = r10
            r15 = r14
            r16 = r10
            r17 = r14
            io.reactivex.Observable r1 = X.C0OY9.LJIIIZ(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS167S1100000_42 r1 = new kotlin.jvm.internal.ALambdaS167S1100000_42
            r0 = 0
            r5 = r21
            r1.<init>(r9, r5, r0)
            Y.AConsumerS124S0100000_37 r3 = new Y.AConsumerS124S0100000_37
            r0 = 19
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS921S0100000_37 r2 = new kotlin.jvm.internal.ALambdaS921S0100000_37
            r0 = 76
            r2.<init>(r5, r0)
            Y.AConsumerS124S0100000_37 r1 = new Y.AConsumerS124S0100000_37
            r0 = 19
            r1.<init>(r2, r0)
            r4.subscribe(r3, r1)
            X.0OVC r2 = new X.0OVC
            r2.<init>()
            X.0OWG r0 = X.C623840OSd.LIZIZ(r6, r7)
            if (r0 == 0) goto L63
            boolean r0 = r0.isDialogShowing()
            r1 = 1
            if (r0 != r1) goto L63
        L5a:
            java.lang.String r0 = "list_is_show"
            r2.LIZIZ(r1, r0)
            r2.LJII()
            return
        L63:
            r1 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests.LJFF(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, X.0zUr):void");
    }

    public static void LIZ(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final int i, String str8, String str9, Integer num, final int i2, C0OSA c0osa, InterfaceC623690ORo interfaceC623690ORo, final int i3, final int i4, String str10, final int i5, final int i6, final boolean z, final int i7, final String str11, final Map map) {
        final int iIntValue;
        String strRelease;
        final String strLJ = str8;
        if (strLJ == null) {
            ECEventUtilsV2.LIZ.getClass();
            strLJ = ECEventUtilsV2.LJ(str9);
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        String str12 = C0OY9.LIZ;
        if (TextUtils.isEmpty(str10)) {
            strRelease = C0OYD.LJJIIZ;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0OYD.LIZ);
            sb.append(str10);
            strRelease = StringBuilderCache.release(sb);
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECNetwrokAPI");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkPromotion path: ");
        sb2.append(strRelease);
        eCLoggerTag.i(StringBuilderCache.release(sb2));
        final String str13 = strRelease;
        Disposable disposableSubscribe = C0OY9.LIZIZ(strRelease, new InterfaceC19884712kM<ECPromotionCheckResponse>() { // from class: X.0OXO
            public final /* synthetic */ String LJIJJ = null;

            @Override // X.InterfaceC19884712kM
            public final C21386718g2<ECPromotionCheckResponse> execute() {
                if (C624970OWm.LJII()) {
                    FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                    filterNullArrayList.add(C19884912kO.LIZ("promotion_id", str6));
                    filterNullArrayList.add(C19884912kO.LIZ("product_id", str7));
                    filterNullArrayList.add(C19884912kO.LIZ("status", String.valueOf(i)));
                    filterNullArrayList.add(C19884912kO.LIZ("room_id", str3));
                    filterNullArrayList.add(C19884912kO.LIZ("room_unique_key", str4));
                    filterNullArrayList.add(C19884912kO.LIZ("container_room_id", str5));
                    filterNullArrayList.add(C19884912kO.LIZ("author_open_id", str));
                    filterNullArrayList.add(C19884912kO.LIZ("sec_author_id", str2));
                    filterNullArrayList.add(C19884912kO.LIZ("entrance_info", strLJ));
                    filterNullArrayList.add(C19884912kO.LIZ("page_init_timestamp", String.valueOf(System.currentTimeMillis())));
                    filterNullArrayList.add(C19884912kO.LIZ("opt_entrance_info", ProfileManager.VERSION));
                    filterNullArrayList.add(C19884912kO.LIZ("click_type", String.valueOf(i6)));
                    filterNullArrayList.add(C19884912kO.LIZ("source_page", String.valueOf(i2)));
                    filterNullArrayList.add(C19884912kO.LIZ("click_enter_from", String.valueOf(iIntValue)));
                    filterNullArrayList.add(C19884912kO.LIZ("use_promotion_v2", String.valueOf(z)));
                    filterNullArrayList.add(C19884912kO.LIZ("check_callback", str11));
                    int i8 = i3;
                    if (i8 > 0) {
                        filterNullArrayList.add(C19884912kO.LIZ("request_scene", String.valueOf(i8)));
                    }
                    filterNullArrayList.add(C19884912kO.LIZ("combo_num", String.valueOf(i5)));
                    return C0OY9.LIZJ((ECApiData) C0OY9.LJII(C0OY9.LJ(str13, filterNullArrayList), ECPromotionCheckResponse.class), C19884412kJ.LIZ(filterNullArrayList), null);
                }
                FilterNullArrayList filterNullArrayList2 = new FilterNullArrayList();
                filterNullArrayList2.add(C19884912kO.LIZ("promotion_id", str6));
                filterNullArrayList2.add(C19884912kO.LIZ("product_id", str7));
                filterNullArrayList2.add(C19884912kO.LIZ("status", String.valueOf(i)));
                filterNullArrayList2.add(C19884912kO.LIZ("room_id", str3));
                filterNullArrayList2.add(C19884912kO.LIZ("room_unique_key", str4));
                filterNullArrayList2.add(C19884912kO.LIZ("container_room_id", str5));
                filterNullArrayList2.add(C19884912kO.LIZ("author_id", str));
                filterNullArrayList2.add(C19884912kO.LIZ("sec_author_id", str2));
                filterNullArrayList2.add(C19884912kO.LIZ("entrance_info", strLJ));
                filterNullArrayList2.add(C19884912kO.LIZ("page_init_timestamp", String.valueOf(System.currentTimeMillis())));
                filterNullArrayList2.add(C19884912kO.LIZ("click_enter_from", String.valueOf(iIntValue)));
                filterNullArrayList2.add(C19884912kO.LIZ("opt_entrance_info", ProfileManager.VERSION));
                filterNullArrayList2.add(C19884912kO.LIZ("click_type", String.valueOf(i6)));
                filterNullArrayList2.add(C19884912kO.LIZ("use_promotion_v2", String.valueOf(z)));
                filterNullArrayList2.add(C19884912kO.LIZ("enable_schema_opt", String.valueOf(i7)));
                filterNullArrayList2.add(C19884912kO.LIZ("check_callback", str11));
                Map map2 = map;
                if (map2 != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        filterNullArrayList2.add(C19884912kO.LIZ((String) entry.getKey(), (String) entry.getValue()));
                    }
                }
                int i9 = i3;
                if (i9 > 0) {
                    filterNullArrayList2.add(C19884912kO.LIZ("request_scene", String.valueOf(i9)));
                }
                int i10 = i2;
                if (i10 > 0) {
                    filterNullArrayList2.add(C19884912kO.LIZ("source_page", String.valueOf(i10)));
                }
                filterNullArrayList2.add(C19884912kO.LIZ("height_percent", String.valueOf(i4)));
                String str14 = this.LJIJJ;
                if (str14 != null && !str14.isEmpty()) {
                    filterNullArrayList2.add(C19884912kO.LIZ("order_mask_alpha", this.LJIJJ));
                }
                filterNullArrayList2.add(C19884912kO.LIZ("combo_num", String.valueOf(i5)));
                filterNullArrayList2.add(C19884912kO.LIZ("enable_ab_opt", String.valueOf(EComABUtils.enableListAbOpt())));
                Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList2);
                ECPromotionCheckResponse eCPromotionCheckResponse = (ECPromotionCheckResponse) C0OY9.LJII(C0OY9.LJ(str13, filterNullArrayList2), ECPromotionCheckResponse.class);
                try {
                    IECAPTService iECAPTService = (IECAPTService) ECSdk.INSTANCE.getService(IECAPTService.class);
                    if (iECAPTService != null && eCPromotionCheckResponse != null) {
                        String logId = eCPromotionCheckResponse.getLogId();
                        String str15 = str13;
                        String str16 = str6;
                        if (logId == null) {
                            logId = "";
                        }
                        iECAPTService.record(new C347620DdF(str15, str16, logId, null, eCPromotionCheckResponse.getOrderUrl(), C19871112iA.LIZ.toJson(eCPromotionCheckResponse.getJumpDestination()), null));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.n.ECNetworkAPI$27", "exe", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
                return C0OY9.LIZJ(eCPromotionCheckResponse, mapLIZ, null);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c0osa, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 67), 19), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(c0osa, (InterfaceC1902420zUr<ECPromotionCheckResponse>) 68), 19));
        if (interfaceC623690ORo != null) {
            Intrinsics.checkNotNull(disposableSubscribe);
            interfaceC623690ORo.add(disposableSubscribe);
        }
    }
}
