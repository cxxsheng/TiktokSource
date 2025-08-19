package com.ss.android.ugc.aweme.live.goodsshelves.manager;

import X.C010G;
import X.C010J;
import X.C1002310c54;
import X.C1GS9;
import X.C21285618Bn;
import X.C2238841CdD;
import X.C2321471FnC;
import X.C2321491FnE;
import X.C2322381Fof;
import X.C2335121GLz;
import X.C2340181GcH;
import X.C2340461Gcj;
import X.C2340901GdR;
import X.C2340991Gda;
import X.C2341291Ge4;
import X.C2341311Ge6;
import X.C2341401GeF;
import X.C2341571GeW;
import X.C2341741Gen;
import X.C2342271Gfe;
import X.C857530Xdk;
import X.InterfaceC2341271Ge2;
import Y.AConsumerS138S0100000_51;
import Y.AFunctionS482S0100000_51;
import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS0S2501000_51;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes48.dex */
public final class PagedCacheManager implements InterfaceC2341271Ge2 {
    public final String LIZ;
    public LiveGoodsShelvesResponse LIZIZ;
    public boolean LIZJ;
    public C2321491FnE LIZLLL;
    public final Lazy LJ;
    public boolean LJFF;
    public int LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public volatile String LJIILIIL;
    public final Map<String, Function1<List<Map<String, Object>>, Unit>> LJIILJJIL;
    public final List<Disposable> LJIILL;
    public C2341571GeW LJIILLIIL;
    public C2341571GeW LJIIZILJ;
    public final Lazy LJIJ;

    @Override // X.InterfaceC2341271Ge2
    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2341271Ge2
    public final LiveGoodsShelvesResponse LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2341271Ge2
    public final String LJ() {
        return this.LJIIJ;
    }

