package com.bytedance.android.shopping.store.viewmodel;

import X.C0NO0;
import X.C0NOD;
import X.C0NOK;
import X.C0NS2;
import X.C0NU4;
import X.C0NV7;
import X.C0NVJ;
import X.C0NVU;
import X.C0NX9;
import X.C0NXD;
import X.C0NXE;
import X.C0NXF;
import X.C0NXG;
import X.C0NXQ;
import X.C0NXW;
import X.C0NYP;
import X.C0NZY;
import X.C1886380z4z;
import X.C357840Dtj;
import X.C597900NQj;
import X.C597950NQo;
import X.C598090NRc;
import X.C598100NRd;
import X.C598120NRf;
import X.C598430NSk;
import X.C599400NWd;
import X.C599500NWn;
import X.C599520NWp;
import X.C599670NXe;
import X.C600060NYr;
import X.C600190NZe;
import X.C600620NaL;
import X.C600940Nar;
import X.C602170Ncq;
import X.C602230Ncw;
import X.C602430NdG;
import X.C602590NdW;
import X.C602640Ndb;
import X.C604570Ngi;
import X.C605700NiX;
import X.C605710NiY;
import X.C613820Nvd;
import X.InterfaceC596590NLi;
import X.InterfaceC602180Ncr;
import Y.AConsumerS101S0100000_14;
import Y.AFunctionS447S0100000_14;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.arch.core.executor.ArchTaskExecutor;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalError;
import com.bytedance.android.ec.store.common.floatelement.StoreCartEntryConfig;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.common.p005const.LiveStyles;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.shopping.store.home.ECShopHeaderVideoManager;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.api.TabStyle;
import com.bytedance.android.shopping.store.home.datasource.ECStoreDataSource;
import com.bytedance.android.shopping.store.home.entity.ECAbnormalShopBasicInfo;
import com.bytedance.android.shopping.store.home.entity.ECShopCartInfo;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.android.shopping.store.home.entity.ECTopSearchInfo;
import com.bytedance.android.shopping.store.home.entity.ShopExtraStatus;
import com.bytedance.android.shopping.store.home.entity.ShopMarketingScene;
import com.bytedance.android.shopping.store.home.entity.StoreSizeConfig;
import com.bytedance.android.shopping.store.home.event.ECShopApiEmptyParamsErrorEvent;
import com.bytedance.android.shopping.store.home.event.StoreEventContext;
import com.bytedance.android.shopping.store.home.frame.container.ShopContainerType;
import com.bytedance.android.shopping.store.home.view.LottieAnimationViewWithPlayCount;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor;
import com.bytedance.android.shopping.store.lifecycle.StorePreloadLifecycle;
import com.bytedance.android.shopping.store.live.SwitchLiveTabSource;
import com.bytedance.android.shopping.store.live.event.ShopLiveState;
import com.bytedance.android.shopping.store.moments.dto.ECStoreRefreshResponse;
import com.bytedance.android.shopping.store.repository.vo.ShopHeaderVideoInfoVO;
import com.bytedance.android.shopping.store.repository.vo.ShopHeaderVideoVO;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECStoreViewModel extends C613820Nvd {
    public static final /* synthetic */ int V4 = 0;
    public final C602430NdG<Boolean> A;
    public final C602590NdW A4;
    public final C602430NdG<Boolean> B;
    public final C602430NdG<Boolean> B4;
    public final C602430NdG<ShopLiveState> C;
    public final C602430NdG<Float> C1;
    public final C602430NdG<Boolean> C2;
    public final C602430NdG<Integer> C3;
    public final Lazy C4;
    public SwitchLiveTabSource D;
    public final String D4;
    public String E;
    public String E4;
    public final C602430NdG<C602230Ncw> F;
    public JSONObject F4;
    public final C602430NdG<C598120NRf> G;
    public boolean G2;
    public final C602430NdG<Integer> G3;
    public final C602430NdG<Boolean> G4;
    public final ConcurrentHashMap<Integer, StoreTabConfig> H;
    public String H0;
    public int H1;
    public boolean H2;
    public final C602430NdG<Boolean> H3;
    public final StoreSizeConfig H4;
    public C0NZY I;
    public final C602430NdG<Integer> I4;

    /* renamed from: J, reason: collision with root package name */
    public final C602430NdG<C600190NZe> f7284J;
    public String J4;
    public final C602430NdG<Boolean> K;
    public final C602430NdG<Boolean> K4;
    public final C602430NdG<Boolean> L;
    public String L0;
    public boolean L1;
    public ECStorePerfMonitor L4;
    public final C602430NdG<C597950NQo> M;
    public StorePreloadLifecycle M4;
    public final C602430NdG<Boolean> N;
    public Map<String, String> N4;

    /* renamed from: O, reason: collision with root package name */
    public int f7285O;
    public final C602430NdG<Boolean> O4;
    public final C602430NdG<Integer> P;
    public final C602430NdG<Boolean> P0;
    public boolean P1;
    public final C602430NdG<Integer> P2;
    public final C602430NdG<Boolean> P3;
    public boolean P4;
    public long Q;
    public String Q4;
    public boolean R;
    public final Lazy R4;
    public final Lazy S;
    public boolean S4;
    public final Lazy T;
    public final C602430NdG<Integer> T1;
    public final C602430NdG<Integer> T2;
    public final C604570Ngi T4;
    public WeakReference<View> U;
    public final List<InterfaceC602180Ncr> U4;
    public final Lazy V;
    public String V0;
    public final C602430NdG<ShopStatus> V1;
    public final C602430NdG<Integer> V2;
    public final C602430NdG<String> V3;
    public C598120NRf W;

    /* renamed from: X, reason: collision with root package name */
    public final C602430NdG<Unit> f7286X;

    /* renamed from: Y, reason: collision with root package name */
    public C598120NRf f7287Y;
    public long Z;
    public final C605700NiX b1;
    public final Map<String, Integer> b2;
    public InterfaceC596590NLi b4;
    public ECStoreParam f;
    public final ECStoreDataSource g;
    public Boolean g1;
    public final C602430NdG<Boolean> g2;
    public final C0NOK h;
    public boolean i;
    public String j;
    public final C602430NdG<LoadStatus> k;
    public final C602430NdG<Integer> k4;
    public final C602430NdG<LoadStatus> l;
    public final C602430NdG<Boolean> l4;

    /* renamed from: m, reason: collision with root package name */
    public final C602430NdG<C0NXQ> f7288m;
    public final C600940Nar m4;
    public final C602430NdG<Boolean> n;
    public final C602430NdG<Pair<Integer, Integer>> n4;
    public final C602430NdG<Boolean> o;
    public final C602430NdG<Boolean> o3;
    public Pair<Integer, Integer> o4;
    public final C602430NdG<C598100NRd> p;
    public String p1;
    public final C602640Ndb p2;
    public final C602430NdG<Integer> p4;
    public final C602430NdG<C599670NXe> q;
    public final C602430NdG<Object> q4;
    public final C602430NdG<C0NXW> r;
    public final C602430NdG<Boolean> r4;
    public final C602430NdG<StoreV3LiveRoomVO> s;
    public final C602430NdG<Boolean> s4;

    /* renamed from: t, reason: collision with root package name */
    public final C602430NdG<Boolean> f7289t;
    public boolean t4;
    public final C602430NdG<ECTopSearchInfo> u;
    public boolean u1;
    public final ECShopHeaderVideoManager u2;
    public Uri u4;
    public final C602430NdG<ECShopCartInfo> v;
    public final C602430NdG<Boolean> v1;
    public final C602430NdG<Integer> v2;
    public final C602430NdG<WeakReference<View>> v4;
    public final C602430NdG<ShopHeaderVideoVO> w;
    public final C602430NdG<WeakReference<LottieAnimationViewWithPlayCount>> w4;
    public final C602430NdG<StoreCartEntryConfig> x;
    public final C602430NdG<Integer> x1;
    public final C602430NdG<Integer> x2;
    public final StoreEventContext x4;
    public final C602430NdG<Integer> y;
    public final C602430NdG<Float> y1;
    public final C602430NdG<Integer> y2;
    public C598100NRd y4;
    public final C602430NdG<C602170Ncq> z;
    public C599670NXe z4;

    public final boolean Cl1() {
        return this.f.isRedMan();
    }

    public final boolean Dl1() {
        return this.f.isWhiteBrand();
    }

    @Deprecated(message = "不建议使用，videoInfo赋值晚，可能会出现取不到值", replaceWith = @ReplaceWith(expression = "couldVideoV2()", imports = {}))
    public final boolean bl1() {
        if (this.w.getValue() != null) {
            return true;
        }
        return false;
    }

    public final C1886380z4z nl1() {
        return (C1886380z4z) this.C4.getValue();
    }

    public final C0NXE rl1() {
        return (C0NXE) this.V.getValue();
    }

    public final C597900NQj sl1() {
        return (C597900NQj) this.T.getValue();
    }

    public final C0NOD tl1() {
        return (C0NOD) this.S.getValue();
    }

    public final void Il1() {
        if (Intrinsics.areEqual(this.O4.getValue(), Boolean.FALSE)) {
            this.O4.setValue(Boolean.TRUE);
        }
    }

    public final boolean isFullScreen() {
        Integer value;
        if (!this.i || ((value = this.k4.getValue()) != null && value.intValue() == 2)) {
            return true;
        }
        return false;
    }

    public final void xl1() {
        Boolean value = this.C2.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            this.C2.setValue(bool);
        }
    }

    public final Boolean Bl1() {
        C600620NaL c600620NaL;
        Integer num;
        C0NXQ value = this.f7288m.getValue();
        if (value == null || (c600620NaL = value.LIZIZ) == null || (num = c600620NaL.LJIIJJI) == null) {
            return null;
        }
        boolean z = true;
        if (num.intValue() != 1 && num.intValue() != 5) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final boolean al1() {
        C0NXQ value;
        C0NX9 c0nx9;
        ShopLiveState value2 = this.C.getValue();
        ShopLiveState.PlayState playState = null;
        if (value2 != null) {
            playState = value2.LIZ;
        }
        if (playState != ShopLiveState.PlayState.ERROR && (value = this.f7288m.getValue()) != null && (c0nx9 = value.LJI) != null && c0nx9.LIZ != null && LiveUtil.INSTANCE.isLivePluginInstalled()) {
            return true;
        }
        return false;
    }

    public final boolean cl1() {
        C0NX9 c0nx9;
        ShopHeaderVideoVO shopHeaderVideoVO;
        List<ShopHeaderVideoInfoVO> feedData;
        C0NXQ value = this.f7288m.getValue();
        if (value == null || (c0nx9 = value.LJI) == null || (shopHeaderVideoVO = c0nx9.LIZIZ) == null || (feedData = shopHeaderVideoVO.getFeedData()) == null || !(!feedData.isEmpty())) {
            return false;
        }
        return true;
    }

    public final int[] ml1() {
        if (Intrinsics.areEqual(Bl1(), Boolean.TRUE)) {
            return new int[]{-726818, -659478, -659733};
        }
        return new int[]{-1180673, -525057, -3340};
    }

    public final int ql1() {
        ECAbnormalShopBasicInfo eCAbnormalShopBasicInfo;
        ShopExtraStatus extraStatus;
        Integer extraStatusType;
        C0NXQ value = this.f7288m.getValue();
        if (value != null && (eCAbnormalShopBasicInfo = value.LIZ) != null && (extraStatus = eCAbnormalShopBasicInfo.getExtraStatus()) != null && (extraStatusType = extraStatus.getExtraStatusType()) != null) {
            return extraStatusType.intValue();
        }
        return 0;
    }

    public final int ul1() {
        C0NXQ value;
        C600620NaL c600620NaL;
        Integer num;
        if (!Intrinsics.areEqual(Bl1(), Boolean.TRUE) || ((value = this.f7288m.getValue()) != null && (c600620NaL = value.LIZIZ) != null && (num = c600620NaL.LJIIJJI) != null && num.intValue() == 5)) {
            return ExtensionsKt.LIZ(0);
        }
        return C0NV7.LIZ(24);
    }

    public final boolean yl1() {
        Integer liveStyle = this.f.getStoreUIParam().getLiveStyle();
        int type = LiveStyles.FLOATWINDOW.getType();
        if ((liveStyle == null || liveStyle.intValue() != type) && Intrinsics.areEqual(this.f7289t.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final void Zk1() {
        String string;
        Pair[] pairArr = new Pair[5];
        Integer followStatus = this.f.getFollowStatus();
        if (followStatus != null) {
            string = followStatus.toString();
        } else {
            string = null;
        }
        pairArr[0] = TuplesKt.to("follow_status", string);
        String userId = this.f.getStoreAccountParam().getUserId();
        if (userId == null) {
            userId = "";
        }
        pairArr[1] = TuplesKt.to("author_id", userId);
        pairArr[2] = TuplesKt.to("shop_id", this.f.getShopId());
        pairArr[3] = TuplesKt.to("sec_shop_id", this.f.getSecShopId());
        pairArr[4] = TuplesKt.to("temp_id", this.f.getTempId());
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        appendEventParams(mapMapOf);
        this.x4.getExtraParams().putAll(mapMapOf);
    }

    public final boolean dl1() {
        C0NXQ value;
        C0NX9 c0nx9;
        C598100NRd value2;
        List<C598120NRf> list;
        if (this.i || ECShopABSettings.LJIIIIZZ() < 1 || (value = this.f7288m.getValue()) == null || (c0nx9 = value.LJI) == null || c0nx9.LIZ == null || !LiveUtil.INSTANCE.isLivePluginInstalled() || (value2 = this.p.getValue()) == null || (list = value2.LIZIZ) == null) {
            return false;
        }
        for (Object obj : list) {
            if (((C598120NRf) obj).LIZLLL == TabEnum.LIVE_TAB.getType()) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final Map<String, Object> ll1() {
        String anchorId;
        Pair[] pairArr = new Pair[4];
        String shopId = this.f.getShopId();
        String str = "";
        if (shopId == null) {
            shopId = "";
        }
        pairArr[0] = TuplesKt.to("shop_id", shopId);
        pairArr[1] = TuplesKt.to("category", "umeng");
        StoreV3LiveRoomVO value = this.s.getValue();
        String roomId = null;
        if (value != null && (anchorId = value.getAnchorId()) != null) {
            str = anchorId;
        }
        pairArr[2] = TuplesKt.to("anchor_id", str);
        StoreV3LiveRoomVO value2 = this.s.getValue();
        if (value2 != null) {
            roomId = value2.getRoomId();
        }
        if (roomId == null) {
            roomId = "0";
        }
        pairArr[3] = TuplesKt.to("room_id", roomId);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final Map<String, String> ol1() {
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        linkedHashMap.put("store_type", "shop");
        String userId = this.f.getStoreAccountParam().getUserId();
        String str = "";
        if (userId == null) {
            userId = "";
        }
        linkedHashMap.put("author_id", userId);
        String shopId = this.f.getShopId();
        if (shopId == null) {
            shopId = "";
        }
        linkedHashMap.put("shop_id", shopId);
        Integer followStatus = this.f.getFollowStatus();
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("follow_status", string);
        String str2 = this.E4;
        if (str2 != null) {
            str = str2;
        }
        linkedHashMap.put("entrance_info", str);
        linkedHashMap.put("entrance_location", this.f.getEntranceLocation());
        return linkedHashMap;
    }

    @Override // X.C613820Nvd, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C604570Ngi c604570Ngi = this.T4;
        Iterator it = c604570Ngi.LIZIZ.iterator();
        while (it.hasNext()) {
            ECVideoPlayer eCVideoPlayer = (ECVideoPlayer) it.next();
            eCVideoPlayer.LJIJ();
            eCVideoPlayer.LJIIL();
        }
        for (T t2 : c604570Ngi.LIZJ) {
            t2.LJIJ();
            t2.LJIIL();
        }
        tl1().LIZLLL();
        ((ArrayList) this.U4).clear();
    }

    public final void il1() {
        Observable observableIo2main;
        ECStoreParam storeParam = this.f;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        if (StringsKt__StringsKt.isBlank(storeParam.getSecShopId()) || StringsKt__StringsKt.isBlank("shop_moment")) {
            if (ECAppInfoService.INSTANCE.isDebug()) {
                ECLocalError eCLocalError = ECLocalError.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("店铺网络接口/shop/refresh/检验失败，下面的值可能为空，sec_shop_id: ");
                sb.append(storeParam.getSecShopId());
                sb.append(", scene: ");
                sb.append("shop_moment");
                ECLocalError.i$default(eCLocalError, "SHOP_API_MONITOR_HELPER_TOAST", StringBuilderCache.release(sb), null, null, 12, null);
            } else {
                ECShopApiEmptyParamsErrorEvent eCShopApiEmptyParamsErrorEvent = new ECShopApiEmptyParamsErrorEvent();
                eCShopApiEmptyParamsErrorEvent.setApiPath("/shop/refresh/");
                eCShopApiEmptyParamsErrorEvent.setEmptyParams(C0NVJ.LIZIZ(TuplesKt.to("sec_shop_id", storeParam.getSecShopId()), TuplesKt.to(Scene.SCENE_SERVICE, "shop_moment")));
            }
        }
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
        if (eCStoreApi != null) {
            String secShopId = this.f.getSecShopId();
            String str = (String) this.f.getPassThroughParam("pass_through_api");
            if (str == null) {
                str = "";
            }
            Observable<ECStoreRefreshResponse> observableRefreshTab = eCStoreApi.refreshTab(secShopId, "shop_moment", str);
            if (observableRefreshTab != null && (observableIo2main = SchedulerUtilKt.io2main(observableRefreshTab)) != null) {
                observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(184), 81), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(185), 81));
            }
        }
    }

    public final void jl1() {
        Observable observableSubscribeOn;
        this.y4 = null;
        this.l.setValue(LoadStatus.Initialize);
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIJ() != 5 && ECShopABSettings.LJIIJ() != 100) {
            Observable<R> map = this.g.LIZ(this.f, 0, "/shop/bff/tab/").map(new AFunctionS447S0100000_14(new ALambdaS898S0100000_14(this, 404), 11));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            observableSubscribeOn = SchedulerUtilKt.io2main(map);
        } else {
            observableSubscribeOn = this.g.LIZ(this.f, 0, "/shop/bff/tab/").map(new AFunctionS447S0100000_14(new ALambdaS898S0100000_14(this, 403), 11)).subscribeOn(Schedulers.io());
        }
        Disposable disposableSubscribe = observableSubscribeOn.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 401), 81), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 402), 81));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    public final String pl1() {
        Integer liveType;
        String anchorId;
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[7];
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("store_type", "shop");
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("product_source_page", this.f.getEntranceLocation());
        String storeSourcePage = this.f.getStoreSourcePage();
        String str = "";
        if (storeSourcePage == null) {
            storeSourcePage = "";
        }
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
        String storeSourceMethod = this.f.getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "";
        }
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
        String storeGroupType = this.f.getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
        StoreV3LiveRoomVO value = this.s.getValue();
        if (value != null && (anchorId = value.getAnchorId()) != null) {
            str = anchorId;
        }
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("from_anchor_id", str);
        jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("ecom_scene_id", "1003");
        JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
        StoreV3LiveRoomVO value2 = this.s.getValue();
        if (value2 != null && (liveType = value2.getLiveType()) != null) {
            jSONObjectJsonObj.put("live_type", String.valueOf(liveType.intValue()));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
    }

    public final void Al1() {
        String string;
        String str;
        String str2;
        Pair[] pairArr = new Pair[18];
        pairArr[0] = TuplesKt.to("author_id", this.f.getStoreAccountParam().getUserId());
        pairArr[1] = TuplesKt.to("sec_author_id", this.f.getStoreAccountParam().getSecUserId());
        pairArr[2] = TuplesKt.to("shop_id", this.f.getShopId());
        pairArr[3] = TuplesKt.to("sec_shop_id", this.f.getSecShopId());
        pairArr[4] = TuplesKt.to("enter_from", this.f.getEnterFrom());
        pairArr[5] = TuplesKt.to("entrance_location", this.f.getEntranceLocation());
        pairArr[6] = TuplesKt.to("store_source_page", this.f.getStoreSourcePage());
        pairArr[7] = TuplesKt.to("store_source_method", this.f.getStoreSourceMethod());
        pairArr[8] = TuplesKt.to("store_group_type", this.f.getStoreGroupType());
        pairArr[9] = TuplesKt.to("live_anchor_id", this.f.getLiveAnchorId());
        pairArr[10] = TuplesKt.to("page_name", this.f.getPageName());
        pairArr[11] = TuplesKt.to("source_page", this.f.getPageName());
        Integer followStatus = this.f.getFollowStatus();
        if (followStatus != null) {
            string = followStatus.toString();
        } else {
            string = null;
        }
        pairArr[12] = TuplesKt.to("follow_status", string);
        if (this.f.isPreview()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[13] = TuplesKt.to("is_enter_preview", str);
        pairArr[14] = TuplesKt.to("page_type", this.f.getPageType());
        pairArr[15] = TuplesKt.to("store_type", "shop");
        pairArr[16] = TuplesKt.to("entrance_info", this.E4);
        if (this.i) {
            str2 = "seven_split";
        } else {
            str2 = "";
        }
        pairArr[17] = TuplesKt.to("modal", str2);
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        this.N4 = MapsKt__MapsKt.toMutableMap(mapMapOf);
        initEventContext(mapMapOf);
        this.x4.getExtraParams().putAll(mapMapOf);
    }

    /* JADX WARN: Type inference failed for: r0v99, types: [X.0Ngi] */
    public ECStoreViewModel() {
        super(0);
        this.f = new ECStoreParam("");
        this.g = new ECStoreDataSource();
        this.h = new C0NOK();
        this.j = "";
        this.k = new C602430NdG<>(7, false);
        this.l = new C602430NdG<>(7, false);
        this.f7288m = new C602430NdG<>(7, false);
        this.n = new C602430NdG<>(6, true);
        this.o = new C602430NdG<>(7, false);
        this.p = new C602430NdG<>(7, false);
        this.q = new C602430NdG<>(7, false);
        this.r = new C602430NdG<>(7, false);
        this.s = new C602430NdG<>(7, false);
        this.f7289t = new C602430NdG<>(7, false);
        this.u = new C602430NdG<>(7, false);
        this.v = new C602430NdG<>(7, false);
        this.w = new C602430NdG<>(7, false);
        this.x = new C602430NdG<>(7, false);
        this.y = new C602430NdG<>(7, false);
        this.z = new C602430NdG<>(7, false);
        this.A = new C602430NdG<>(7, false);
        this.B = new C602430NdG<>(7, false);
        this.C = new C602430NdG<>(7, false);
        this.F = new C602430NdG<>(7, false);
        this.G = new C602430NdG<>(7, false);
        this.H = new ConcurrentHashMap<>();
        this.f7284J = new C602430NdG<>(7, false);
        this.K = new C602430NdG<>(7, false);
        this.L = new C602430NdG<>(7, false);
        this.M = new C602430NdG<>(7, false);
        this.N = new C602430NdG<>(7, false);
        this.P = new C602430NdG<>(7, false);
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(448));
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 547));
        this.V = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(447));
        this.f7286X = new C602430NdG<>(7, false);
        this.P0 = new C602430NdG<>(7, false);
        this.b1 = new C605700NiX();
        Boolean bool = Boolean.FALSE;
        this.g1 = bool;
        this.v1 = new C602430NdG<>(7, false);
        this.x1 = new C602430NdG<>(7, false);
        this.y1 = new C602430NdG<>(7, false);
        this.C1 = new C602430NdG<>(7, false);
        this.T1 = new C602430NdG<>(7, false);
        this.V1 = new C602430NdG<>(7, false);
        this.b2 = new LinkedHashMap();
        this.g2 = new C602430NdG<>(7, false);
        this.p2 = new C602640Ndb(new ALambdaS845S0100000_14(this, 545));
        this.u2 = new ECShopHeaderVideoManager();
        this.v2 = new C602430NdG<>(7, false);
        this.x2 = new C602430NdG<>(7, false);
        this.y2 = new C602430NdG<>(7, false);
        this.C2 = new C602430NdG<>(7, false);
        this.P2 = new C602430NdG<>(7, false);
        this.T2 = new C602430NdG<>(7, false);
        this.V2 = new C602430NdG<>(7, false);
        this.o3 = new C602430NdG<>(7, false);
        this.C3 = new C602430NdG<>(7, false);
        this.G3 = new C602430NdG<>(7, false);
        this.H3 = new C602430NdG<>(7, false);
        this.P3 = new C602430NdG<>(7, false);
        this.V3 = new C602430NdG<>(7, false);
        C602430NdG<Integer> c602430NdG = new C602430NdG<>(7, false);
        c602430NdG.setValue(1);
        this.k4 = c602430NdG;
        C602430NdG<Boolean> c602430NdG2 = new C602430NdG<>(7, false);
        c602430NdG2.setValue(bool);
        this.l4 = c602430NdG2;
        this.m4 = new C600940Nar();
        this.n4 = new C602430NdG<>(3, false);
        this.p4 = new C602430NdG<>(7, false);
        this.q4 = new C602430NdG<>(7, false);
        this.r4 = new C602430NdG<>(7, false);
        C602430NdG<Boolean> c602430NdG3 = new C602430NdG<>(3, false);
        c602430NdG3.setValue(bool);
        this.s4 = c602430NdG3;
        AFLambdaS311S0000000_14.get$arr$(445);
        this.v4 = new C602430NdG<>(7, false);
        this.w4 = new C602430NdG<>(7, false);
        this.x4 = new StoreEventContext(this);
        this.A4 = new C602590NdW();
        this.B4 = new C602430NdG<>(7, false);
        this.C4 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(446));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.D4 = string;
        C602430NdG<Boolean> c602430NdG4 = new C602430NdG<>(7, false);
        c602430NdG4.setValue(bool);
        this.G4 = c602430NdG4;
        this.H4 = new StoreSizeConfig(this);
        new C602430NdG(7, false);
        this.I4 = new C602430NdG<>(7, false);
        C602430NdG<Boolean> c602430NdG5 = new C602430NdG<>(7, false);
        c602430NdG5.setValue(bool);
        this.K4 = c602430NdG5;
        this.O4 = new C602430NdG<>(7, false);
        this.P4 = true;
        this.R4 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(444));
        this.T4 = new C605710NiY<ECVideoPlayer>() { // from class: X.0Ngi
        };
        this.U4 = new ArrayList();
    }

    public final Map<String, String> el1() {
        Integer num;
        String strLIZIZ;
        String string;
        String string2;
        Pair pair;
        Pair pair2;
        Pair pair3;
        Pair pair4;
        Pair pair5;
        Pair pair6;
        JSONObject jSONObjectOrNull;
        String creativeId;
        C600060NYr c600060NYr;
        C598120NRf c598120NRfLIZIZ = C0NS2.LIZIZ(this.f, this.p.getValue());
        C0NXQ value = this.f7288m.getValue();
        String logExtra = null;
        if (value != null && (c600060NYr = value.LJ) != null) {
            num = c600060NYr.LIZ;
        } else {
            num = null;
        }
        Pair[] pairArr = new Pair[26];
        if (c598120NRfLIZIZ != null) {
            strLIZIZ = c598120NRfLIZIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        pairArr[0] = TuplesKt.to("loading_tab", strLIZIZ);
        pairArr[1] = TuplesKt.to("store_type", "shop");
        pairArr[2] = TuplesKt.to("author_id", this.f.getStoreAccountParam().getUserId());
        pairArr[3] = TuplesKt.to("shop_id", this.f.getShopId());
        pairArr[4] = TuplesKt.to("sec_shop_id", this.f.getSecShopId());
        Integer followStatus = this.f.getFollowStatus();
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = "";
        }
        pairArr[5] = TuplesKt.to("follow_status", string);
        pairArr[6] = TuplesKt.to("entrance_location", this.f.getEntranceLocation());
        pairArr[7] = TuplesKt.to("store_source_page", this.f.getStoreSourcePage());
        pairArr[8] = TuplesKt.to("store_source_method", this.f.getStoreSourceMethod());
        pairArr[9] = TuplesKt.to("store_group_type", this.f.getStoreGroupType());
        pairArr[10] = TuplesKt.to("which_account", this.f.getWhichAccount());
        pairArr[11] = TuplesKt.to("page_type", this.f.getPageType());
        if (num == null || (string2 = num.toString()) == null) {
            string2 = "";
        }
        pairArr[12] = TuplesKt.to("product_count", string2);
        pairArr[13] = TuplesKt.to("search_params", this.f.getSearchParams());
        pairArr[14] = TuplesKt.to("pre_product_id", this.f.getPreProductId());
        pairArr[15] = TuplesKt.to("pre_room_id", this.f.getPreRoomId());
        pairArr[16] = TuplesKt.to("pre_group_id", this.f.getPreGroupId());
        pairArr[17] = TuplesKt.to("ecom_json_str", this.f.getEcomJsonStr());
        pairArr[18] = TuplesKt.to("ecom_pitaya_json_str", this.f.getEcomPitayaJsonStr());
        pairArr[19] = TuplesKt.to("module_label", this.f.getModuleLabel());
        if (this.f.isEcShare()) {
            pair = TuplesKt.to("share_content", this.f.getShareContent());
        } else {
            pair = TuplesKt.to("", "");
        }
        pairArr[20] = pair;
        if (this.f.isEcShare()) {
            pair2 = TuplesKt.to("share_object", this.f.getShareObject());
        } else {
            pair2 = TuplesKt.to("", "");
        }
        pairArr[21] = pair2;
        if (this.f.isLuban()) {
            pair3 = TuplesKt.to("tag", "views_product_item");
        } else {
            pair3 = TuplesKt.to("", "");
        }
        pairArr[22] = pair3;
        if (this.f.isLuban()) {
            ECAdLogExtra adLogExtra = this.f.getAdLogExtra();
            if (adLogExtra != null) {
                creativeId = adLogExtra.getCreativeId();
            } else {
                creativeId = null;
            }
            pair4 = TuplesKt.to("value", String.valueOf(creativeId));
        } else {
            pair4 = TuplesKt.to("", "");
        }
        pairArr[23] = pair4;
        if (this.f.isLuban()) {
            pair5 = TuplesKt.to("category", "umeng");
        } else {
            pair5 = TuplesKt.to("", "");
        }
        pairArr[24] = pair5;
        if (this.f.isLuban()) {
            ECAdLogExtra adLogExtra2 = this.f.getAdLogExtra();
            if (adLogExtra2 != null) {
                logExtra = adLogExtra2.getLogExtra();
            }
            pair6 = TuplesKt.to("log_extra", logExtra);
        } else {
            pair6 = TuplesKt.to("", "");
        }
        pairArr[25] = pair6;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String enterStoreEvent = this.f.getEnterStoreEvent();
        if (enterStoreEvent != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(enterStoreEvent)) != null) {
            mapMutableMapOf.putAll(C0NYP.LJFF(jSONObjectOrNull));
        }
        return mapMutableMapOf;
    }

    public final View kl1(ShopContainerType type) {
        C0NXF<? extends View> c0nxf;
        Intrinsics.checkNotNullParameter(type, "type");
        C0NXE c0nxeRl1 = rl1();
        if (c0nxeRl1 != null && (c0nxf = c0nxeRl1.LIZLLL.get(type)) != null) {
            return c0nxf.LIZ;
        }
        return null;
    }

    public final void Gl1(C598100NRd c598100NRd) {
        C599400NWd c599400NWd;
        C599400NWd c599400NWd2;
        ECStorePerfMonitor eCStorePerfMonitor = this.L4;
        if (eCStorePerfMonitor != null && (c599400NWd2 = eCStorePerfMonitor.LJIIJ) != null) {
            c599400NWd2.LIZJ(7, null);
        }
        this.p.setValue(c598100NRd);
        Al1();
        Zk1();
        final ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 546);
        ArchTaskExecutor.getInstance().postToMainThread(new Runnable(aLambdaS845S0100000_14) { // from class: X.0NXA
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS845S0100000_14, "function");
                this.a = aLambdaS845S0100000_14;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
        ECStorePerfMonitor eCStorePerfMonitor2 = this.L4;
        if (eCStorePerfMonitor2 != null && (c599400NWd = eCStorePerfMonitor2.LJIIJ) != null) {
            c599400NWd.LIZJ(8, null);
        }
    }

    public final void Hl1(float f) {
        int i;
        this.C1.setValue(Float.valueOf(f));
        double d = f;
        if (d > 0.95d) {
            i = 0;
        } else if (d < 0.05d) {
            i = 1;
        } else {
            i = 2;
        }
        this.T1.setValue(Integer.valueOf(i));
    }

    public final void fl1(String str) {
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(this.g.LIZLLL(this.f, str)).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 396), 81), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(182), 81));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    public final void hl1(boolean z) {
        this.k.setValue(LoadStatus.InitializeError);
        if (!z) {
            C0NU4.LIZLLL("open_failed", null, null, this.F4);
        }
        JSONObject jSONObject = this.F4;
        Map<String, Object> mapLl1 = ll1();
        mapLl1.put("enter_from", this.f.getEnterFrom());
        C0NU4.LJ("load_fail", "shop", "shop_window_ad", mapLl1, jSONObject);
    }

    public final C598120NRf vl1(Integer num) {
        List<C598120NRf> list;
        C598100NRd value = this.p.getValue();
        if (value != null && (list = value.LIZIZ) != null) {
            for (C598120NRf c598120NRf : list) {
                int i = c598120NRf.LIZLLL;
                if (num != null && i == num.intValue()) {
                    return c598120NRf;
                }
                List<C598120NRf> list2 = c598120NRf.LIZIZ;
                if (list2 != null) {
                    for (C598120NRf c598120NRf2 : list2) {
                        int i2 = c598120NRf2.LIZLLL;
                        if (num != null && i2 == num.intValue()) {
                            return c598120NRf2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final C0NO0 El1(CommerceBaseResponse commerceBaseResponse) {
        C598100NRd c598100NRdLIZ;
        ArrayList arrayList;
        if (commerceBaseResponse.getStatusCode() != 0) {
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(this.f.getLifecycleMonitorId()));
            if (c599500NWnLIZ != null) {
                c599500NWnLIZ.LJI(null, commerceBaseResponse);
            }
            return new C0NO0(commerceBaseResponse.getStatusCode(), null);
        }
        if ((commerceBaseResponse instanceof ECStoreHomeTabResponseTabkit) && (c598100NRdLIZ = C598090NRc.LIZ((ECStoreHomeTabResponseTabkit) commerceBaseResponse)) != null) {
            C599500NWn c599500NWnLIZ2 = C0NVU.LIZ(Long.valueOf(this.f.getLifecycleMonitorId()));
            if (c599500NWnLIZ2 != null) {
                c599500NWnLIZ2.LJJJIL(this.f, c598100NRdLIZ, commerceBaseResponse);
            }
            this.f.setTempId(c598100NRdLIZ.LIZLLL);
            this.f.setTabPerfLogExtra(c598100NRdLIZ.LJ);
            List<C598120NRf> list = c598100NRdLIZ.LIZIZ;
            if (list == null) {
                return new C0NO0(commerceBaseResponse.getStatusCode(), null);
            }
            TabEnum[] tabEnumArrValues = TabEnum.values();
            HashSet hashSet = new HashSet();
            for (TabEnum tabEnum : tabEnumArrValues) {
                hashSet.add(Integer.valueOf(tabEnum.getType()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                C598120NRf c598120NRf = (C598120NRf) obj;
                if (hashSet.contains(Integer.valueOf(c598120NRf.LIZLLL)) || c598120NRf.LJ() || c598120NRf.LJI()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C598120NRf c598120NRf2 = (C598120NRf) it.next();
                List<C598120NRf> list2 = c598120NRf2.LIZIZ;
                if (list2 != null && !list2.isEmpty()) {
                    List<C598120NRf> list3 = c598120NRf2.LIZIZ;
                    if (list3 != null) {
                        arrayList = new ArrayList();
                        for (Object obj2 : list3) {
                            C598120NRf c598120NRf3 = (C598120NRf) obj2;
                            if (hashSet.contains(Integer.valueOf(c598120NRf3.LIZLLL)) || c598120NRf3.LJ() || c598120NRf3.LJI()) {
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    c598120NRf2.LIZIZ = arrayList;
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                C598120NRf c598120NRf4 = (C598120NRf) it2.next();
                List<C598120NRf> list4 = c598120NRf4.LIZIZ;
                if (list4 != null && (!list4.isEmpty())) {
                    arrayList3.addAll(list4);
                } else {
                    arrayList3.add(c598120NRf4);
                }
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                C598120NRf c598120NRf5 = (C598120NRf) it3.next();
                if (c598120NRf5.LIZLLL == TabEnum.BIGSALE_TAB.getType()) {
                    Map<Integer, TabStyle> tabStyles = this.f.getTabStyles();
                    Integer numValueOf = Integer.valueOf(c598120NRf5.LIZLLL);
                    TabStyle tabStyle = new TabStyle();
                    tabStyle.setTemplateId(c598120NRf5.LJIJJLI);
                    tabStyles.put(numValueOf, tabStyle);
                }
                if (c598120NRf5.LIZLLL == TabEnum.SELECTION_TAB.getType()) {
                    Map<Integer, TabStyle> tabStyles2 = this.f.getTabStyles();
                    Integer numValueOf2 = Integer.valueOf(c598120NRf5.LIZLLL);
                    TabStyle tabStyle2 = new TabStyle();
                    tabStyle2.setTemplateId(c598120NRf5.LJIJJLI);
                    tabStyles2.put(numValueOf2, tabStyle2);
                }
                if (c598120NRf5.LJIIIIZZ()) {
                    this.f.getProductBasicRequestParam().setCursor(c598120NRf5.LJIIZILJ);
                }
            }
            c598100NRdLIZ.LIZIZ = arrayList2;
            return new C0NO0(commerceBaseResponse.getStatusCode(), c598100NRdLIZ);
        }
        return new C0NO0(commerceBaseResponse.getStatusCode(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gl1(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel.gl1(android.content.Context):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x03f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wl1(com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock r11) {
        /*
            Method dump skipped, instructions count: 1315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel.wl1(com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock):void");
    }

    public final void onLynxEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        InterfaceC596590NLi interfaceC596590NLi = this.b4;
        if (interfaceC596590NLi != null) {
            interfaceC596590NLi.onEvent(eventName, jSONObject);
        }
    }

    public final void Jl1(ShopMarketingScene scene, Function1<? super C599670NXe, Unit> function1) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(this.g.LIZLLL(this.f, scene.getValue())).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS237S0300000_14(scene, (ShopMarketingScene) function1, (Function1<? super C599670NXe, Unit>) this, (ECStoreViewModel) 44), 81), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(186), 81));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    public final void Kl1(ShopContainerType type, C0NXG config) {
        C0NXF<? extends View> c0nxf;
        List list;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(config, "config");
        C0NXE c0nxeRl1 = rl1();
        if (c0nxeRl1 != null && (c0nxf = c0nxeRl1.LIZLLL.get(type)) != null && c0nxf.LIZ(config, true) && (list = (List) ((LinkedHashMap) c0nxeRl1.LJFF).get(type)) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C0NXD) it.next()).LIZ(type, config);
            }
        }
    }

    public final void Fl1(ShopContainerType type, C0NXD listener, boolean z) {
        C0NXF<? extends View> c0nxf;
        C0NXG c0nxg;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0NXE c0nxeRl1 = rl1();
        if (c0nxeRl1 != null) {
            if (((LinkedHashMap) c0nxeRl1.LJFF).get(type) == null) {
                c0nxeRl1.LJFF.put(type, new ArrayList());
            }
            List list = (List) ((LinkedHashMap) c0nxeRl1.LJFF).get(type);
            if (list != null) {
                list.add(listener);
            }
            if (z && (c0nxf = c0nxeRl1.LIZLLL.get(type)) != null && (c0nxg = c0nxf.LIZIZ) != null) {
                listener.LIZ(type, c0nxg);
            }
        }
    }

    public final void zl1(Context context, ECStoreParam storeParam, Uri uri, String str, JSONObject jSONObject, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        this.Q = System.currentTimeMillis();
        this.f = storeParam;
        this.p1 = str2;
        C0NVU.LIZ(Long.valueOf(storeParam.getLifecycleMonitorId()));
        StorePreloadLifecycle storePreloadLifecycle = null;
        this.E4 = EcomBcmTracker.appendEntranceInfo(null, str, AppendScene.EnterStorePage);
        this.i = storeParam.isCroppedStyle();
        this.u4 = uri;
        this.F4 = jSONObject;
        this.L4 = C599520NWp.LIZ(Long.valueOf(storeParam.getLifecycleMonitorId()));
        C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(storeParam.getLifecycleMonitorId()));
        if (c599500NWnLIZ != null) {
            storePreloadLifecycle = c599500NWnLIZ.LIZLLL;
        }
        this.M4 = storePreloadLifecycle;
        Al1();
        bindMonitorId(Long.valueOf(storeParam.getLifecycleMonitorId()));
        StoreSizeConfig storeSizeConfig = this.H4;
        storeSizeConfig.getClass();
        storeSizeConfig.LJIJJ = C357840Dtj.LIZIZ(24);
        storeSizeConfig.LJIJJLI = C357840Dtj.LIZIZ(8);
        storeSizeConfig.LJIL = 0;
        storeSizeConfig.LJJI = 0;
        storeSizeConfig.LJJ = 0;
        if (storeSizeConfig.LIZ.i) {
            Math.abs(((Number) storeSizeConfig.LIZJ.getValue()).intValue() - storeSizeConfig.LIZLLL());
        }
        storeSizeConfig.getClass();
        storeSizeConfig.LIZIZ();
        storeSizeConfig.LIZLLL();
        ((Number) storeSizeConfig.LJI.getValue()).intValue();
        storeSizeConfig.LIZJ();
        storeSizeConfig.getClass();
        storeSizeConfig.LIZIZ();
        storeSizeConfig.LJ();
        storeSizeConfig.LIZLLL();
        storeSizeConfig.LIZJ();
        storeSizeConfig.LIZIZ();
        if (storeSizeConfig.LIZ.i) {
            storeSizeConfig.LIZ();
            storeSizeConfig.LJ();
        }
        if (storeSizeConfig.LIZ.i) {
            storeSizeConfig.LIZ();
        } else {
            storeSizeConfig.LJ();
        }
        storeSizeConfig.LJ();
        C599500NWn c599500NWnLIZ2 = C0NVU.LIZ(Long.valueOf(this.f.getLifecycleMonitorId()));
        if (c599500NWnLIZ2 != null) {
            c599500NWnLIZ2.LJII();
        }
        tl1().LIZJ(context);
        C599500NWn c599500NWnLIZ3 = C0NVU.LIZ(Long.valueOf(this.f.getLifecycleMonitorId()));
        if (c599500NWnLIZ3 != null) {
            c599500NWnLIZ3.LJIIZILJ();
        }
        StorePreloadLifecycle storePreloadLifecycle2 = this.M4;
        if (storePreloadLifecycle2 != null) {
            storePreloadLifecycle2.LJJJJJ(sl1());
        }
    }
}
