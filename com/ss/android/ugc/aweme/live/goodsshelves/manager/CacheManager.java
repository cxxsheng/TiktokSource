package com.ss.android.ugc.aweme.live.goodsshelves.manager;

import X.C010J;
import X.C1002310c54;
import X.C1GS9;
import X.C2238841CdD;
import X.C2322381Fof;
import X.C2335121GLz;
import X.C2340181GcH;
import X.C2340461Gcj;
import X.C2340901GdR;
import X.C2340991Gda;
import X.C2341291Ge4;
import X.C2341311Ge6;
import X.C2341401GeF;
import X.C2342271Gfe;
import X.C857530Xdk;
import X.InterfaceC2341271Ge2;
import Y.AConsumerS138S0100000_51;
import Y.AFunctionS482S0100000_51;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS0S2501000_51;
import kotlin.jvm.internal.ALambdaS131S1200000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes48.dex */
public final class CacheManager implements InterfaceC2341271Ge2 {
    public LiveGoodsShelvesResponse LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public String LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final List<Disposable> LJIIIZ;

    @Override // X.InterfaceC2341271Ge2
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC2341271Ge2
    public final LiveGoodsShelvesResponse LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2341271Ge2
    public final String LJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC2341271Ge2
    public final boolean LJI() {
        List<LiveGoodsShelvesCard> card_list;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.LIZ;
        if (liveGoodsShelvesResponse == null || (card_list = liveGoodsShelvesResponse.getCard_list()) == null || card_list.isEmpty() || jElapsedRealtime - this.LJ > this.LIZLLL) {
            return false;
        }
        return true;
    }