    public final boolean LJIIJ() {
        if (AccountProxyService.userService().isLogin() && this.LJFF) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2341271Ge2
    public final void onDestroy() {
        this.LJIIL = false;
        this.LIZJ = false;
        Iterator it = ((ArrayList) this.LJIILL).iterator();
        while (it.hasNext()) {
            Disposable disposable = (Disposable) it.next();
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
        }
        EventBusWrapper.unregister(this);
        LJIIIZ(null);
        this.LJFF = false;
        this.LJIIJJI = true;
        this.LJII = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.LJI = 1000;
        C2322381Fof.LIZ("shelf_cache_clean", null);
    }

    @Override // X.InterfaceC2341271Ge2
    public final boolean LJI() {
        C2341571GeW c2341571GeW;
        C2341741Gen c2341741Gen;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        List<LiveGoodsShelvesCard> card_list;
        C2341741Gen c2341741Gen2;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2341571GeW c2341571GeW2 = this.LJIILLIIL;
        List<LiveGoodsShelvesCard> card_list2 = null;
        if (c2341571GeW2 != null && (c2341741Gen2 = c2341571GeW2.LIZ) != null && (liveGoodsShelvesResponse2 = c2341741Gen2.e) != null) {
            card_list2 = liveGoodsShelvesResponse2.getCard_list();
        }
        if (((card_list2 == null || card_list2.isEmpty()) && ((c2341571GeW = this.LJIIZILJ) == null || (c2341741Gen = c2341571GeW.LIZ) == null || (liveGoodsShelvesResponse = c2341741Gen.e) == null || (card_list = liveGoodsShelvesResponse.getCard_list()) == null || card_list.isEmpty())) || jElapsedRealtime - this.LJIIIIZZ > this.LJII) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2341271Ge2
    public final String LJIIIIZZ() {
        C2341571GeW c2341571GeW;
        C2341741Gen c2341741Gen;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        List<LiveGoodsShelvesCard> card_list;
        C2341741Gen c2341741Gen2;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse2;
        if (LJI()) {
            return ProfileManager.VERSION;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2341571GeW c2341571GeW2 = this.LJIILLIIL;
        List<LiveGoodsShelvesCard> card_list2 = null;
        if (c2341571GeW2 != null && (c2341741Gen2 = c2341571GeW2.LIZ) != null && (liveGoodsShelvesResponse2 = c2341741Gen2.e) != null) {
            card_list2 = liveGoodsShelvesResponse2.getCard_list();
        }
        if (((card_list2 == null || card_list2.isEmpty()) && ((c2341571GeW = this.LJIIZILJ) == null || (c2341741Gen = c2341571GeW.LIZ) == null || (liveGoodsShelvesResponse = c2341741Gen.e) == null || (card_list = liveGoodsShelvesResponse.getCard_list()) == null || card_list.isEmpty())) || jElapsedRealtime - this.LJIIIIZZ <= this.LJII) {
            return "2";
        }
        return "3";
    }

    @Override // X.InterfaceC2341271Ge2
    public final void LIZLLL(String str) {
        this.LJIIJ = str;
    }

    public final boolean LJIIL(String str) {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.ll1()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2341271Ge2
    public final void LJIIIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        long jElapsedRealtime;
        this.LIZIZ = liveGoodsShelvesResponse;
        if (liveGoodsShelvesResponse != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        this.LJIIIIZZ = jElapsedRealtime;
        if (liveGoodsShelvesResponse == null) {
            this.LJIIJ = null;
        }
    }

    public PagedCacheManager(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(331));
        this.LJI = 1000;
        this.LJII = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.LJIIJJI = true;
        this.LJIILIIL = "";
        this.LJIILJJIL = new LinkedHashMap();
        this.LJIILL = new ArrayList();
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 394));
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
                this.LJIILLIIL = null;
                this.LJIIIIZZ = 0L;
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
            this.LJFF = config.LIZJ();
        }
        if (Intrinsics.areEqual(config.LJ, "virgo")) {
            this.LJII = config.LIZ();
            this.LJI = config.LJ();
            return;
        }
        try {
            iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.man.PagedCacheManager", "secon", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_life_shelf_preload_strategy", 0, false, false, 12, null)) != null && (num = (Integer) factor$default.getValue()) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == -1) {
            this.LJFF = false;
        }
        if (config.LIZ() > 0) {
            this.LJII = config.LIZ();
        }
        if (iIntValue == 0) {
            if (config.LJ() > 1000) {
                this.LJI = config.LJ();
            }
        } else if (iIntValue != -1) {
            this.LJI = iIntValue;
        }
        VirgoServiceImpl.LJIIIIZZ().LIZ("live_shelf_qps_level", Integer.valueOf(config.LIZIZ()), null);
    }

    @Override // X.InterfaceC2341271Ge2
    public final void LIZ(String uniqueKey, Map map) {
        C2340901GdR c2340901GdRKl1;
        String str;
        int iLIZIZ;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2321471FnC c2321471FnCHl1;
        C2340901GdR c2340901GdRKl12;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enable", String.valueOf(LJIIJ()));
        linkedHashMap.put("status", String.valueOf(LJI()));
        C2322381Fof.LIZ("shelf_cache_preload", linkedHashMap);
        if (LJIIJ() && !LJI() && !LJIIL(uniqueKey)) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ2 != null && (c2340901GdRKl12 = liveLocalLifeViewModelLIZ2.kl1()) != null && c2340901GdRKl12.LIZJ == null) {
                c2340901GdRKl12.LIZJ = Boolean.TRUE;
                c2340901GdRKl12.LIZLLL = SystemClock.elapsedRealtime();
            }
            int iLIZIZ2 = 0;
            if (this.LJIIJJI) {
                this.LJIIJJI = false;
                if (C010G.LIZ() && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey)) != null && (c2321471FnCHl1 = liveLocalLifeViewModelLIZ.hl1()) != null) {
                    Context contextLIZ = C21285618Bn.LIZ(uniqueKey);
                    if (contextLIZ == null) {
                        contextLIZ = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    c2321471FnCHl1.LJFF(contextLIZ);
                }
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
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ3 == null || (c2340901GdRKl1 = liveLocalLifeViewModelLIZ3.kl1()) == null) {
            return;
        }
        C2340901GdR.LIZ(c2340901GdRKl1, AccountProxyService.userService().isLogin(), this.LJFF, LJI());
    }

    public final void LJIIJJI(final String str, final String str2, C2335121GLz c2335121GLz) {
        String string;
        long jNextLong;
        String enterFromMerge;
        String enterMethod;
        String actionType;
        String saleChannel;
        Map<Integer, Map<String, String>> map;
        Map<String, String> map2;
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
        if (this.LJIIL) {
            return;
        }
        Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(str2);
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source_type", "0");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str2);
        String string2 = null;
        if (liveLocalLifeViewModelLIZ != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ.el1()) != null && (value = mutableLiveDataEl1.getValue()) != null && (c2341311Ge6LIZLLL = value.LIZLLL()) != null && (lLIZ = c2341311Ge6LIZLLL.LIZ()) != null) {
            string = lLIZ.toString();
        } else {
            string = null;
        }
        if (roomLIZLLL != null && (roomLifeGrouponInfo = roomLIZLLL.lifeGrouponInfo) != null && (aggCardId = roomLifeGrouponInfo.getAggCardId()) != null) {
            string2 = aggCardId.toString();
        }
        if (string != null && string.length() != 0) {
            string2 = string;
        }
        if ((string2 == null || string2.length() == 0 || Intrinsics.areEqual(string2, "null") || Intrinsics.areEqual(string2, "0")) && !C010J.LIZ()) {
            return;
        }
        if (c2335121GLz != null) {
            jNextLong = c2335121GLz.LIZ;
        } else {
            jNextLong = Random.Default.nextLong(this.LJI);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(str2);
        if (liveLocalLifeViewModelLIZ2 != null && (c2340901GdRKl1 = liveLocalLifeViewModelLIZ2.kl1()) != null && c2340901GdRKl1.LJ == null) {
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
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(str2);
        if (liveLocalLifeViewModelLIZ3 != null && (map = liveLocalLifeViewModelLIZ3.z) != null && (map2 = map.get(1)) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                if (C2340461Gcj.LIZJ(entry.getValue())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.putAll(linkedHashMap2);
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.LIVE_SHELF);
        if (mapLIZ == null) {
            mapLIZ = new LinkedHashMap<>();
        }
        this.LJIIIZ = SystemClock.elapsedRealtime();
        Single singleCompose = Single.timer(jNextLong, TimeUnit.MILLISECONDS).flatMap(new AFunctionS482S0100000_51((Function1) new ALambdaS0S2501000_51(this, (PagedCacheManager) str2, string2, (String) (zIsLocationEnabled ? 1 : 0), (int) c2335121GLz, (C2335121GLz) roomLIZLLL, (Room) linkedHashMap, mapLIZ, (Map<String, String>) 1), 15)).map(new AFunctionS482S0100000_51((Function1) new ALambdaS935S0100000_51(this, 214), 15)).compose(new SingleTransformer() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager$getLiveGoodsShelvesList$5
            @Override // io.reactivex.SingleTransformer
            public final SingleSource<C2341741Gen> apply(Single<C2341741Gen> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.flatMap(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(89), 15));
            }
        });
        long times = C2340181GcH.LIZ.LIZIZ().getTimes();
        final ALambdaS523S0200000_51 aLambdaS523S0200000_51 = new ALambdaS523S0200000_51(this, (PagedCacheManager) linkedHashMap, (Map<String, String>) 34);
        Disposable disposableSubscribe = singleCompose.retry(times, new Predicate(aLambdaS523S0200000_51) { // from class: X.1GeM
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS523S0200000_51, "function");
                this.a = aLambdaS523S0200000_51;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS138S0100000_51((Function1) new Function1<C2341741Gen, Unit>() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager$getLiveGoodsShelvesList$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:105:0x02ea  */
            /* JADX WARN: Removed duplicated region for block: B:110:0x0302  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x030e  */
            /* JADX WARN: Removed duplicated region for block: B:114:0x031a  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C2341741Gen r25) {
                /*
                    Method dump skipped, instructions count: 823
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager$getLiveGoodsShelvesList$7.invoke(java.lang.Object):java.lang.Object");
            }
        }, 38), new AConsumerS138S0100000_51((Function1) new ALambdaS523S0200000_51(this, (PagedCacheManager) linkedHashMap, (Map<String, String>) 35), 38));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((ArrayList) this.LJIILL).add(disposableSubscribe);
    }

    public final void LJIILIIL(int i, String str, C1GS9 c1gs9, String str2) {
        if (this.LJIIIZ > 0) {
            C2342271Gfe.LIZLLL(SystemClock.elapsedRealtime() - this.LJIIIZ, "fail", i, str, false, c1gs9.LIZ, "live_shelf_preload", str2, null, null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("random_time", String.valueOf(this.LJI))), 1792);
            this.LJIIIZ = 0L;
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
