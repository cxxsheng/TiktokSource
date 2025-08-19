package com.ss.android.ugc.aweme.bizmodule.fullfeed.preload;

import X.C1002310c54;
import X.C1002590c5W;
import X.C2226908hE;
import X.C2401111IsM;
import X.C547560LSt;
import X.C976390bPG;
import X.C982570bZE;
import X.C988360biZ;
import X.C993910brW;
import X.C993920brX;
import X.C999430c0Q;
import X.InterfaceC994440bsN;
import Y.AConsumerS110S0100000_23;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.experiment.NearbyVideoPreloadSetting;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingApi;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedApi;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS49S0210000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyFeedPreloadManager implements IAccountService.ILoginOrLogoutListener {
    public static long A;
    public static String B;
    public static String C;
    public static String D;
    public static boolean E;
    public static Disposable F;
    public static Disposable G;
    public static Disposable H;
    public static volatile boolean I;

    /* renamed from: J, reason: collision with root package name */
    public static volatile boolean f8755J;
    public static boolean K;
    public static Disposable j;
    public static volatile boolean k;
    public static long l;

    /* renamed from: m, reason: collision with root package name */
    public static Aweme f8756m;
    public static int o;
    public static volatile boolean p;
    public static int q;
    public static volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public static volatile boolean f8757t;
    public static volatile boolean u;
    public static volatile NearbyFeedItemList v;
    public static volatile NearbySettingResponse x;
    public static boolean y;
    public static boolean z;
    public static final NearbyFeedPreloadManager a = new NearbyFeedPreloadManager();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(366));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(358));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(360));
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(361));
    public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(364));
    public static final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(362));
    public static final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(363));
    public static final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(365));
    public static final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(359));
    public static volatile String r = "";
    public static final ConcurrentHashSet<String> w = new ConcurrentHashSet<>();
    public static final NearbyPageType L = NearbyPageType.TAB_NEARBY;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "NearbyFeedPreloadManager";
    }

    public static int LIZLLL() {
        return ((Number) e.getValue()).intValue();
    }

    public final void LIZJ() {
        k = false;
        y = false;
        z = false;
        f8756m = null;
        A = 0L;
        v = null;
        w.clear();
        x = null;
    }

    public final void LJII() {
        Disposable disposable;
        Disposable disposable2 = j;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = j) != null) {
            disposable.dispose();
        }
    }

    public static void LJFF() {
        Disposable disposable;
        Disposable disposable2 = j;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = j) != null) {
            disposable.dispose();
        }
        j = Observable.timer(((Number) i.getValue()).intValue(), TimeUnit.MILLISECONDS).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(167), 36));
    }

    public static C2226908hE LJIIIIZZ(UrlModel urlModel) {
        if (urlModel != null) {
            return new C2226908hE(urlModel.getUri(), urlModel.getUrlList());
        }
        return new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
    }

    public static boolean LIZ(String str) throws JSONException {
        boolean z2;
        if (p || !I || !MainPageExperimentServiceImpl.LJI().LJFF()) {
            return false;
        }
        String str2 = B;
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            LJ("current city null", null, str, false);
            return false;
        }
        if (!C988360biZ.LIZJ(NearbyPageType.TAB_NEARBY)) {
            return true;
        }
        LJ("nearby already create", null, str, false);
        return false;
    }

    public final void LIZIZ(String str) {
        List<Aweme> items;
        List<Aweme> items2;
        if (str != null && str.length() != 0 && w.contains(str) && !C988360biZ.LIZJ(NearbyPageType.TAB_NEARBY)) {
            NearbyFeedItemList nearbyFeedItemList = v;
            if (nearbyFeedItemList != null && (items2 = nearbyFeedItemList.getItems()) != null) {
                Iterator<Aweme> it = items2.iterator();
                while (it.hasNext()) {
                    Aweme next = it.next();
                    if (StringUtilsKt.isNonNullOrEmpty(next.getAid()) && Intrinsics.areEqual(next.getAid(), str)) {
                        it.remove();
                    }
                }
            }
            w.remove(str);
            NearbyFeedItemList nearbyFeedItemList2 = v;
            if (nearbyFeedItemList2 == null || (items = nearbyFeedItemList2.getItems()) == null || items.size() <= 0) {
                v = null;
                r = "for aweme delete";
            }
        }
    }

    public final void LJI(int i2) {
        Boolean boolValueOf;
        Observable observableJust;
        Disposable disposable;
        Disposable disposable2 = H;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = H) != null) {
            disposable.dispose();
        }
        LJII();
        LIZJ();
        o++;
        E = SimpleLocationHelper.Companion.isLocationEnabled();
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_HOME_PAGE);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        Observable<NearbyFeedItemList> observableFetchNearbyFeed = NearbyFeedApi.LIZIZ.fetchNearbyFeed(3, B, ComplianceServiceProvider.teenModeService().getContentFilterFlag(), 8, E ? 1 : 0, ((Number) d.getValue()).intValue(), mapLIZ);
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        InterfaceC994440bsN interfaceC994440bsNLIZIZ = C1002590c5W.LIZIZ(nearbyPageType);
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType2 = L;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType2);
        Observable<NearbySettingResponse> observableFetchNearbySetting = null;
        if (nearbyPageConfigLIZ != null) {
            boolValueOf = Boolean.valueOf(nearbyPageConfigLIZ.needRequestDiamond());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C547560LSt.LIZLLL(boolValueOf, true);
        boolean zZ7 = C2401111IsM.LIZIZ.z7();
        if (zLIZLLL) {
            C993910brW c993910brWLIZ = C993920brX.LIZ(new ALambdaS49S0210000_23(nearbyPageType, interfaceC994440bsNLIZIZ, zZ7, 1));
            Map<String, String> mapLIZ2 = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_DIAMOND);
            if (mapLIZ2 == null) {
                mapLIZ2 = new LinkedHashMap<>();
            }
            observableFetchNearbySetting = NearbySettingApi.LIZIZ.fetchNearbySetting(c993910brWLIZ.LJJIJIIJI(), mapLIZ2);
        }
        D = B;
        q = i2;
        if (observableFetchNearbySetting != null) {
            observableJust = Observable.mergeDelayError(observableFetchNearbyFeed, observableFetchNearbySetting);
        } else {
            observableJust = Observable.just(observableFetchNearbyFeed);
        }
        observableJust.subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).doOnDispose(new Action() { // from class: X.0bsj
            @Override // io.reactivex.functions.Action
            public final void run() throws JSONException {
                NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                NearbyFeedPreloadManager.LJ("cancel by other request: ", NearbyFeedPreloadManager.B, null, false);
            }
        }).subscribe(new Observer<Object>() { // from class: X.0bse
            @Override // io.reactivex.Observer
            public final void onComplete() throws JSONException {
                if (NearbyFeedPreloadManager.y && NearbyFeedPreloadManager.z) {
                    NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                    NearbyFeedPreloadManager.r = "";
                    NearbyFeedPreloadManager.LJ(null, NearbyFeedPreloadManager.B, null, true);
                } else if (!NearbyFeedPreloadManager.y) {
                    NearbyFeedPreloadManager nearbyFeedPreloadManager2 = NearbyFeedPreloadManager.a;
                    NearbyFeedPreloadManager.LJ("fetch feed error item empty ", NearbyFeedPreloadManager.B, null, false);
                }
                NearbyFeedPreloadManager nearbyFeedPreloadManager3 = NearbyFeedPreloadManager.a;
                if (((Boolean) NearbyFeedPreloadManager.h.getValue()).booleanValue() && NearbyFeedPreloadManager.o < NearbyFeedPreloadManager.LIZLLL()) {
                    NearbyFeedPreloadManager.LJFF();
                }
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable3) {
                Intrinsics.checkNotNullParameter(disposable3, "disposable");
                NearbyFeedPreloadManager.H = disposable3;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable error) throws JSONException {
                Intrinsics.checkNotNullParameter(error, "error");
                if (!NearbyFeedPreloadManager.y && !NearbyFeedPreloadManager.z) {
                    NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                    NearbyFeedPreloadManager.LJ("fetch all error: ", NearbyFeedPreloadManager.B, null, false);
                } else if (!NearbyFeedPreloadManager.y) {
                    NearbyFeedPreloadManager nearbyFeedPreloadManager2 = NearbyFeedPreloadManager.a;
                    NearbyFeedPreloadManager.LJ("fetch feed error: ", NearbyFeedPreloadManager.B, null, false);
                } else if (!NearbyFeedPreloadManager.z) {
                    NearbyFeedPreloadManager nearbyFeedPreloadManager3 = NearbyFeedPreloadManager.a;
                    NearbyFeedPreloadManager.LJ("fetch setting error: ", NearbyFeedPreloadManager.B, null, false);
                }
                NearbyFeedPreloadManager nearbyFeedPreloadManager4 = NearbyFeedPreloadManager.a;
                if (((Boolean) NearbyFeedPreloadManager.h.getValue()).booleanValue() && NearbyFeedPreloadManager.o < NearbyFeedPreloadManager.LIZLLL()) {
                    NearbyFeedPreloadManager.LJFF();
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object resp) {
                boolean z2;
                Aweme aweme;
                String nickname;
                Aweme aweme2;
                C2226908hE c2226908hE;
                ImageUrlStruct imageUrlStruct;
                Aweme aweme3;
                Aweme aweme4;
                User author;
                Aweme aweme5;
                Intrinsics.checkNotNullParameter(resp, "resp");
                if (resp instanceof NearbySettingResponse) {
                    NearbyFeedPreloadManager nearbyFeedPreloadManager = NearbyFeedPreloadManager.a;
                    NearbyFeedPreloadManager.x = (NearbySettingResponse) resp;
                    NearbyFeedPreloadManager.z = true;
                    return;
                }
                if (!(resp instanceof NearbyFeedItemList)) {
                    return;
                }
                NearbyFeedItemList nearbyFeedItemList = (NearbyFeedItemList) resp;
                if (C0G0D.LIZIZ(nearbyFeedItemList.getItems()).size() <= 0) {
                    return;
                }
                NearbyFeedPreloadManager.w.clear();
                String requestId = nearbyFeedItemList.getRequestId();
                if (requestId != null && requestId.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                String desc = null;
                if (z2) {
                    Extra extra = nearbyFeedItemList.getExtra();
                    if (extra != null) {
                        requestId = extra.LIZIZ();
                    } else {
                        requestId = null;
                    }
                }
                if (StringUtilsKt.isNonNullOrEmpty(requestId)) {
                    C1972707hK.LIZ.LJII(nearbyFeedItemList.getLogPb(), requestId);
                    List<Aweme> items = nearbyFeedItemList.getItems();
                    if (items != null && items.size() != 0) {
                        int size = items.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            Aweme aweme6 = items.get(i3);
                            if (aweme6 != null) {
                                aweme6.setRequestId(requestId);
                                Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme6);
                                if (awemeLLIIIZ != null) {
                                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(awemeLLIIIZ.getAid());
                                    sb.append(7);
                                    iRequestIdServiceLJ.LIZJ(i3, StringBuilderCache.release(sb), requestId);
                                    items.set(i3, awemeLLIIIZ);
                                }
                            }
                        }
                    }
                }
                List<Aweme> items2 = nearbyFeedItemList.getItems();
                if (items2 != null) {
                    for (Aweme aweme7 : items2) {
                        aweme7.nearbyVideoType = 1;
                        ConcurrentHashSet<String> concurrentHashSet = NearbyFeedPreloadManager.w;
                        String aid = aweme7.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        concurrentHashSet.add(aid);
                        if (NearbyVideoPreloadSetting.LIZ().LJ() == 1) {
                            aweme7.setDistance("");
                        }
                    }
                }
                List<Aweme> items3 = nearbyFeedItemList.getItems();
                if (items3 != null && (aweme5 = items3.get(0)) != null) {
                    aweme5.isNearbyFirstVideo = true;
                }
                NearbyFeedPreloadManager nearbyFeedPreloadManager2 = NearbyFeedPreloadManager.a;
                List<Aweme> items4 = nearbyFeedItemList.getItems();
                if (items4 != null) {
                    aweme = items4.get(0);
                } else {
                    aweme = null;
                }
                NearbyFeedPreloadManager.f8756m = aweme;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doOnPreloadTaskRun feed: ");
                sb2.append(NearbyFeedPreloadManager.w);
                sb2.append(" :");
                List<Aweme> items5 = nearbyFeedItemList.getItems();
                if (items5 != null && (aweme4 = items5.get(0)) != null && (author = aweme4.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb2.append(nickname);
                sb2.append("  ");
                List<Aweme> items6 = nearbyFeedItemList.getItems();
                if (items6 != null && (aweme3 = items6.get(0)) != null) {
                    desc = aweme3.getDesc();
                }
                sb2.append(desc);
                StringBuilderCache.release(sb2);
                NearbyFeedPreloadManager.v = nearbyFeedItemList;
                List<Aweme> items7 = nearbyFeedItemList.getItems();
                if (items7 != null && (aweme2 = items7.get(0)) != null) {
                    ArrayList arrayList = new ArrayList();
                    if (aweme2.isMultiImage()) {
                        List<ImageUrlStruct> list = aweme2.images;
                        if (list != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                            c2226908hE = new C2226908hE(imageUrlStruct.uri, imageUrlStruct.urlList);
                        } else {
                            c2226908hE = new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
                        }
                        arrayList.add(c2226908hE);
                    }
                    Video video = aweme2.getVideo();
                    if (video != null && video.getProperPlayAddr() != null) {
                        C13S7.LJIIJ(Long.MAX_VALUE, aweme2);
                    }
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(it.next());
                        lightenImageRequestBuilderLoad.with(applicationContext);
                        lightenImageRequestBuilderLoad.LIZIZ();
                    }
                }
                NearbyFeedPreloadManager nearbyFeedPreloadManager3 = NearbyFeedPreloadManager.a;
                NearbyFeedPreloadManager.A = System.currentTimeMillis();
                NearbyFeedPreloadManager.y = true;
            }
        });
        if (!K) {
            K = true;
            AccountProxyService.get().addLoginOrLogoutListener(this);
            C999430c0Q c999430c0Q = C999430c0Q.LIZ;
            Observable<String> observableHide = C999430c0Q.LIZIZ.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            G = observableHide.subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(165), 36), new AConsumerS110S0100000_23(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.bizmodule.fullfeed.preload.NearbyFeedPreloadManager$addListener$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable throwable = th;
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mVideoPlayEventDisposable get error: ");
                    sb.append(throwable.getMessage());
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 36));
            F = C982570bZE.LIZ.LIZ.hide().subscribeOn(Schedulers.io()).subscribe(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(166), 36), new AConsumerS110S0100000_23((Function1) AFLambdaS362S0000000_9.get$arr$(75), 36));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i2, boolean z2, int i3, User user) {
        LJII();
        p = true;
    }

    public static void LJ(String str, String str2, String str3, boolean z2) throws JSONException {
        String str4;
        String str5;
        PoiBackendType poiBackendType;
        JSONObject jSONObject = new JSONObject();
        if (z2) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        jSONObject.put("result", str4);
        if (str2 != null) {
            jSONObject.put("city_code", str2);
        }
        if (str != null) {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        }
        jSONObject.put("curr_req_num", o);
        if (StringUtilsKt.isNonNullOrEmpty(str3)) {
            jSONObject.put(Scene.SCENE_SERVICE, str3);
        } else {
            jSONObject.put(Scene.SCENE_SERVICE, q);
        }
        Aweme aweme = f8756m;
        if (aweme != null) {
            jSONObject.put("item_id", aweme.getAid());
            PoiStruct poiStruct = aweme.getPoiStruct();
            String code = null;
            if (poiStruct != null) {
                str5 = poiStruct.poiId;
            } else {
                str5 = null;
            }
            jSONObject.put("poi_id", str5);
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            if (poiStruct2 != null && (poiBackendType = poiStruct2.poiBackendType) != null) {
                code = poiBackendType.getCode();
            }
            jSONObject.put("poi_backend_type", code);
        }
        C1002310c54.LIZLLL("nearby_feed_preload_result", jSONObject);
    }
}