    public final boolean LJIIJ() {
        if (AccountProxyService.userService().isLogin() && this.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2341271Ge2
    public final String LJIIIIZZ() {
        List<LiveGoodsShelvesCard> card_list;
        if (LJI()) {
            return ProfileManager.VERSION;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = this.LIZ;
        if (liveGoodsShelvesResponse != null && (card_list = liveGoodsShelvesResponse.getCard_list()) != null && !card_list.isEmpty() && jElapsedRealtime - this.LJ > this.LIZLLL) {
            return "3";
        }
        return "2";
    }

    @Override // X.InterfaceC2341271Ge2
    public final void onDestroy() {
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (it.hasNext()) {
            Disposable disposable = (Disposable) it.next();
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        EventBusWrapper.unregister(this);
        LJIIIZ(null);
        this.LIZIZ = false;
        this.LJII = true;
        this.LIZLLL = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.LIZJ = 1000;
        C2322381Fof.LIZ("shelf_cache_clean", null);
    }

    @Override // X.InterfaceC2341271Ge2
    public final void LIZLLL(String str) {
        this.LJI = str;
    }

    public final boolean LJIIL(String str) {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.ll1()) {
            return true;
        }
        return false;
    }

    public CacheManager(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZJ = 1000;
        this.LIZLLL = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.LJII = true;
        this.LJIIIZ = new ArrayList();
    }

    @Override // X.InterfaceC2341271Ge2
    public final void LJIIIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        long jElapsedRealtime;
        this.LIZ = liveGoodsShelvesResponse;
        if (liveGoodsShelvesResponse != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        this.LJ = jElapsedRealtime;
        if (liveGoodsShelvesResponse == null) {
            this.LJI = null;
        }
    }

    @Subscribe
    public final void onReceiveWidgetRemoveEvent(C2340991Gda event) {
        Object obj;
        Map map;
        Intrinsics.checkNotNullParameter(event, "event");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(event.LIZ);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        Map<String, Object> mapLIZIZ = VirgoServiceImpl.LJIIIIZZ().LIZIZ("life_live_shelf_api_preload", VirgoStrategyType.Smart);
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("life_live_shelf_api_preload");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map = (Map) obj) != null && !map.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enable", String.valueOf(LJIIJ()));
            linkedHashMap.put("status", String.valueOf(LJI()));
            C2322381Fof.LIZ("shelf_cache_update_event", linkedHashMap);
            if (LJIIJ() && !LJI() && !LJIIL(event.LIZ)) {
                LJIIJJI("update", event.LIZ, null);
            }
        }
    }

    @Override // X.InterfaceC2341271Ge2
    public final void LJII(C2341401GeF config) {
        int iIntValue;
        IStrategyService iStrategyService;
        LiveData factor$default;
        Integer num;
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config.LJ, "server")) {
            this.LIZIZ = config.LIZJ();
        }
        if (Intrinsics.areEqual(config.LJ, "virgo")) {
            this.LIZLLL = config.LIZ();
            this.LIZJ = config.LJ();
            return;
        }
        try {
            iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.man.cac15", "secon", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_life_shelf_preload_strategy", 0, false, false, 12, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == -1) {
            this.LIZIZ = false;
        }
        if (config.LIZ() > 0) {
            this.LIZLLL = config.LIZ();
        }
        if (iIntValue == 0) {
            if (config.LJ() > 1000) {
                this.LIZJ = config.LJ();
            }
        } else if (iIntValue != -1) {
            this.LIZJ = iIntValue;
        }
        VirgoServiceImpl.LJIIIIZZ().LIZ("live_shelf_qps_level", Integer.valueOf(config.LIZIZ()), null);
    }

    @Override // X.InterfaceC2341271Ge2
    public final void LIZ(String uniqueKey, Map map) {
        C2340901GdR c2340901GdRKl1;
        String str;
        int iLIZIZ;
        C2340901GdR c2340901GdRKl12;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enable", String.valueOf(LJIIJ()));
        linkedHashMap.put("status", String.valueOf(LJI()));
        C2322381Fof.LIZ("shelf_cache_preload", linkedHashMap);
        if (LJIIJ() && !LJI() && !LJIIL(uniqueKey)) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ != null && (c2340901GdRKl12 = liveLocalLifeViewModelLIZ.kl1()) != null && c2340901GdRKl12.LIZJ == null) {
                c2340901GdRKl12.LIZJ = Boolean.TRUE;
                c2340901GdRKl12.LIZLLL = SystemClock.elapsedRealtime();
            }
            int iLIZIZ2 = 0;
            if (this.LJII) {
                this.LJII = false;
                LJIIJJI("preload", uniqueKey, null);
            } else {
                LJIIJJI("update", uniqueKey, null);
            }
            if (map != null) {
                Object obj = map.get("rule_key");
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                if (str.length() > 0) {
                    Object obj2 = map.get("random_time");
                    if (obj2 != null) {
                        iLIZIZ = C2238841CdD.LIZIZ(obj2);
                    } else {
                        iLIZIZ = 1000;
                    }
                    Object obj3 = map.get("delay_time");
                    if (obj3 != null) {
                        iLIZIZ2 = C2238841CdD.LIZIZ(obj3);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("random_time", String.valueOf(iLIZIZ2 + iLIZIZ));
                    linkedHashMap2.put("rule_key", str);
                    C1002310c54.LIZJ("live_life_shelf_preload_strategy", linkedHashMap2);
                }
            }
            EventBusWrapper.register(this);
            return;
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ2 == null || (c2340901GdRKl1 = liveLocalLifeViewModelLIZ2.kl1()) == null) {
            return;
        }
        C2340901GdR.LIZ(c2340901GdRKl1, AccountProxyService.userService().isLogin(), this.LIZIZ, LJI());
    }

    public final void LJIIJJI(String str, String str2, C2335121GLz c2335121GLz) {
        String string;
        String string2;
        long jNextLong;
        String enterFromMerge;
        String enterMethod;
        String actionType;
        String saleChannel;
        Map<String, String> map;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo2;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo3;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo4;
        C2340901GdR c2340901GdRKl1;
        RoomLifeGrouponInfo roomLifeGrouponInfo;
        Long aggCardId;
        MutableLiveData<C2341291Ge4> mutableLiveDataEl1;
        C2341291Ge4 value;
        C2341311Ge6 c2341311Ge6LIZLLL;
        Long lLIZ;
        if (this.LJIIIIZZ) {
            return;
        }
        Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(str2);
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source_type", "0");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str2);
        String strMl1 = null;
        if (liveLocalLifeViewModelLIZ != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ.el1()) != null && (value = mutableLiveDataEl1.getValue()) != null && (c2341311Ge6LIZLLL = value.LIZLLL()) != null && (lLIZ = c2341311Ge6LIZLLL.LIZ()) != null) {
            string = lLIZ.toString();
        } else {
            string = null;
        }
        if (roomLIZLLL != null && (roomLifeGrouponInfo = roomLIZLLL.lifeGrouponInfo) != null && (aggCardId = roomLifeGrouponInfo.getAggCardId()) != null) {
            string2 = aggCardId.toString();
        } else {
            string2 = null;
        }
        if ((((string == null || string.length() == 0) && (string = string2) == null) || string.length() == 0 || Intrinsics.areEqual(string, "null") || Intrinsics.areEqual(string, "0")) && !C010J.LIZ()) {
            return;
        }
        if (c2335121GLz != null) {
            jNextLong = c2335121GLz.LIZ;
        } else {
            jNextLong = Random.Default.nextLong(this.LIZJ);
        }
        if (liveLocalLifeViewModelLIZ != null && (c2340901GdRKl1 = liveLocalLifeViewModelLIZ.kl1()) != null && c2340901GdRKl1.LJ == null) {
            c2340901GdRKl1.LJ = Long.valueOf(jNextLong);
        }
        linkedHashMap.put("from", "2");
        linkedHashMap.put(Scene.SCENE_SERVICE, str);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(str2);
        if (c2335121GLz == null || (liveLocalLifeRoomInfo4 = c2335121GLz.LIZIZ) == null || (enterFromMerge = liveLocalLifeRoomInfo4.getEnterFromMerge()) == null) {
            enterFromMerge = liveLocalLifeRoomInfoLJFF.getEnterFromMerge();
        }
        linkedHashMap.put("enter_from_merge", enterFromMerge);
        if (c2335121GLz == null || (liveLocalLifeRoomInfo3 = c2335121GLz.LIZIZ) == null || (enterMethod = liveLocalLifeRoomInfo3.getEnterMethod()) == null) {
            enterMethod = liveLocalLifeRoomInfoLJFF.getEnterMethod();
        }
        linkedHashMap.put("enter_method", enterMethod);
        if (c2335121GLz == null || (liveLocalLifeRoomInfo2 = c2335121GLz.LIZIZ) == null || (actionType = liveLocalLifeRoomInfo2.getActionType()) == null) {
            actionType = liveLocalLifeRoomInfoLJFF.getActionType();
        }
        linkedHashMap.put("action_type", actionType);
        if (c2335121GLz == null || (liveLocalLifeRoomInfo = c2335121GLz.LIZIZ) == null || (saleChannel = liveLocalLifeRoomInfo.getSaleChannel()) == null) {
            saleChannel = liveLocalLifeRoomInfoLJFF.getSaleChannel();
        }
        linkedHashMap.put("sale_channel", saleChannel);
        if (liveLocalLifeViewModelLIZ != null) {
            Map<Integer, Map<String, String>> map2 = liveLocalLifeViewModelLIZ.z;
            if (map2 != null && (map = map2.get(1)) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (C2340461Gcj.LIZJ(entry.getValue())) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                linkedHashMap.putAll(linkedHashMap2);
            }
            strMl1 = liveLocalLifeViewModelLIZ.ml1("2");
        }
        if (C2340461Gcj.LIZJ(strMl1)) {
            linkedHashMap.put("traffic_level", strMl1);
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.LIVE_SHELF);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        this.LJFF = SystemClock.elapsedRealtime();
        Single singleCompose = Single.timer(jNextLong, TimeUnit.MILLISECONDS).flatMap(new AFunctionS482S0100000_51((Function1) new ALambdaS0S2501000_51(this, (CacheManager) str2, string, (String) (zIsLocationEnabled ? 1 : 0), (int) c2335121GLz, (C2335121GLz) roomLIZLLL, (Room) linkedHashMap, mapLIZ, (Map<String, String>) 0), 14)).map(new AFunctionS482S0100000_51((Function1) new ALambdaS935S0100000_51(this, 213), 14)).compose(new SingleTransformer() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.manager.CacheManager$getLiveGoodsShelvesList$5
            @Override // io.reactivex.SingleTransformer
            public final SingleSource<LiveGoodsShelvesResponse> apply(Single<LiveGoodsShelvesResponse> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.flatMap(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(88), 14));
            }
        });
        long times = C2340181GcH.LIZ.LIZIZ().getTimes();
        final ALambdaS523S0200000_51 aLambdaS523S0200000_51 = new ALambdaS523S0200000_51(this, (CacheManager) linkedHashMap, (Map<String, String>) 32);
        Disposable disposableSubscribe = singleCompose.retry(times, new Predicate(aLambdaS523S0200000_51) { // from class: X.1GeL
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS523S0200000_51, "function");
                this.a = aLambdaS523S0200000_51;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS131S1200000_51(this, (CacheManager) str2, (String) linkedHashMap, (Map<String, String>) 7), 37), new AConsumerS138S0100000_51((Function1) new ALambdaS523S0200000_51(this, (CacheManager) linkedHashMap, (Map<String, String>) 33), 37));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((ArrayList) this.LJIIIZ).add(disposableSubscribe);
    }

    public final void LJIILIIL(int i, String str, C1GS9 c1gs9, String str2) {
        if (this.LJFF > 0) {
            C2342271Gfe.LIZLLL(SystemClock.elapsedRealtime() - this.LJFF, "fail", i, str, false, c1gs9.LIZ, "live_shelf_preload", str2, null, null, null, null, 3840);
            this.LJFF = 0L;
        }
    }

    @Override // X.InterfaceC2341271Ge2
    public final void LJFF(long j, String uniqueKey, String anchorId, String enterFromMerge, String enterMethod, String actionType, String enterLocalLifeParams) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(enterLocalLifeParams, "enterLocalLifeParams");
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo = new LiveLocalLifeRoomInfo();
        liveLocalLifeRoomInfo.setRoomId(String.valueOf(j));
        liveLocalLifeRoomInfo.setAnchorId(anchorId);
        liveLocalLifeRoomInfo.setEnterFromMerge(enterFromMerge);
        liveLocalLifeRoomInfo.setEnterMethod(enterMethod);
        liveLocalLifeRoomInfo.setActionType(actionType);
        liveLocalLifeRoomInfo.setEnterLocalLifeLiveParams(enterLocalLifeParams);
        LJIIJJI("preload", uniqueKey, new C2335121GLz(liveLocalLifeRoomInfo));
    }
}
