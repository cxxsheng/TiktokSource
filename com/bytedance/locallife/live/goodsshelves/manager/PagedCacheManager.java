package com.bytedance.locallife.live.goodsshelves.manager;

import X.C08HV;
import X.C1015280cPz;
import X.C1511300pK1;
import X.C1GSS;
import X.C207611165u;
import X.C2321541FnJ;
import X.C2322351Foc;
import X.C2335111GLy;
import X.C2339871Gbm;
import X.C2340331GcW;
import X.C2340471Gck;
import X.C2340481Gcl;
import X.C2340891GdQ;
import X.C2340981GdZ;
import X.C2341281Ge3;
import X.C2341301Ge5;
import X.C2341391GeE;
import X.C2341531GeS;
import X.C2341551GeU;
import X.C2341761Gep;
import X.C2342261Gfd;
import X.C5824028t;
import X.C966560b9P;
import X.InterfaceC2341261Ge1;
import Y.AConsumerS294S0200000_51;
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
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.host.growth.ILifeUserGrowthService;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.manager.LiveLocalLifeApiException;
import com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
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
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes48.dex */
public final class PagedCacheManager implements InterfaceC2341261Ge1 {
    public final String LIZ;
    public LiveGoodsShelvesResponse LIZIZ;
    public boolean LIZJ;
    public C2321541FnJ LIZLLL;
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
    public final Map<Integer, C2341551GeU> LJIILLIIL;
    public final Map<Integer, Long> LJIIZILJ;
    public C2341551GeU LJIJ;
    public final Lazy LJIJI;

    @Override // X.InterfaceC2341261Ge1
    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2341261Ge1
    public final LiveGoodsShelvesResponse LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2341261Ge1
    public final String LJ() {
        return this.LJIIJ;
    }

    public final boolean LJIIJ() {
        if (HostServiceUtilsKt.LJI().isLogin() && this.LJFF) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2341261Ge1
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
        C207611165u.LIZJ(this);
        LJI(null);
        this.LJFF = false;
        this.LJIIJJI = true;
        this.LJII = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.LJI = 1000;
        C2322351Foc.LIZ("shelf_cache_clean", null);
    }

    @Override // X.InterfaceC2341261Ge1
    public final void LIZLLL(String str) {
        this.LJIIJ = str;
    }

