package com.bytedance.android.window.shop.home.viewmodel;

import X.AbstractC281970Aue;
import X.C02ZR;
import X.C0DTW;
import X.C0NP7;
import X.C1886380z4z;
import X.C1G3B;
import X.C337620D5h;
import X.C449701iG;
import X.C502100Jfp;
import X.C504530Jjk;
import X.C597630NPi;
import X.C605410Ni4;
import X.C606080Nj9;
import X.C606090NjA;
import X.C606130NjE;
import X.C606980Nkb;
import X.C607100Nkn;
import X.C607950NmA;
import X.C608470Nn0;
import X.C609480Nod;
import X.C609560Nol;
import X.C609610Noq;
import X.C609620Nor;
import X.C609960NpP;
import X.C610130Npg;
import X.C611020Nr7;
import X.C612570Ntc;
import X.C612600Ntf;
import X.C612610Ntg;
import X.C612640Ntj;
import X.C612650Ntk;
import X.C614570Nwq;
import X.C983203m7;
import Y.AConsumerS101S0100000_14;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.ec.window.base.common.floatelement.WindowCartEntryConfig;
import com.bytedance.android.ec.window.base.common.headlive.WindowV3LiveRoomVO;
import com.bytedance.android.ec.window.base.common.taskgraph.PipelinePool;
import com.bytedance.android.ec.window.base.db.WindowDatabase;
import com.bytedance.android.ec.window.base.shop.PrefetchScene;
import com.bytedance.android.ec.window.base.shop.WindowPrefetchJobKey;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.IECVideoPlayerPoolManager;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.window.shop.WindowLaunchTask;
import com.bytedance.android.window.shop.home.ECSecondaryPageParams;
import com.bytedance.android.window.shop.home.ECWindowJobKeys;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.WindowEventContext;
import com.bytedance.android.window.shop.home.WindowMonitor;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.lifecycle.WindowBusinessMonitor;
import com.bytedance.android.window.shop.prefetch.HeaderPrefetchJobKey;
import com.bytedance.android.window.shop.prefetch.WindowComponentPrefetchJobKey;
import com.bytedance.android.window.shop.repository.ShopRepository;
import com.bytedance.android.window.shop.repository.WindowPreSceneType;
import com.bytedance.android.window.shop.repository.api.ShopHeaderRequestParam;
import com.bytedance.android.window.shop.repository.api.WindowComponentRequestParam;
import com.bytedance.android.window.shop.repository.api.WindowProductTabRequestParamDeprecated;
import com.bytedance.android.window.shop.repository.api.WindowSceneType;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.dto.WindowTabDataListResponseDTODeprecated;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.repository.vo.ShopComponentResponseVO;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS42S0100100_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowViewModel extends BaseViewModel {
    public final C612640Ntj<Pair<Integer, Integer>> A;
    public final C607950NmA B;
    public final C612640Ntj<Integer> C;
    public final C612640Ntj<Integer> D;
    public Uri E;
    public final C612640Ntj<WeakReference<View>> F;
    public final MutableLiveData<Object> G;
    public final C612640Ntj<Boolean> H;
    public final C612640Ntj<Integer> I;

    /* renamed from: J, reason: collision with root package name */
    public final C606080Nj9 f7343J;
    public String K;
    public JSONObject L;
    public final Lazy M;
    public final C609480Nod N;

    /* renamed from: O, reason: collision with root package name */
    public final WindowEventContext f7344O;
    public Function3<? super String, ? super Boolean, ? super String, Unit> P;
    public Function1<? super AbstractC281970Aue, Boolean> Q;
    public final C612610Ntg R;
    public final C611020Nr7 a;
    public final C449701iG b;
    public final C612650Ntk<Boolean> c;
    public final C02ZR d;
    public final C983203m7<Integer> e;
    public final C983203m7<String> f;
    public final C609620Nor g;
    public final ECSecondaryPageParams h;
    public ECWindowParam i;
    public final C612640Ntj<WindowLoadStatus> j;
    public final C612640Ntj<C0NP7> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final C612640Ntj<ShopComponentResponseVO> f7345m;
    public final C612640Ntj<WindowV3LiveRoomVO> n;
    public final C612640Ntj<WindowCartEntryConfig> o;
    public final C612640Ntj<Boolean> p;
    public final MutableLiveData<Pair<String, WindowLayoutType>> q;
    public long r;
    public final C612570Ntc s;

    /* renamed from: t, reason: collision with root package name */
    public final C612640Ntj<Boolean> f7346t;
    public final C612640Ntj<Boolean> u;
    public final C612640Ntj<Integer> v;
    public final C612640Ntj<Pair<Integer, Integer>> w;
    public final MutableLiveData<Float> x;
    public final MutableLiveData<Float> y;
    public final MutableLiveData<Integer> z;

    public final boolean il1() {
        return this.i.isCroppedStyle();
    }

    public final C1886380z4z bl1() {
        return (C1886380z4z) this.M.getValue();
    }

    public final C1G3B<?> fl1() {
        PipelinePool.PipelineId pipelineId = this.i.getPipelineId();
        if (pipelineId == null) {
            return null;
        }
        return PipelinePool.LIZIZ.get(pipelineId);
    }

    public final boolean Yk1() {
        if ((!Intrinsics.areEqual(this.u.getValue(), Boolean.TRUE) || !LiveUtil.INSTANCE.isLivePluginInstalled()) && !this.i.isCroppedStyle()) {
            return false;
        }
        return true;
    }

    public final Map<String, Object> cl1() {
        Map<String, Object> mapDl1 = dl1();
        mapDl1.put("kol_id", this.i.getAuthorId());
        mapDl1.put("author_id", this.i.getAuthorId());
        mapDl1.put("sec_kol_id", this.i.getSecAuthorId());
        return mapDl1;
    }

    public final boolean jl1() {
        if (il1()) {
            if (Intrinsics.areEqual(this.i.getPreSceneType(), WindowPreSceneType.VIDEO_TRAILER.getType()) || ECSettingKeys.getWINDOW_SPLIT_OPT() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        IECVideoHostService iECHostVideoService;
        IECVideoPlayerPoolManager eCVideoPlayerPoolManager;
        super.onCleared();
        ((LinkedHashMap) this.b.LIZ).clear();
        this.Q = null;
        ((LinkedHashMap) this.s.LIZIZ).clear();
        if (ECSettingKeys.getEC_WINDOW_VIDEO_PRODUCT_USE_EC_PLAYER()) {
            String strAvSceneConvert2String = AVScene.Companion.avSceneConvert2String(AVScene.WINDOW_INNER_FLOW);
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService != null && (iECHostVideoService = iEShoppingHostService.getIECHostVideoService()) != null && (eCVideoPlayerPoolManager = iECHostVideoService.getECVideoPlayerPoolManager()) != null) {
                eCVideoPlayerPoolManager.releaseSomeScene(strAvSceneConvert2String);
            }
        }
    }

    public final String el1() {
        String str;
        String anchorId;
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[7];
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("store_type", "window");
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("product_source_page", this.i.getEntranceLocation());
        String storeSourcePage = this.i.getStoreSourcePage();
        String str2 = "";
        if (storeSourcePage == null) {
            storeSourcePage = "";
        }
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
        String storeSourceMethod = this.i.getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "";
        }
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
        String storeGroupType = this.i.getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
        WindowV3LiveRoomVO value = this.n.getValue();
        if (value != null && (anchorId = value.getAnchorId()) != null) {
            str2 = anchorId;
        }
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("from_anchor_id", str2);
        if (C606090NjA.LIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("pre_contains_live", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void kl1() {
        Map<String, Object> mapEmptyMap;
        C1G3B<?> c1g3bFl1 = fl1();
        if (c1g3bFl1 != null) {
            c1g3bFl1.LIZJ(WindowLaunchTask.LJFF);
        }
        ShopRepository shopRepository = ShopRepository.LIZ;
        WindowComponentRequestParam windowComponentRequestParam = new WindowComponentRequestParam();
        windowComponentRequestParam.setSecAuthorId(this.i.getSecAuthorId());
        windowComponentRequestParam.setSourceType(this.i.getSourceType());
        windowComponentRequestParam.setPassThroughApi(String.valueOf(this.i.getPassThroughParams().get("pass_through_api")));
        windowComponentRequestParam.setExtraSchema(this.i.getExtraSchema());
        Integer extraSchemaType = this.i.getExtraSchemaType();
        WindowComponentPrefetchJobKey componentJobKey = null;
        if (extraSchemaType != null && extraSchemaType.intValue() == 1) {
            C502100Jfp<Map<?, ?>> c502100Jfp = C610130Npg.LIZIZ;
            String str = this.K;
            if (str == null || (mapEmptyMap = C337620D5h.LJIL(str)) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            windowComponentRequestParam.setSceneParams(new C504530Jjk<>(c502100Jfp, mapEmptyMap));
        }
        ECWindowJobKeys windowJobKeys = this.i.getWindowJobKeys();
        if (windowJobKeys != null) {
            componentJobKey = windowJobKeys.getComponentJobKey();
        }
        shopRepository.getClass();
        Observable observableLIZIZ = C609610Noq.LIZIZ(PrefetchScene.WINDOW, componentJobKey);
        if (observableLIZIZ == null) {
            observableLIZIZ = ShopRepository.LIZ(windowComponentRequestParam);
        }
        Disposable disposableSubscribe = observableLIZIZ.subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 470), 95), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(226), 95));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    public final void ll1() {
        int iLJIILJJIL;
        Integer numValueOf;
        HeaderPrefetchJobKey headJobKey = null;
        C0DTW.LIZJ("detail_show", null, null, this.L);
        C0DTW.LIZJ(TrackLoadSettingsAtom.TYPE, null, null, this.L);
        this.j.setValue(WindowLoadStatus.Initialize);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.g.LIZ.writeLock().lock();
        C1G3B<?> c1g3bFl1 = fl1();
        if (c1g3bFl1 != null) {
            c1g3bFl1.LIZJ(WindowLaunchTask.LJ);
        }
        ShopRepository shopRepository = ShopRepository.LIZ;
        ShopHeaderRequestParam shopHeaderRequestParam = new ShopHeaderRequestParam();
        shopHeaderRequestParam.setSecAuthorId(this.i.getSecAuthorId());
        shopHeaderRequestParam.setSourceType(this.i.getSourceType());
        shopHeaderRequestParam.setPassThroughApi(String.valueOf(this.i.getPassThroughParams().get("pass_through_api")));
        shopHeaderRequestParam.setUpgradeVersion(1);
        String preSceneType = this.i.getPreSceneType();
        if (preSceneType == null || (numValueOf = StringsKt__StringNumberConversionsKt.toIntOrNull(preSceneType)) == null) {
            if (this.i.isCroppedStyle()) {
                iLJIILJJIL = WindowSceneType.CROPPED_OPT_STYLE.getType();
            } else {
                iLJIILJJIL = C337620D5h.LJIILJJIL(this.i.getPreSceneType(), 0);
            }
            numValueOf = Integer.valueOf(iLJIILJJIL);
        }
        shopHeaderRequestParam.setSceneType(numValueOf);
        if (C597630NPi.LJIIIIZZ() == 1) {
            shopHeaderRequestParam.setEcExtra(C606130NjE.LIZ(this.i, StringExtensionsKt.toJSONObject(this.K)));
        }
        ECWindowJobKeys windowJobKeys = this.i.getWindowJobKeys();
        if (windowJobKeys != null) {
            headJobKey = windowJobKeys.getHeadJobKey();
        }
        WindowMonitor monitor = this.i.getMonitor();
        shopRepository.getClass();
        Observable observableLIZIZ = C609610Noq.LIZIZ(PrefetchScene.WINDOW, headJobKey);
        if (observableLIZIZ == null) {
            if (monitor != null) {
                monitor.startHeaderDurationMonitor();
            }
            observableLIZIZ = C607100Nkn.LIZ(shopHeaderRequestParam);
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableLIZIZ).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS42S0100100_14(this, jElapsedRealtime, 5), 95), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 471), 95));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
        ml1(false);
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0NmA] */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.0Ntg] */
    public ECWindowViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = new C611020Nr7();
        this.b = new C449701iG();
        this.c = new C612650Ntk<>(7, false);
        this.d = new C02ZR();
        C983203m7<Integer> c983203m7 = new C983203m7<>();
        c983203m7.setValue(1);
        this.e = c983203m7;
        this.f = new C983203m7<>();
        this.g = new C609620Nor();
        this.h = new ECSecondaryPageParams(this);
        this.i = new ECWindowParam("", "");
        this.j = new C612640Ntj<>();
        this.k = new C612640Ntj<>();
        this.f7345m = new C612640Ntj<>();
        this.n = new C612640Ntj<>();
        this.o = new C612640Ntj<>();
        this.p = new C612640Ntj<>();
        this.q = new MutableLiveData<>();
        this.s = new C612570Ntc();
        this.f7346t = new C612640Ntj<>();
        this.u = new C612640Ntj<>();
        this.v = new C612640Ntj<>();
        this.w = new C612640Ntj<>();
        this.x = new MutableLiveData<>();
        this.y = new MutableLiveData<>();
        this.z = new MutableLiveData<>();
        this.A = new C612640Ntj<>();
        this.B = new Object() { // from class: X.0NmA
        };
        this.C = new C612640Ntj<>();
        this.D = new C612640Ntj<>();
        this.F = new C612640Ntj<>();
        this.G = new MutableLiveData<>();
        this.H = new C612640Ntj<>();
        this.I = new C612640Ntj<>();
        this.f7343J = new C606080Nj9();
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(484));
        this.N = new C609480Nod(new ALambdaS845S0100000_14(this, 756));
        this.f7344O = new WindowEventContext(this);
        this.R = new C612600Ntf<ECVideoPlayer>() { // from class: X.0Ntg
        };
    }

    public final Map<String, Object> dl1() {
        String string;
        Pair[] pairArr = new Pair[16];
        int i = 0;
        pairArr[0] = TuplesKt.to("sec_author_id", this.i.getSecAuthorId());
        pairArr[1] = TuplesKt.to("entrance_location", this.i.getEntranceLocation());
        pairArr[2] = TuplesKt.to("enter_from", this.i.getEntranceLocation());
        String shopName = this.i.getShareInfo().getShopName();
        String str = "";
        if (shopName == null) {
            shopName = "";
        }
        pairArr[3] = TuplesKt.to("shop_name", shopName);
        if (this.i.getBrandTag() != null) {
            i = 1;
        }
        pairArr[4] = TuplesKt.to("brand_verified", Integer.valueOf(i));
        Integer followStatus = this.i.getFollowStatus();
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = "";
        }
        pairArr[5] = TuplesKt.to("follow_status", string);
        String tempId = this.i.getTempId();
        if (tempId == null) {
            tempId = "";
        }
        pairArr[6] = TuplesKt.to("temp_id", tempId);
        String searchParams = this.i.getSearchParams();
        if (searchParams == null) {
            searchParams = "";
        }
        pairArr[7] = TuplesKt.to("search_params", searchParams);
        String storeSourcePage = this.i.getStoreSourcePage();
        if (storeSourcePage == null) {
            storeSourcePage = "";
        }
        pairArr[8] = TuplesKt.to("store_source_page", storeSourcePage);
        String storeSourceMethod = this.i.getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "";
        }
        pairArr[9] = TuplesKt.to("store_source_method", storeSourceMethod);
        String storeGroupType = this.i.getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        pairArr[10] = TuplesKt.to("store_group_type", storeGroupType);
        Object passThroughParam = this.i.getPassThroughParam("pass_through_api");
        if (passThroughParam == null) {
            passThroughParam = "";
        }
        pairArr[11] = TuplesKt.to("pass_through_api", passThroughParam);
        pairArr[12] = TuplesKt.to("store_type", "window");
        JSONObject jSONObject = new JSONObject();
        if (this.i.isEcShare()) {
            jSONObject.put("is_ec_shopping", 1);
            jSONObject.put("share_content", this.i.getShareContent());
            jSONObject.put("share_object", this.i.getShareObject());
        }
        if (Intrinsics.areEqual(this.i.getShareContent(), "shop")) {
            jSONObject.put("entrance_location", this.i.getEntranceLocation());
        }
        jSONObject.put("pre_product_id", this.i.getPreProductId());
        jSONObject.put("pre_group_id", this.i.getPreGroupId());
        jSONObject.put("pre_room_id", this.i.getPreRoomId());
        pairArr[13] = TuplesKt.to("log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        pairArr[14] = TuplesKt.to("source_page", "store_page");
        String str2 = this.K;
        if (str2 != null) {
            str = str2;
        }
        pairArr[15] = TuplesKt.to("entrance_info", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void nl1(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.d.LIZ(runnable);
    }

    public final void al1(WindowTabInfoProvider windowTabInfoProvider) {
        WindowMonitor monitor = this.i.getMonitor();
        if (monitor != null) {
            monitor.stopTabDurationMonitor();
        }
        C609560Nol c609560NolLIZ = C609960NpP.LIZ(this.i.getLifecycleMonitorId());
        if (c609560NolLIZ != null) {
            c609560NolLIZ.LJI(windowTabInfoProvider);
        }
        WindowBusinessMonitor.LIZ(this, windowTabInfoProvider);
    }

    public final Map<String, String> gl1(int i) {
        Object obj;
        Object obj2;
        String str;
        String string;
        Pair[] pairArr = new Pair[12];
        boolean hasHeaderLive = this.i.getHasHeaderLive();
        String str2 = ProfileManager.VERSION;
        if (!hasHeaderLive) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("flag_has_header_live", obj);
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        if (!WindowConstDef.LIZIZ(Integer.valueOf(i), 2)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("flag_hybrid_feed", obj2);
        String str3 = this.l;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        pairArr[2] = TuplesKt.to("flag_header_cards", str3);
        if (!this.i.getUseLynxCard()) {
            str2 = "0";
        }
        pairArr[3] = TuplesKt.to("flag_use_lynx_card", str2);
        pairArr[4] = TuplesKt.to("flex_use_preload", "true");
        WindowLayoutType windowLayoutType = this.g.LIZIZ;
        if (windowLayoutType != null && (string = Integer.valueOf(windowLayoutType.getType()).toString()) != null) {
            str4 = string;
        }
        pairArr[5] = TuplesKt.to("goods_tab_layout", str4);
        pairArr[6] = TuplesKt.to("select_tab_type", String.valueOf(i));
        pairArr[7] = TuplesKt.to("flag_live_optimize", String.valueOf(C597630NPi.LIZLLL()));
        pairArr[8] = TuplesKt.to("sec_author_id", this.i.getSecAuthorId());
        pairArr[9] = TuplesKt.to("entrance_location", this.i.getEntranceLocation());
        pairArr[10] = TuplesKt.to("window_bhv_session_id", this.i.getWindowSessionId());
        if (il1()) {
            str = "split";
        } else {
            str = "full";
        }
        pairArr[11] = TuplesKt.to("modal", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void Zk1(String str) {
        HashMap<String, String> mapLJ;
        String selectCategoryId;
        Pair<String, String> pair;
        Pair<String, String> pair2;
        Pair<String, String> pair3;
        Pair<String, String> pair4;
        Pair<String, String> pair5;
        Pair<String, String> pair6;
        String creativeId;
        JSONObject jSONObjectOrNull;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", Boolean.FALSE);
        btmItemBuilder.withPageFinder(PageFinder.via(this.i.getBtmPageId()));
        String strCreateBtmId = btmItemBuilder.createBtmId();
        String enterStoreEvent = this.i.getEnterStoreEvent();
        String logExtra = null;
        if (enterStoreEvent != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(enterStoreEvent)) != null) {
            mapLJ = C608470Nn0.LJ(jSONObjectOrNull);
        } else {
            mapLJ = null;
        }
        Pair<String, String>[] pairArr = new Pair[18];
        pairArr[0] = TuplesKt.to("which_account", this.i.getWhichAccount());
        pairArr[1] = TuplesKt.to("page_type", this.i.getPageType());
        pairArr[2] = TuplesKt.to("search_params", this.i.getSearchParams());
        pairArr[3] = TuplesKt.to("pre_product_id", this.i.getPreProductId());
        pairArr[4] = TuplesKt.to("pre_room_id", this.i.getPreRoomId());
        pairArr[5] = TuplesKt.to("ecom_json_str", this.i.getEcomJsonStr());
        pairArr[6] = TuplesKt.to("ecom_pitaya_json_str", this.i.getEcomPitayaJsonStr());
        pairArr[7] = TuplesKt.to("pre_group_id", this.i.getPreGroupId());
        WindowTabDataListResponseDTODeprecated value = this.g.LIZJ.getValue();
        if (value == null || (selectCategoryId = value.getSelectCategoryId()) == null) {
            selectCategoryId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        pairArr[8] = TuplesKt.to("loading_tab_id", selectCategoryId);
        pairArr[9] = TuplesKt.to("follow_status", String.valueOf(this.i.getFollowStatus()));
        pairArr[10] = TuplesKt.to("entrance_class_name", this.i.getEntranceClassName());
        if (this.i.isEcShare()) {
            pair = TuplesKt.to("share_content", this.i.getShareContent());
        } else {
            pair = TuplesKt.to("", "");
        }
        pairArr[11] = pair;
        if (this.i.isEcShare()) {
            pair2 = TuplesKt.to("share_object", this.i.getShareObject());
        } else {
            pair2 = TuplesKt.to("", "");
        }
        pairArr[12] = pair2;
        if (this.i.isLuban()) {
            pair3 = TuplesKt.to("tag", "views_product_item");
        } else {
            pair3 = TuplesKt.to("", "");
        }
        pairArr[13] = pair3;
        if (this.i.isLuban()) {
            ECAdLogExtra adLogExtra = this.i.getAdLogExtra();
            if (adLogExtra != null) {
                creativeId = adLogExtra.getCreativeId();
            } else {
                creativeId = null;
            }
            pair4 = TuplesKt.to("value", String.valueOf(creativeId));
        } else {
            pair4 = TuplesKt.to("", "");
        }
        pairArr[14] = pair4;
        if (this.i.isLuban()) {
            pair5 = TuplesKt.to("category", "umeng");
        } else {
            pair5 = TuplesKt.to("", "");
        }
        pairArr[15] = pair5;
        if (this.i.isLuban()) {
            ECAdLogExtra adLogExtra2 = this.i.getAdLogExtra();
            if (adLogExtra2 != null) {
                logExtra = adLogExtra2.getLogExtra();
            }
            pair6 = TuplesKt.to("log_extra", logExtra);
        } else {
            pair6 = TuplesKt.to("", "");
        }
        pairArr[16] = pair6;
        pairArr[17] = TuplesKt.to("btm_id", strCreateBtmId);
        doEventAction(str, mapLJ, pairArr);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    public final void ml1(boolean z) {
        Observable observableJust;
        C1G3B<?> c1g3bFl1 = fl1();
        if (c1g3bFl1 != null) {
            c1g3bFl1.LIZJ(WindowLaunchTask.LIZLLL);
        }
        if (this.i.getTargetLayoutType() != null) {
            this.g.LIZIZ = this.i.getTargetLayoutType();
        } else {
            final String userId = ECUserService.INSTANCE.getCurrentUserId();
            ?? secAuthorId = this.i.getSecAuthorId();
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = secAuthorId;
            if (C606980Nkb.LIZ()) {
                objectRef.element = "";
            }
            final WindowDatabase windowDatabaseLIZ = C614570Nwq.LIZ.LIZ();
            if (windowDatabaseLIZ != null) {
                observableJust = Observable.create(new ObservableOnSubscribe() { // from class: X.0Nqs
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<List<C610890Nqu>> it) {
                        List<C610890Nqu> listLIZ;
                        Intrinsics.checkNotNullParameter(it, "it");
                        CollectionsKt__CollectionsKt.emptyList();
                        C610850Nqq c610850Nqq = C610850Nqq.LIZ;
                        WindowDatabase windowDatabase = windowDatabaseLIZ;
                        String str = userId;
                        Ref.ObjectRef<String> objectRef2 = objectRef;
                        synchronized (c610850Nqq) {
                            listLIZ = windowDatabase.LJFF().LIZ(str, objectRef2.element);
                        }
                        it.onNext(listLIZ);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableJust, "create(...)");
            } else {
                observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            }
            Disposable disposableSubscribe = observableJust.subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 472), 95));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            DisposableScopeKt.addTo(disposableSubscribe, this);
        }
        String str = GeckoXAdapter.INVALID_BUCKET_ID;
        int iIntValue = 100;
        WindowPrefetchJobKey tabJobKey = null;
        if (!z) {
            C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
            if (WindowConstDef.LIZIZ(this.i.getTargetTabType(), 2)) {
                ShopRepository shopRepository = ShopRepository.LIZ;
                WindowProductTabRequestParamDeprecated windowProductTabRequestParamDeprecated = new WindowProductTabRequestParamDeprecated();
                windowProductTabRequestParamDeprecated.setPassThroughApi((String) this.i.getPassThroughParam("pass_through_api"));
                windowProductTabRequestParamDeprecated.setSecAuthorId(this.i.getSecAuthorId());
                windowProductTabRequestParamDeprecated.setEcExtra(C606130NjE.LIZ(this.i, this.L));
                Integer targetTabType = this.i.getTargetTabType();
                if (targetTabType != null) {
                    iIntValue = targetTabType.intValue();
                }
                windowProductTabRequestParamDeprecated.setTabType(iIntValue);
                windowProductTabRequestParamDeprecated.setSortType(this.i.getTargetSortType());
                windowProductTabRequestParamDeprecated.setSort(this.i.getTargetSort());
                windowProductTabRequestParamDeprecated.setFirstEnter(true);
                windowProductTabRequestParamDeprecated.setPageSize(10);
                String targetCategory = this.i.getTargetCategory();
                if (targetCategory != null) {
                    str = targetCategory;
                }
                windowProductTabRequestParamDeprecated.setTargetCategory(str);
                windowProductTabRequestParamDeprecated.setForceInsertInfo(this.i.getForceInsertInfo());
                ECWindowJobKeys windowJobKeys = this.i.getWindowJobKeys();
                if (windowJobKeys != null) {
                    tabJobKey = windowJobKeys.getTabBffJobKey();
                }
                WindowMonitor monitor = this.i.getMonitor();
                shopRepository.getClass();
                Observable observableLIZIZ = C609610Noq.LIZIZ(PrefetchScene.WINDOW, tabJobKey);
                if (observableLIZIZ == null) {
                    if (monitor != null) {
                        monitor.startTabDurationMonitor();
                    }
                    observableLIZIZ = C607100Nkn.LIZIZ(windowProductTabRequestParamDeprecated);
                }
                Disposable disposableSubscribe2 = observableLIZIZ.subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 473), 95), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 474), 95));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                DisposableScopeKt.addTo(disposableSubscribe2, this);
                return;
            }
        }
        ShopRepository shopRepository2 = ShopRepository.LIZ;
        WindowProductTabRequestParamDeprecated windowProductTabRequestParamDeprecated2 = new WindowProductTabRequestParamDeprecated();
        windowProductTabRequestParamDeprecated2.setPassThroughApi((String) this.i.getPassThroughParam("pass_through_api"));
        windowProductTabRequestParamDeprecated2.setSecAuthorId(this.i.getSecAuthorId());
        Integer targetTabType2 = this.i.getTargetTabType();
        if (targetTabType2 != null) {
            iIntValue = targetTabType2.intValue();
        }
        windowProductTabRequestParamDeprecated2.setTabType(iIntValue);
        windowProductTabRequestParamDeprecated2.setSortType(this.i.getTargetSortType());
        windowProductTabRequestParamDeprecated2.setSort(this.i.getTargetSort());
        windowProductTabRequestParamDeprecated2.setFirstEnter(true);
        windowProductTabRequestParamDeprecated2.setPageSize(10);
        String targetCategory2 = this.i.getTargetCategory();
        if (targetCategory2 != null) {
            str = targetCategory2;
        }
        windowProductTabRequestParamDeprecated2.setTargetCategory(str);
        windowProductTabRequestParamDeprecated2.setForceInsertInfo(this.i.getForceInsertInfo());
        ECWindowJobKeys windowJobKeys2 = this.i.getWindowJobKeys();
        if (windowJobKeys2 != null) {
            tabJobKey = windowJobKeys2.getTabJobKey();
        }
        WindowMonitor monitor2 = this.i.getMonitor();
        shopRepository2.getClass();
        Observable observableLIZIZ2 = C609610Noq.LIZIZ(PrefetchScene.WINDOW, tabJobKey);
        if (observableLIZIZ2 == null) {
            if (monitor2 != null) {
                monitor2.startTabDurationMonitor();
            }
            observableLIZIZ2 = C607100Nkn.LIZJ(windowProductTabRequestParamDeprecated2);
        }
        Disposable disposableSubscribe3 = observableLIZIZ2.subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 475), 95), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 476), 95));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe3, this);
    }

    public final void hl1(ECWindowParam shopParam, Uri uri, String str) {
        String string;
        List<BcmRawChain.Item> list;
        Intrinsics.checkNotNullParameter(shopParam, "shopParam");
        this.i = shopParam;
        this.E = uri;
        ArrayList arrayList = null;
        this.K = EcomBcmTracker.appendEntranceInfo(null, str, AppendScene.EnterStorePage);
        this.i.setSourceType(null);
        this.L = StringExtensionsKt.toJSONObjectOrNull(this.K);
        String str2 = this.K;
        Pair<String, String>[] pairArr = new Pair[17];
        pairArr[0] = TuplesKt.to("author_id", this.i.getAuthorId());
        pairArr[1] = TuplesKt.to("window_bhv_session_id", this.i.getWindowSessionId());
        pairArr[2] = TuplesKt.to("sec_author_id", this.i.getSecAuthorId());
        pairArr[3] = TuplesKt.to("enter_from", this.i.getEnterFrom());
        pairArr[4] = TuplesKt.to("entrance_location", this.i.getEntranceLocation());
        pairArr[5] = TuplesKt.to("store_source_page", this.i.getStoreSourcePage());
        pairArr[6] = TuplesKt.to("store_source_method", this.i.getStoreSourceMethod());
        pairArr[7] = TuplesKt.to("store_group_type", this.i.getStoreGroupType());
        pairArr[8] = TuplesKt.to("live_anchor_id", this.i.getLiveAnchorId());
        pairArr[9] = TuplesKt.to("page_name", this.i.getPageName());
        pairArr[10] = TuplesKt.to("source_page", this.i.getPageName());
        pairArr[11] = TuplesKt.to("page_type", this.i.getPageType());
        pairArr[12] = TuplesKt.to("ecom_scene_id", "1004");
        pairArr[13] = TuplesKt.to("store_type", "window");
        Integer followStatus = this.i.getFollowStatus();
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = null;
        }
        pairArr[14] = TuplesKt.to("follow_status", string);
        BcmRawChain bcmRawChainLIZ = BcmSDK.LIZ(null, CollectionsKt__CollectionsKt.arrayListOf("ecom_entrance"), 20);
        if (bcmRawChainLIZ != null && (list = bcmRawChainLIZ.getList()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((BcmRawChain.Item) it.next()).getBtm());
            }
        }
        pairArr[15] = TuplesKt.to("btm_list", ECHybridGsonUtilKt.toJSONString(arrayList));
        pairArr[16] = TuplesKt.to("entrance_info", str2);
        initEventContext(pairArr);
        this.f7344O.init(getBaseParams());
        if (!shopParam.isCroppedStyle()) {
            this.a.LIZ(shopParam);
        }
    }
}