    public final boolean LJIIL(String str) {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(str);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.ll1()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2341261Ge1
    public final void LJI(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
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
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(192));
        this.LJI = 1000;
        this.LJII = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.LJIIJJI = true;
        this.LJIILIIL = "";
        this.LJIILJJIL = new LinkedHashMap();
        this.LJIILL = new ArrayList();
        this.LJIILLIIL = new LinkedHashMap();
        this.LJIIZILJ = new LinkedHashMap();
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 251));
    }

    @Override // X.InterfaceC2341261Ge1
    public final boolean LJII(int i) {
        long jLongValue;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse2;
        List<LiveGoodsShelvesCard> card_list;
        C2341761Gep c2341761Gep;
        C2341761Gep c2341761Gep2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2341551GeU c2341551GeU = (C2341551GeU) ((LinkedHashMap) this.LJIILLIIL).get(Integer.valueOf(i));
        Long l = (Long) ((LinkedHashMap) this.LJIIZILJ).get(Integer.valueOf(i));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        List<LiveGoodsShelvesCard> card_list2 = null;
        if (c2341551GeU != null && (c2341761Gep2 = c2341551GeU.LIZ) != null) {
            liveGoodsShelvesResponse = c2341761Gep2.e;
        } else {
            liveGoodsShelvesResponse = null;
        }
        C2341551GeU c2341551GeU2 = this.LJIJ;
        if (c2341551GeU2 != null && (c2341761Gep = c2341551GeU2.LIZ) != null) {
            liveGoodsShelvesResponse2 = c2341761Gep.e;
        } else {
            liveGoodsShelvesResponse2 = null;
        }
        if (liveGoodsShelvesResponse != null) {
            card_list2 = liveGoodsShelvesResponse.getCard_list();
        }
        if ((card_list2 != null && !card_list2.isEmpty() && jElapsedRealtime - jLongValue <= this.LJII) || (liveGoodsShelvesResponse2 != null && (card_list = liveGoodsShelvesResponse2.getCard_list()) != null && !card_list.isEmpty() && liveGoodsShelvesResponse2 != null && liveGoodsShelvesResponse2.getSelectedTabId() == i && jElapsedRealtime - this.LJIIIIZZ <= this.LJII)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2341261Ge1
    public final void LJIIIIZZ(C2341391GeE config) {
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.man.PagedCacheManager", "secon", "java/lang/Exception", ProfileManager.VERSION);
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
        HostServiceUtilsKt.LJJLIIIJ().LIZJ(config.LIZIZ());
    }

    @Override // X.InterfaceC2341261Ge1
    public final String LJIIIZ(int i) {
        long jLongValue;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse2;
        List<LiveGoodsShelvesCard> card_list;
        C2341761Gep c2341761Gep;
        C2341761Gep c2341761Gep2;
        if (LJII(i)) {
            return ProfileManager.VERSION;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C2341551GeU c2341551GeU = (C2341551GeU) ((LinkedHashMap) this.LJIILLIIL).get(Integer.valueOf(i));
        Long l = (Long) ((LinkedHashMap) this.LJIIZILJ).get(Integer.valueOf(i));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        List<LiveGoodsShelvesCard> card_list2 = null;
        if (c2341551GeU != null && (c2341761Gep2 = c2341551GeU.LIZ) != null) {
            liveGoodsShelvesResponse = c2341761Gep2.e;
        } else {
            liveGoodsShelvesResponse = null;
        }
        C2341551GeU c2341551GeU2 = this.LJIJ;
        if (c2341551GeU2 != null && (c2341761Gep = c2341551GeU2.LIZ) != null) {
            liveGoodsShelvesResponse2 = c2341761Gep.e;
        } else {
            liveGoodsShelvesResponse2 = null;
        }
        if (liveGoodsShelvesResponse != null) {
            card_list2 = liveGoodsShelvesResponse.getCard_list();
        }
        if (card_list2 == null || card_list2.isEmpty() || jElapsedRealtime - jLongValue <= this.LJII) {
            if (liveGoodsShelvesResponse2 != null && (card_list = liveGoodsShelvesResponse2.getCard_list()) != null && !card_list.isEmpty() && liveGoodsShelvesResponse2 != null && liveGoodsShelvesResponse2.getSelectedTabId() == i && jElapsedRealtime - this.LJIIIIZZ > this.LJII) {
                return "3";
            }
            return "2";
        }
        return "3";
    }

    @Subscribe
    public final void onReceiveWidgetRemoveEvent(C2340981GdZ event) {
        Object obj;
        Map map;
        int iLIZIZ;
        C2341761Gep c2341761Gep;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        Intrinsics.checkNotNullParameter(event, "event");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(event.LIZ);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        Map mapLIZIZ = HostServiceUtilsKt.LJJLIIIJ().LIZIZ();
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("life_live_shelf_api_preload");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map = (Map) obj) != null && !map.isEmpty()) {
            C2341551GeU c2341551GeU = this.LJIJ;
            if (c2341551GeU != null && (c2341761Gep = c2341551GeU.LIZ) != null && (liveGoodsShelvesResponse = c2341761Gep.e) != null) {
                iLIZIZ = liveGoodsShelvesResponse.getSelectedTabId();
            } else {
                iLIZIZ = ShelfDefaultTabManager.LIZIZ();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enable", String.valueOf(LJIIJ()));
            linkedHashMap.put("tab_id", String.valueOf(iLIZIZ));
            linkedHashMap.put("status", String.valueOf(LJII(iLIZIZ)));
            C2322351Foc.LIZ("shelf_cache_update_event", linkedHashMap);
            if (LJIIJ() && !LJII(iLIZIZ) && !LJIIL(event.LIZ)) {
                ((LinkedHashMap) this.LJIILLIIL).clear();
                ((LinkedHashMap) this.LJIIZILJ).clear();
                LJIIJJI("update", event.LIZ, null);
            }
        }
    }

    @Override // X.InterfaceC2341261Ge1
    public final void LIZ(String uniqueKey, Map map) {
        int iLIZIZ;
        C2340891GdQ c2340891GdQKl1;
        String str;
        int iLIZ;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2341531GeS c2341531GeSHl1;
        C2340891GdQ c2340891GdQKl12;
        C2341761Gep c2341761Gep;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        C2341551GeU c2341551GeU = this.LJIJ;
        if (c2341551GeU != null && (c2341761Gep = c2341551GeU.LIZ) != null && (liveGoodsShelvesResponse = c2341761Gep.e) != null) {
            iLIZIZ = liveGoodsShelvesResponse.getSelectedTabId();
        } else {
            iLIZIZ = ShelfDefaultTabManager.LIZIZ();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enable", String.valueOf(LJIIJ()));
        linkedHashMap.put("tab_id", String.valueOf(iLIZIZ));
        linkedHashMap.put("status", String.valueOf(LJII(iLIZIZ)));
        C2322351Foc.LIZ("shelf_cache_preload", linkedHashMap);
        if (LJIIJ() && !LJII(iLIZIZ) && !LJIIL(uniqueKey)) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ2 != null && (c2340891GdQKl12 = liveLocalLifeViewModelLIZ2.kl1()) != null && c2340891GdQKl12.LIZJ == null) {
                c2340891GdQKl12.LIZJ = Boolean.TRUE;
                c2340891GdQKl12.LIZLLL = SystemClock.elapsedRealtime();
            }
            int iLIZ2 = 0;
            if (this.LJIIJJI) {
                this.LJIIJJI = false;
                if (C966560b9P.LIZ() && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey)) != null && (c2341531GeSHl1 = liveLocalLifeViewModelLIZ.hl1()) != null) {
                    Context contextLIZ = C2339871Gbm.LIZ(uniqueKey);
                    if (contextLIZ == null) {
                        contextLIZ = LiveLifeSaaSUtil.LIZ();
                    }
                    c2341531GeSHl1.LJ(contextLIZ);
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
                        iLIZ = C08HV.LIZ(obj2);
                    } else {
                        iLIZ = 1000;
                    }
                    Object obj3 = map.get("delay_time");
                    if (obj3 != null) {
                        iLIZ2 = C08HV.LIZ(obj3);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("random_time", String.valueOf(iLIZ2 + iLIZ));
                    linkedHashMap2.put("rule_key", str);
                    C1015280cPz.LIZJ("live_life_shelf_preload_strategy", linkedHashMap2);
                }
            }
            C207611165u.LIZIZ(this);
            return;
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ3 == null || (c2340891GdQKl1 = liveLocalLifeViewModelLIZ3.kl1()) == null) {
            return;
        }
        C2340891GdQ.LIZ(c2340891GdQKl1, HostServiceUtilsKt.LJI().isLogin(), this.LJFF, LJII(iLIZIZ));
    }

    public final void LJIIJJI(final String str, final String str2, final C2335111GLy c2335111GLy) {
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
        C2340891GdQ c2340891GdQKl1;
        RoomLifeGrouponInfo roomLifeGrouponInfo;
        Long aggCardId;
        MutableLiveData<C2341281Ge3> mutableLiveDataEl1;
        C2341281Ge3 value;
        C2341301Ge5 c2341301Ge5LIZLLL;
        Long lLIZ;
        if (this.LJIIL) {
            return;
        }
        final Room roomLIZJ = C2340481Gcl.LIZJ(str2);
        boolean zIsLocationEnabled = LiveLifeSaaSUtil.LJFF().isLocationEnabled();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source_type", "0");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(str2);
        final String string2 = null;
        if (liveLocalLifeViewModelLIZ != null && (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ.el1()) != null && (value = mutableLiveDataEl1.getValue()) != null && (c2341301Ge5LIZLLL = value.LIZLLL()) != null && (lLIZ = c2341301Ge5LIZLLL.LIZ()) != null) {
            string = lLIZ.toString();
        } else {
            string = null;
        }
        if (roomLIZJ != null && (roomLifeGrouponInfo = roomLIZJ.lifeGrouponInfo) != null && (aggCardId = roomLifeGrouponInfo.getAggCardId()) != null) {
            string2 = aggCardId.toString();
        }
        if (string != null && string.length() != 0) {
            string2 = string;
        }
        if ((string2 == null || string2.length() == 0 || Intrinsics.areEqual(string2, "null") || Intrinsics.areEqual(string2, "0")) && !C5824028t.LIZ()) {
            return;
        }
        if (c2335111GLy != null) {
            jNextLong = c2335111GLy.LIZ;
        } else {
            jNextLong = Random.Default.nextLong(this.LJI);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(str2);
        if (liveLocalLifeViewModelLIZ2 != null && (c2340891GdQKl1 = liveLocalLifeViewModelLIZ2.kl1()) != null && c2340891GdQKl1.LJ == null) {
            c2340891GdQKl1.LJ = Long.valueOf(jNextLong);
        }
        linkedHashMap.put("from", "2");
        linkedHashMap.put(Scene.SCENE_SERVICE, str);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(str2);
        if (c2335111GLy == null || (liveLocalLifeRoomInfo4 = c2335111GLy.LIZIZ) == null || (enterFromMerge = liveLocalLifeRoomInfo4.getEnterFromMerge()) == null) {
            enterFromMerge = liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge();
        }
        linkedHashMap.put("enter_from_merge", enterFromMerge);
        if (c2335111GLy == null || (liveLocalLifeRoomInfo3 = c2335111GLy.LIZIZ) == null || (enterMethod = liveLocalLifeRoomInfo3.getEnterMethod()) == null) {
            enterMethod = liveLocalLifeRoomInfoLIZLLL.getEnterMethod();
        }
        linkedHashMap.put("enter_method", enterMethod);
        if (c2335111GLy == null || (liveLocalLifeRoomInfo2 = c2335111GLy.LIZIZ) == null || (actionType = liveLocalLifeRoomInfo2.getActionType()) == null) {
            actionType = liveLocalLifeRoomInfoLIZLLL.getActionType();
        }
        linkedHashMap.put("action_type", actionType);
        if (c2335111GLy == null || (liveLocalLifeRoomInfo = c2335111GLy.LIZIZ) == null || (saleChannel = liveLocalLifeRoomInfo.getSaleChannel()) == null) {
            saleChannel = liveLocalLifeRoomInfoLIZLLL.getSaleChannel();
        }
        linkedHashMap.put("sale_channel", saleChannel);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(str2);
        if (liveLocalLifeViewModelLIZ3 != null && (map = liveLocalLifeViewModelLIZ3.z) != null && (map2 = map.get(1)) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                if (C2340471Gck.LIZJ(entry.getValue())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap.putAll(linkedHashMap2);
        }
        final Map<String, String> mapLIZ = HostServiceUtilsKt.LJJL().LIZ(ILifeUserGrowthService.SaaSTraceBizTag.LIVE_SHELF);
        this.LJIIIZ = SystemClock.elapsedRealtime();
        final int iLIZIZ = ShelfDefaultTabManager.LIZIZ();
        Single<Long> singleTimer = Single.timer(jNextLong, TimeUnit.MILLISECONDS);
        final int i = zIsLocationEnabled ? 1 : 0;
        Disposable disposableSubscribe = singleTimer.flatMap(new Function() { // from class: X.1GeD
            @Override // io.reactivex.functions.Function
            public final Object apply(Object it) {
                String idStr;
                String ownerUserIdString;
                LiveLocalLifeRoomInfo liveLocalLifeRoomInfo5;
                LiveLocalLifeRoomInfo liveLocalLifeRoomInfo6;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!this.a.LJIIL(str2) && !this.a.LJII(iLIZIZ)) {
                    this.a.LJIIL = true;
                    GoodsShelvesRepository.Companion companion = GoodsShelvesRepository.LJIIL;
                    String str3 = string2;
                    if (str3 == null) {
                        str3 = "0";
                    }
                    String strValueOf = String.valueOf(i);
                    C2335111GLy c2335111GLy2 = c2335111GLy;
                    if (c2335111GLy2 == null || (liveLocalLifeRoomInfo6 = c2335111GLy2.LIZIZ) == null || (idStr = liveLocalLifeRoomInfo6.getRoomId()) == null) {
                        Room room = roomLIZJ;
                        if (room != null) {
                            idStr = room.getIdStr();
                        } else {
                            idStr = null;
                        }
                    }
                    C2335111GLy c2335111GLy3 = c2335111GLy;
                    if (c2335111GLy3 == null || (liveLocalLifeRoomInfo5 = c2335111GLy3.LIZIZ) == null || (ownerUserIdString = liveLocalLifeRoomInfo5.getAnchorId()) == null) {
                        Room room2 = roomLIZJ;
                        if (room2 != null) {
                            ownerUserIdString = room2.getOwnerUserIdString();
                        } else {
                            ownerUserIdString = null;
                        }
                    }
                    return companion.getLiveGoodsShelveListPrefetch(str3, strValueOf, idStr, ownerUserIdString, 0, Integer.valueOf(C1919640zwd.LIZ().LIZIZ()), Integer.valueOf(iLIZIZ), Integer.valueOf(iLIZIZ), Integer.valueOf(C02JJ.LIZ()), linkedHashMap, mapLIZ);
                }
                return Single.never();
            }
        }).map(new AFunctionS482S0100000_51(this, 7)).compose(new SingleTransformer() { // from class: X.1Gi0
            @Override // io.reactivex.SingleTransformer
            public final SingleSource<C2341761Gep> apply(Single<C2341761Gep> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.flatMap(new Function() { // from class: X.1Ghw
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj) {
                        int status_code;
                        String status_msg;
                        C2341761Gep res = (C2341761Gep) obj;
                        Intrinsics.checkNotNullParameter(res, "res");
                        LiveGoodsShelvesResponse liveGoodsShelvesResponse = res.e;
                        if (liveGoodsShelvesResponse != null && liveGoodsShelvesResponse.getStatus_code() == 0) {
                            return Single.just(res);
                        }
                        LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = res.e;
                        if (liveGoodsShelvesResponse2 != null) {
                            status_code = liveGoodsShelvesResponse2.getStatus_code();
                        } else {
                            status_code = -1;
                        }
                        LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = res.e;
                        if (liveGoodsShelvesResponse3 != null) {
                            status_msg = liveGoodsShelvesResponse3.getStatus_msg();
                        } else {
                            status_msg = null;
                        }
                        return Single.error(new LiveLocalLifeApiException(status_code, status_msg));
                    }
                });
            }
        }).retry(C2340331GcW.LIZ.LIZIZ().getTimes(), new Predicate() { // from class: X.1GeG
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int cronetInternalErrorCode;
                String str3;
                Throwable throwable = (Throwable) obj;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (throwable instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) throwable;
                    if (cronetIOException.getStatusCode() != 0) {
                        cronetInternalErrorCode = cronetIOException.getStatusCode();
                    } else {
                        cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
                    }
                    str3 = cronetIOException.url;
                    Intrinsics.checkNotNullExpressionValue(str3, "throwable.url");
                } else {
                    cronetInternalErrorCode = -1;
                    str3 = "/data/life/live/agg/card/detail/";
                }
                if (throwable instanceof NullPointerException) {
                    cronetInternalErrorCode = -2;
                }
                if (cronetInternalErrorCode != -2 && (400 > cronetInternalErrorCode || cronetInternalErrorCode >= 500)) {
                    C2340331GcW c2340331GcW = C2340331GcW.LIZ;
                    if (!c2340331GcW.LIZJ()) {
                        if (cronetInternalErrorCode >= 500 && !c2340331GcW.LIZJ()) {
                            c2340331GcW.LIZ();
                        }
                        linkedHashMap.put("from", ProfileManager.VERSION);
                        C2342261Gfd.LIZJ(cronetInternalErrorCode, str3, null, null, true);
                        return true;
                    }
                }
                C2342261Gfd.LIZJ(cronetInternalErrorCode, str3, null, null, false);
                this.a.LJIIL = false;
                return false;
            }
        }).subscribe(new Consumer() { // from class: X.1GeR
            /* JADX WARN: Removed duplicated region for block: B:100:0x02f5  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x02c6  */
            @Override // io.reactivex.functions.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(java.lang.Object r25) {
                /*
                    Method dump skipped, instructions count: 830
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2341521GeR.accept(java.lang.Object):void");
            }
        }, new AConsumerS294S0200000_51(this, linkedHashMap, 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "private fun getLiveGoods… }).addSelfToList()\n    }");
        ((ArrayList) this.LJIILL).add(disposableSubscribe);
    }

    public final void LJIILIIL(int i, String str, C1GSS c1gss, String str2) {
        if (this.LJIIIZ > 0) {
            C2342261Gfd.LIZLLL(SystemClock.elapsedRealtime() - this.LJIIIZ, "fail", i, str, false, c1gss.LIZ, "live_shelf_preload", str2, null, null, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("random_time", String.valueOf(this.LJI))), 1792);
            this.LJIIIZ = 0L;
        }
    }

    @Override // X.InterfaceC2341261Ge1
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
        LJIIJJI("preload", uniqueKey, new C2335111GLy(liveLocalLifeRoomInfo));
    }
}
