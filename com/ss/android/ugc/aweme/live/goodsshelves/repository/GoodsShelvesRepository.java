package com.ss.android.ugc.aweme.live.goodsshelves.repository;

import X.C010G;
import X.C010H;
import X.C1293920jfP;
import X.C1511290pK0;
import X.C1GS9;
import X.C2340181GcH;
import X.C2340461Gcj;
import X.C2341291Ge4;
import X.C2341311Ge6;
import X.C2341561GeV;
import X.C2341571GeW;
import X.C2341711Gek;
import X.C2341731Gem;
import X.C2341741Gen;
import X.C2341791Ges;
import X.C2341811Geu;
import X.C2341861Gez;
import X.C2341891Gf2;
import X.C2342311Gfi;
import X.C2342481Gfz;
import X.C2343671Ghu;
import X.C3290019h;
import X.C784260Uir;
import X.C857530Xdk;
import X.InterfaceC1511440pKF;
import X.InterfaceC2341641Ged;
import Y.AConsumerS138S0100000_51;
import Y.AFunctionS482S0100000_51;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeMultiThreadOPT;
import com.ss.android.ugc.aweme.live.goodsshelves.api.LiveGoodsShelvesApi;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.ServerTimeExtra;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.ALambdaS95S0201000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import retrofit2.http.QueryMap;

/* loaded from: classes48.dex */
public final class GoodsShelvesRepository {
    public static final Companion LJIIL = new Companion();
    public static final String LJIILIIL = "GoodsShelvesRepository";
    public static final LiveGoodsShelvesApi LJIILJJIL;
    public final String LIZ;
    public final LiveGoodsShelvesViewModel LIZIZ;
    public final LiveGoodsShelvesApi LIZJ;
    public final CopyOnWriteArrayList<Disposable> LIZLLL;
    public volatile String LJ;
    public final Map<String, Function1<List<Map<String, Object>>, Unit>> LJFF;
    public final Map<String, Long> LJI;
    public C2341811Geu LJII;
    public MutableLiveData LJIIIIZZ;
    public final C2341561GeV LJIIIZ;
    public LiveData<PagedList<C2342481Gfz>> LJIIJ;
    public final C2341731Gem LJIIJJI;

    public final C2341811Geu LIZJ() {
        C2341811Geu c2341811Geu = this.LJII;
        if (c2341811Geu != null) {
            return c2341811Geu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestParams");
        return null;
    }

    static {
        LiveGoodsShelvesApi.LIZ.getClass();
        LJIILJJIL = C1293920jfP.LIZ();
    }

    public final boolean LJIIIZ() {
        C2341741Gen value;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        if (this.LIZIZ.I.getValue() != null && ((value = this.LIZIZ.I.getValue()) == null || (liveGoodsShelvesResponse = value.e) == null || liveGoodsShelvesResponse.hasCardData())) {
            if (((LinkedHashMap) this.LJIIIZ.LIZIZ).get(Integer.valueOf(LIZJ().LJFF)) != null) {
                return false;
            }
        }
        return true;
    }

    public final C2341741Gen LIZ() {
        PagedList<C2342481Gfz> value;
        PagedList pagedListLJIJI;
        PagedList<C2342481Gfz> value2;
        LiveData<PagedList<C2342481Gfz>> liveData = this.LJIIJ;
        C2341741Gen c2341741GenClone = null;
        if (liveData == null || (value = liveData.getValue()) == null || (pagedListLJIJI = value.LJIJI()) == null || pagedListLJIJI.isEmpty()) {
            return null;
        }
        C2341741Gen value3 = this.LIZIZ.I.getValue();
        if (value3 != null) {
            c2341741GenClone = value3.clone();
            LiveData<PagedList<C2342481Gfz>> liveData2 = this.LJIIJ;
            if (liveData2 != null && (value2 = liveData2.getValue()) != null) {
                PagedList pagedListLJIJI2 = value2.LJIJI();
                Intrinsics.checkNotNullParameter(pagedListLJIJI2, "<set-?>");
                c2341741GenClone.l = pagedListLJIJI2;
            }
        }
        return c2341741GenClone;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final void LJII(boolean z) {
        C2341711Gek c2341711Gek;
        MutableLiveData mutableLiveData = this.LJIIIIZZ;
        if (mutableLiveData != null && (c2341711Gek = (C2341711Gek) mutableLiveData.getValue()) != null) {
            if (z) {
                ?? r0 = c2341711Gek.LJIIIZ;
                if (r0 != 0) {
                    r0.invoke();
                }
                c2341711Gek.LJIIIZ = null;
                return;
            }
            ?? r02 = c2341711Gek.LJIIJ;
            if (r02 != 0) {
                r02.invoke();
            }
            c2341711Gek.LJIIJ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Gem] */
    public GoodsShelvesRepository(String uniqueKey, LiveGoodsShelvesViewModel shelfViewModel) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(shelfViewModel, "shelfViewModel");
        this.LIZ = uniqueKey;
        this.LIZIZ = shelfViewModel;
        LiveGoodsShelvesApi.LIZ.getClass();
        this.LIZJ = C1293920jfP.LIZ();
        this.LIZLLL = new CopyOnWriteArrayList<>();
        this.LJ = "";
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJIIIZ = new C2341561GeV(uniqueKey);
        this.LJIIJJI = new InterfaceC1511440pKF() { // from class: X.1Gem
            @Override // X.InterfaceC1511440pKF
            public final boolean LIZIZ() {
                if (!LiveLocalLifeMultiThreadOPT.LIZIZ()) {
                    return false;
                }
                return !this.LIZ.LJFF.isEmpty();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1511440pKF
            public final void LIZ(Object obj) {
                List<Map<String, Object>> list;
                C2341741Gen c2341741Gen;
                Object next;
                PagedList pagedListLJIJI;
                C2341711Gek c2341711Gek;
                PagedList<C2342481Gfz> value;
                if (!TypeIntrinsics.isMutableMap(obj)) {
                    return;
                }
                Object obj2 = ((Map) obj).get("call_id");
                try {
                    Object obj3 = ((Map) obj).get("card_list");
                    if (TypeIntrinsics.isMutableList(obj3)) {
                        list = (List) obj3;
                    } else {
                        list = null;
                    }
                    if (LiveLocalLifeMultiThreadOPT.LIZIZ() && !Intrinsics.areEqual(obj2, "") && obj2 != null && !this.LIZ.LJFF.containsKey(obj2)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("callbackMap 不包含回调 lastUuid: ");
                        sb.append(this.LIZ.LJ);
                        sb.append(" newUuid: ");
                        sb.append(obj2);
                        sb.append(" hashCode: ");
                        sb.append(hashCode());
                        ALog.e("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb));
                        C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-85"), TuplesKt.to("error_msg", "callbackMap 不包含回调")), false);
                        return;
                    }
                    if (list != null && !list.isEmpty()) {
                        if (Intrinsics.areEqual(TrackLoadSettingsAtom.TYPE, ((Map) obj).get("data_update_type"))) {
                            Long l = (Long) TypeIntrinsics.asMutableMap(this.LIZ.LJI).remove(obj2);
                            if (l != null) {
                                C2340401Gcd.LIZ("live_life_dsl_process", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - l.longValue())), TuplesKt.to("count", String.valueOf(list.size())), TuplesKt.to("location", "shelf")), true);
                            }
                            Function1 function1 = (Function1) TypeIntrinsics.asMutableMap(this.LIZ.LJFF).remove(obj2);
                            if (function1 != null) {
                                function1.invoke(list);
                                return;
                            }
                            return;
                        }
                        try {
                            if (Intrinsics.areEqual("update", ((Map) obj).get("data_update_type"))) {
                                Object obj4 = ((Map) obj).get("tab_id");
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Double");
                                int iDoubleValue = (int) ((Double) obj4).doubleValue();
                                GoodsShelvesRepository goodsShelvesRepository = this.LIZ;
                                try {
                                    if (goodsShelvesRepository.LIZIZ.K.LIZ != iDoubleValue) {
                                        try {
                                            for (Map<String, Object> map : list) {
                                                Object obj5 = map.get("card_id");
                                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                                                String str = (String) obj5;
                                                Object obj6 = map.get("clone_flag");
                                                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Double");
                                                int iDoubleValue2 = (int) ((Double) obj6).doubleValue();
                                                C2341571GeW c2341571GeW = (C2341571GeW) ((LinkedHashMap) goodsShelvesRepository.LJIIIZ.LIZIZ).get(Integer.valueOf(iDoubleValue));
                                                if (c2341571GeW != null && (c2341741Gen = c2341571GeW.LIZ) != null) {
                                                    Iterator<T> it = c2341741Gen.l.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            next = it.next();
                                                            C2342481Gfz c2342481Gfz = (C2342481Gfz) next;
                                                            if (Intrinsics.areEqual(c2342481Gfz.LIZ.getCardId(), str) && c2342481Gfz.LIZ.getCloneFlag() == iDoubleValue2) {
                                                                break;
                                                            }
                                                        } else {
                                                            next = null;
                                                            break;
                                                        }
                                                    }
                                                    C2342481Gfz c2342481Gfz2 = (C2342481Gfz) next;
                                                    if (c2342481Gfz2 != null) {
                                                        c2342481Gfz2.LIZJ = map;
                                                        c2342481Gfz2.LIZLLL = true;
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.rep.GoodsShelvesRepository$dataReceiver$1", "onDataReceived", "java/lang/Exception", ProfileManager.VERSION);
                                            C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-85"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                                            Function1 function12 = (Function1) TypeIntrinsics.asMutableMap(this.LIZ.LJFF).remove(obj2);
                                            if (function12 != null) {
                                                function12.invoke(null);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        ArrayList arrayList = new ArrayList();
                                        LiveData<PagedList<C2342481Gfz>> liveData = this.LIZ.LJIIJ;
                                        if (liveData != null && (value = liveData.getValue()) != null) {
                                            pagedListLJIJI = value.LJIJI();
                                        } else {
                                            pagedListLJIJI = null;
                                        }
                                        for (Map<String, Object> map2 : list) {
                                            Object obj7 = map2.get("card_id");
                                            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.String");
                                            String str2 = (String) obj7;
                                            Object obj8 = map2.get("clone_flag");
                                            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Double");
                                            int iDoubleValue3 = (int) ((Double) obj8).doubleValue();
                                            if (pagedListLJIJI != null) {
                                                Iterator<T> it2 = pagedListLJIJI.iterator();
                                                int i = 0;
                                                while (it2.hasNext()) {
                                                    Object next2 = it2.next();
                                                    int i2 = i + 1;
                                                    if (i < 0) {
                                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                                    }
                                                    C2342481Gfz c2342481Gfz3 = (C2342481Gfz) next2;
                                                    if (Intrinsics.areEqual(c2342481Gfz3.LIZ.getCardId(), str2) && c2342481Gfz3.LIZ.getCloneFlag() == iDoubleValue3) {
                                                        c2342481Gfz3.LIZJ = map2;
                                                        c2342481Gfz3.LIZLLL = true;
                                                        arrayList.add(Integer.valueOf(i));
                                                    }
                                                    i = i2;
                                                }
                                            }
                                        }
                                        if (arrayList.size() > 0) {
                                            this.LIZ.LJIIIZ.LIZIZ();
                                            MutableLiveData mutableLiveData = this.LIZ.LJIIIIZZ;
                                            if (mutableLiveData != null && (c2341711Gek = (C2341711Gek) mutableLiveData.getValue()) != null) {
                                                GoodsShelvesRepository goodsShelvesRepository2 = this.LIZ;
                                                goodsShelvesRepository2.LJIIIZ.LIZJ(goodsShelvesRepository2.LIZJ().LJFF, goodsShelvesRepository2.LIZ(), c2341711Gek.LJI, c2341711Gek.LJII, c2341711Gek.LJIIIIZZ);
                                            }
                                            this.LIZ.LIZIZ.jl1(arrayList);
                                        }
                                    }
                                    Long l2 = (Long) TypeIntrinsics.asMutableMap(this.LIZ.LJI).remove(obj2);
                                    if (l2 != null) {
                                        C2340401Gcd.LIZ("live_life_dsl_process", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - l2.longValue())), TuplesKt.to("count", String.valueOf(list.size())), TuplesKt.to("location", "shelf")), true);
                                    }
                                    Function1 function13 = (Function1) TypeIntrinsics.asMutableMap(this.LIZ.LJFF).remove(obj2);
                                    if (function13 != null) {
                                        function13.invoke(list);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } else {
                        String str3 = GoodsShelvesRepository.LJIILIIL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("从 lynxModule 返回结果不包含数据列表 ");
                        sb2.append(obj);
                        ALog.e(str3, StringBuilderCache.release(sb2));
                        Function1 function14 = (Function1) TypeIntrinsics.asMutableMap(this.LIZ.LJFF).remove(obj2);
                        if (function14 != null) {
                            function14.invoke(null);
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            }
        };
    }

    public final void LIZLLL(C2341571GeW preloadResponseData, C2341791Ges c2341791Ges) {
        Intrinsics.checkNotNullParameter(preloadResponseData, "preloadResponseData");
        if (C010G.LIZ() && (!preloadResponseData.LIZ.i.isEmpty())) {
            this.LIZIZ.I.postValue(preloadResponseData.LIZ);
            c2341791Ges.LIZ(preloadResponseData.LIZ);
        } else {
            Disposable disposableSubscribe = LJ(preloadResponseData.LIZ, preloadResponseData.LIZIZ, false).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS523S0200000_51(this, c2341791Ges, 37), 39));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LIZLLL.add(disposableSubscribe);
        }
    }

    public final void LJFF(int i, LiveLocalLifeMessage liveLocalLifeMessage) {
        int localOrder;
        int i2;
        String str;
        String str2;
        String string;
        C2341861Gez c2341861Gez;
        LiveGoodsShelvesCard liveGoodsShelvesCard;
        this.LJIIIZ.LIZIZ();
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZIZ;
        C2341891Gf2 c2341891Gf2 = new C2341891Gf2(4);
        c2341891Gf2.LJ = i;
        c2341891Gf2.LJFF = liveLocalLifeMessage;
        if (!liveGoodsShelvesViewModel.Yk1(c2341891Gf2)) {
            return;
        }
        int i3 = LIZJ().LJIIIIZZ;
        C2342481Gfz c2342481GfzDl1 = this.LIZIZ.dl1();
        if (c2342481GfzDl1 != null && (liveGoodsShelvesCard = c2342481GfzDl1.LIZ) != null) {
            localOrder = liveGoodsShelvesCard.getLocalOrder();
        } else {
            localOrder = 1;
        }
        int i4 = localOrder - 1;
        if (i3 != 0) {
            i2 = (i4 / i3) * i3;
        } else {
            i2 = 0;
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2, 0);
        if ((iCoerceAtLeast + i3) - i4 < 9) {
            i3 *= 2;
        }
        LIZJ().LJIIL = iCoerceAtLeast;
        LIZJ().LJI = i;
        final int i5 = LIZJ().LJFF;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = "";
        if (liveLocalLifeMessage == null || (c2341861Gez = liveLocalLifeMessage.messageBody) == null || (str = c2341861Gez.LJIIJ) == null) {
            str = "";
        }
        linkedHashMap.put("request_reason", str);
        if (liveLocalLifeMessage != null && (string = Integer.valueOf(liveLocalLifeMessage.getUpdateType()).toString()) != null) {
            str3 = string;
        }
        linkedHashMap.put("update_type", str3);
        if (liveLocalLifeMessage != null && liveLocalLifeMessage.isRefreshSingleCard() && C010H.LIZ()) {
            List<String> listLIZIZ = liveLocalLifeMessage.getMessageBody().LIZIZ();
            if (listLIZIZ != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                LIZIZ(this, iCoerceAtLeast, i3, false, 2, null, str2, null, linkedHashMap, 16);
                return;
            }
            return;
        }
        LIZIZ(this, iCoerceAtLeast, i3, false, 2, null, null, new InterfaceC2341641Ged() { // from class: X.1Geh
            @Override // X.InterfaceC2341641Ged
            public final void onLoadFailed() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2341641Ged
            public final void LIZ(C2341741Gen pagingResponse) {
                int selectedTabId;
                int i6;
                C2341711Gek c2341711Gek;
                int offset;
                int offset2;
                int nextOffset;
                List<LiveGoodsShelvesCard> card_list;
                LiveGoodsShelvesCard liveGoodsShelvesCard2;
                Intrinsics.checkNotNullParameter(pagingResponse, "pagingResponse");
                LiveGoodsShelvesResponse liveGoodsShelvesResponse = pagingResponse.e;
                int localOrder2 = -1;
                if (liveGoodsShelvesResponse != null) {
                    selectedTabId = liveGoodsShelvesResponse.getSelectedTabId();
                } else {
                    selectedTabId = -1;
                }
                int nextOffset2 = 0;
                if (i5 == selectedTabId && !this.LIZIZ.gl1(selectedTabId)) {
                    String str4 = GoodsShelvesRepository.LJIILIIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tab 不匹配 混存当前返回数据 到指定tab：");
                    sb.append(selectedTabId);
                    ALog.e(str4, StringBuilderCache.release(sb));
                    C2341561GeV c2341561GeV = this.LJIIIZ;
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = pagingResponse.e;
                    if (liveGoodsShelvesResponse2 != null) {
                        offset2 = liveGoodsShelvesResponse2.getOffset();
                    } else {
                        offset2 = 0;
                    }
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = pagingResponse.e;
                    if (liveGoodsShelvesResponse3 != null && (card_list = liveGoodsShelvesResponse3.getCard_list()) != null && (liveGoodsShelvesCard2 = (LiveGoodsShelvesCard) CollectionsKt___CollectionsKt.last((List) card_list)) != null) {
                        localOrder2 = liveGoodsShelvesCard2.getLocalOrder();
                    }
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse4 = pagingResponse.e;
                    if (liveGoodsShelvesResponse4 != null) {
                        nextOffset = liveGoodsShelvesResponse4.getNextOffset();
                    } else {
                        nextOffset = 0;
                    }
                    c2341561GeV.LIZJ(selectedTabId, pagingResponse, offset2, localOrder2, nextOffset);
                    return;
                }
                if (i5 != selectedTabId) {
                    this.LIZJ().LJFF = selectedTabId;
                    LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.LIZIZ;
                    C1511290pK0 c1511290pK0 = new C1511290pK0(selectedTabId, false);
                    liveGoodsShelvesViewModel2.getClass();
                    liveGoodsShelvesViewModel2.K = c1511290pK0;
                    LiveLocalLifeGoodsDisplayService.LIZ.setCurrentListTabName("all");
                    i6 = 2;
                } else {
                    i6 = 1;
                }
                MutableLiveData mutableLiveData = this.LJIIIIZZ;
                if (mutableLiveData != null && (c2341711Gek = (C2341711Gek) mutableLiveData.getValue()) != null) {
                    C2341561GeV c2341561GeV2 = this.LJIIIZ;
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse5 = pagingResponse.e;
                    if (liveGoodsShelvesResponse5 != null) {
                        offset = liveGoodsShelvesResponse5.getOffset();
                    } else {
                        offset = 0;
                    }
                    int i7 = c2341711Gek.LJII;
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse6 = pagingResponse.e;
                    if (liveGoodsShelvesResponse6 != null) {
                        nextOffset2 = liveGoodsShelvesResponse6.getNextOffset();
                    }
                    c2341561GeV2.LIZJ(selectedTabId, pagingResponse, offset, i7, nextOffset2);
                    c2341711Gek.LIZLLL.LJIILIIL = i6;
                    c2341711Gek.LJFF();
                }
            }
        }, linkedHashMap, 48);
    }

    public final Single<C2341741Gen> LJ(final C2341741Gen c2341741Gen, final int i, final boolean z) {
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = c2341741Gen.e;
        if (liveGoodsShelvesResponse != null && liveGoodsShelvesResponse.getLynxTopbarData() != null) {
            this.LIZIZ.b.postValue(c2341741Gen.e);
        }
        Single<C2341741Gen> singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository$processPagingResponseByDslEngine$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C2341741Gen> emitter) {
                String str;
                List<LiveGoodsShelvesCard> card_list;
                String strLJIIIIZZ;
                int i2;
                String str2;
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
                String str3;
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl13;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                GoodsShelvesRepository goodsShelvesRepository = this.LIZ;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                goodsShelvesRepository.getClass();
                goodsShelvesRepository.LJ = string;
                if (z && C010H.LIZ()) {
                    str = "update";
                } else {
                    str = TrackLoadSettingsAtom.TYPE;
                }
                GoodsShelvesRepository goodsShelvesRepository2 = this.LIZ;
                goodsShelvesRepository2.LJFF.put(goodsShelvesRepository2.LJ, new ALambdaS520S0200000_48(c2341741Gen, (C2341741Gen) emitter, (SingleEmitter<C2341741Gen>) 70));
                GoodsShelvesRepository goodsShelvesRepository3 = this.LIZ;
                goodsShelvesRepository3.LJI.put(goodsShelvesRepository3.LJ, Long.valueOf(SystemClock.elapsedRealtime()));
                LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = c2341741Gen.e;
                if (liveGoodsShelvesResponse2 != null && (card_list = liveGoodsShelvesResponse2.getCard_list()) != null && !card_list.isEmpty()) {
                    LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = this.LIZ.LIZIZ.F;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    GoodsShelvesRepository goodsShelvesRepository4 = this.LIZ;
                    C2341741Gen c2341741Gen2 = c2341741Gen;
                    int i3 = i;
                    linkedHashMap.put("call_id", goodsShelvesRepository4.LJ);
                    linkedHashMap.put("data_update_type", str);
                    linkedHashMap.put("server_data", c2341741Gen2.LIZJ());
                    linkedHashMap.put("offset", Integer.valueOf(i3));
                    linkedHashMap.put("room_data", C2340461Gcj.LIZ(goodsShelvesRepository4.LIZ));
                    PagedCacheManager pagedCacheManager = goodsShelvesRepository4.LJIIIZ.LIZ;
                    if (pagedCacheManager != null) {
                        strLJIIIIZZ = pagedCacheManager.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = "2";
                    }
                    C1GS9 c1gs9 = c2341741Gen2.b;
                    String str4 = c1gs9.LIZ;
                    if (str4 == null) {
                        str4 = "icon";
                    }
                    String str5 = c1gs9.LIZLLL;
                    if (str5 == null) {
                        str5 = "life_icon_click";
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(goodsShelvesRepository4.LIZ);
                    if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl13 = liveLocalLifeViewModelLIZ.dl1(1)) != null && liveGoodsShelvesViewModelDl13.A) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int i4 = i2 ^ 1;
                    if (c2341741Gen2.b.LJFF) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_type", Integer.valueOf(c2341741Gen2.h)), TuplesKt.to("shelf_action_type", Integer.valueOf(c2341741Gen2.c)), TuplesKt.to("shelf_data_type", Integer.valueOf(c2341741Gen2.d)), TuplesKt.to("is_location_enabled", Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0)), TuplesKt.to("data_cache_type", strLJIIIIZZ), TuplesKt.to("page_source", str4), TuplesKt.to("room_unique_key", goodsShelvesRepository4.LIZ), TuplesKt.to("shelf_id", String.valueOf(c2341741Gen2.h)), TuplesKt.to("shelf_from_position", str5), TuplesKt.to("disable_report_shelf_show", Integer.valueOf(i4)), TuplesKt.to("current_screen_mode", str2));
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(goodsShelvesRepository4.LIZ);
                    if (liveLocalLifeViewModelLIZ2 != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ2.dl1(1)) != null && (str3 = liveGoodsShelvesViewModelDl12.z) != null) {
                        mapMutableMapOf.put("btm_page_id", str3);
                    }
                    Map mapLJIILLIIL = C2342311Gfi.LJIILLIIL();
                    if (mapLJIILLIIL != null) {
                        mapMutableMapOf.put("settings", mapLJIILLIIL);
                    }
                    linkedHashMap.put("native_data", mapMutableMapOf);
                    if (!liveLocalLifeShelfDSLEngine.LIZIZ("shelfDataUpdate", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap))) {
                        GoodsShelvesRepository goodsShelvesRepository5 = this.LIZ;
                        Function1<List<Map<String, Object>>, Unit> function1Remove = goodsShelvesRepository5.LJFF.remove(goodsShelvesRepository5.LJ);
                        if (function1Remove != null) {
                            function1Remove.invoke(null);
                            return;
                        }
                        return;
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(this.LIZ.LIZ);
                    if (liveLocalLifeViewModelLIZ3 == null || (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ3.dl1(1)) == null) {
                        return;
                    }
                    liveGoodsShelvesViewModelDl1.A = false;
                    return;
                }
                GoodsShelvesRepository goodsShelvesRepository6 = this.LIZ;
                Function1<List<Map<String, Object>>, Unit> function1Remove2 = goodsShelvesRepository6.LJFF.remove(goodsShelvesRepository6.LJ);
                if (function1Remove2 != null) {
                    function1Remove2.invoke(null);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(int i, String str, boolean z) {
        MutableLiveData mutableLiveData;
        C2341711Gek c2341711Gek;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZIZ;
        C2341891Gf2 c2341891Gf2 = new C2341891Gf2(5);
        c2341891Gf2.LIZIZ = i;
        c2341891Gf2.LJI = str;
        c2341891Gf2.LJII = z;
        if (!liveGoodsShelvesViewModel.Yk1(c2341891Gf2)) {
            return;
        }
        if (z && (mutableLiveData = this.LJIIIIZZ) != null && (c2341711Gek = (C2341711Gek) mutableLiveData.getValue()) != null) {
            this.LJIIIZ.LIZJ(LIZJ().LJFF, LIZ(), c2341711Gek.LJI, c2341711Gek.LJII, c2341711Gek.LJIIIIZZ);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_reason", "anchor_product");
        LIZJ().LJI = 1;
        LIZJ().LJFF = i;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.LIZIZ;
        C1511290pK0 c1511290pK0 = new C1511290pK0(i, false);
        liveGoodsShelvesViewModel2.getClass();
        liveGoodsShelvesViewModel2.K = c1511290pK0;
        LIZIZ(this, 0, LIZJ().LJIIIIZZ, false, 2, str, null, new InterfaceC2341641Ged() { // from class: X.1Gev
            @Override // X.InterfaceC2341641Ged
            public final void onLoadFailed() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2341641Ged
            public final void LIZ(C2341741Gen pagingResponse) {
                int selectedTabId;
                MutableLiveData mutableLiveData2;
                C2341711Gek c2341711Gek2;
                int offset;
                int nextOffset;
                Intrinsics.checkNotNullParameter(pagingResponse, "pagingResponse");
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = this.LIZ.LIZIZ;
                LiveGoodsShelvesResponse liveGoodsShelvesResponse = pagingResponse.e;
                int selectedTabId2 = -1;
                if (liveGoodsShelvesResponse != null) {
                    selectedTabId = liveGoodsShelvesResponse.getSelectedTabId();
                } else {
                    selectedTabId = -1;
                }
                if (liveGoodsShelvesViewModel3.gl1(selectedTabId) && (mutableLiveData2 = this.LIZ.LJIIIIZZ) != null && (c2341711Gek2 = (C2341711Gek) mutableLiveData2.getValue()) != null) {
                    C2341561GeV c2341561GeV = this.LIZ.LJIIIZ;
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = pagingResponse.e;
                    if (liveGoodsShelvesResponse2 != null) {
                        selectedTabId2 = liveGoodsShelvesResponse2.getSelectedTabId();
                    }
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = pagingResponse.e;
                    if (liveGoodsShelvesResponse3 != null) {
                        offset = liveGoodsShelvesResponse3.getOffset();
                    } else {
                        offset = 0;
                    }
                    int i2 = c2341711Gek2.LJII;
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse4 = pagingResponse.e;
                    if (liveGoodsShelvesResponse4 != null) {
                        nextOffset = liveGoodsShelvesResponse4.getNextOffset();
                    } else {
                        nextOffset = 0;
                    }
                    c2341561GeV.LIZJ(selectedTabId2, pagingResponse, offset, i2, nextOffset);
                    c2341711Gek2.LIZLLL.LJIILIIL = 3;
                    c2341711Gek2.LJFF();
                }
            }
        }, linkedHashMap, 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(int i, int i2, boolean z, boolean z2) {
        MutableLiveData mutableLiveData;
        C2341711Gek c2341711Gek;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZIZ;
        C1511290pK0 c1511290pK0 = new C1511290pK0(i, z);
        liveGoodsShelvesViewModel.getClass();
        liveGoodsShelvesViewModel.K = c1511290pK0;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.LIZIZ;
        C2341891Gf2 c2341891Gf2 = new C2341891Gf2(3);
        c2341891Gf2.LIZIZ = i;
        c2341891Gf2.LIZLLL = i2;
        c2341891Gf2.LIZJ = z;
        if (liveGoodsShelvesViewModel2.Yk1(c2341891Gf2) && LIZJ().LJFF != i && (mutableLiveData = this.LJIIIIZZ) != null && (c2341711Gek = (C2341711Gek) mutableLiveData.getValue()) != null) {
            if (!z2) {
                this.LJIIIZ.LIZJ(LIZJ().LJFF, LIZ(), c2341711Gek.LJI, c2341711Gek.LJII, c2341711Gek.LJIIIIZZ);
            }
            LIZJ().LJFF = i;
            LIZJ().LJI = 3;
            c2341711Gek.LIZLLL.LJIILIIL = i2;
            c2341711Gek.LJFF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(final GoodsShelvesRepository goodsShelvesRepository, int i, int i2, final boolean z, final int i3, String str, String str2, InterfaceC2341641Ged interfaceC2341641Ged, Map map, int i4) {
        C2341891Gf2 c2341891Gf2;
        String string;
        Map<String, String> map2;
        String str3;
        final boolean z2;
        Map<String, Object> requestParamsV2;
        Object obj;
        Map<String, Object> requestParamsV22;
        Object obj2;
        final Boolean boolIsTalentShowcase;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        Map<Integer, Map<String, String>> map3;
        MutableLiveData<C2341291Ge4> mutableLiveDataEl1;
        C2341291Ge4 value;
        C2341311Ge6 c2341311Ge6LIZLLL;
        Long lLIZ;
        final Map map4 = map;
        InterfaceC2341641Ged interfaceC2341641Ged2 = interfaceC2341641Ged;
        String str4 = str2;
        String str5 = str;
        if ((i4 & 16) != 0) {
            str5 = null;
        }
        if ((i4 & 32) != 0) {
            str4 = null;
        }
        if ((i4 & 64) != 0) {
            interfaceC2341641Ged2 = null;
        }
        if ((i4 & 128) != 0) {
            map4 = null;
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = goodsShelvesRepository.LIZIZ;
        C2341811Geu requestParams = goodsShelvesRepository.LIZJ();
        liveGoodsShelvesViewModel.getClass();
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        int i5 = requestParams.LJI;
        if (i5 == 4) {
            c2341891Gf2 = new C2341891Gf2(2);
        } else if (i5 == 1) {
            if (str5 != null) {
                c2341891Gf2 = new C2341891Gf2(5);
            } else {
                c2341891Gf2 = new C2341891Gf2(4);
            }
        } else if (i5 == 3) {
            c2341891Gf2 = new C2341891Gf2(3);
        } else {
            c2341891Gf2 = null;
        }
        liveGoodsShelvesViewModel.L = c2341891Gf2;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(goodsShelvesRepository.LIZ);
        if (liveLocalLifeViewModelLIZ2 == null || (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ2.el1()) == null || (value = mutableLiveDataEl1.getValue()) == null || (c2341311Ge6LIZLLL = value.LIZLLL()) == null || (lLIZ = c2341311Ge6LIZLLL.LIZ()) == null || (string = lLIZ.toString()) == null || string.length() == 0) {
            string = goodsShelvesRepository.LIZJ().LIZ;
        }
        final Map<String, String> mapLIZ = goodsShelvesRepository.LIZJ().LJII.LIZ();
        if (!mapLIZ.containsKey("source_type")) {
            mapLIZ.put("source_type", String.valueOf(goodsShelvesRepository.LIZJ().LJ));
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(goodsShelvesRepository.LIZ);
        if (liveLocalLifeViewModelLIZ3 != null && (map3 = liveLocalLifeViewModelLIZ3.z) != null) {
            map2 = map3.get(goodsShelvesRepository.LIZJ().LJII.LIZIZ);
            if (map2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    if (C2340461Gcj.LIZJ(entry.getValue())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                mapLIZ.putAll(linkedHashMap);
            }
        } else {
            map2 = null;
        }
        Map<String, String> map5 = goodsShelvesRepository.LIZIZ.x;
        if (map5 != null) {
            mapLIZ.putAll(map5);
        }
        Map<String, String> map6 = goodsShelvesRepository.LIZJ().LJIIJJI;
        if (map6 != null) {
            mapLIZ.putAll(map6);
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = goodsShelvesRepository.LIZIZ;
        if (liveGoodsShelvesViewModel2.f11052t <= 0 || jElapsedRealtime == 0) {
            liveGoodsShelvesViewModel2.f11052t = jElapsedRealtime;
        }
        if (i3 == 0) {
            str3 = "click";
        } else {
            str3 = "update";
        }
        mapLIZ.put(Scene.SCENE_SERVICE, str3);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(goodsShelvesRepository.LIZ);
        mapLIZ.put("enter_from_merge", liveLocalLifeRoomInfoLJFF.getEnterFromMerge());
        mapLIZ.put("enter_method", liveLocalLifeRoomInfoLJFF.getEnterMethod());
        mapLIZ.put("action_type", liveLocalLifeRoomInfoLJFF.getActionType());
        mapLIZ.put("sale_channel", liveLocalLifeRoomInfoLJFF.getSaleChannel());
        mapLIZ.put("load_type", String.valueOf(i3));
        if (str5 != null) {
            mapLIZ.put("anchor_product_id", str5);
        }
        if (str4 != null) {
            mapLIZ.put("update_card_id", str4);
            z2 = true;
        } else {
            z2 = false;
        }
        if ((map2 == null || map2.get("pin_cards") == null) && (requestParamsV2 = liveLocalLifeRoomInfoLJFF.getRequestParamsV2()) != null && (obj = requestParamsV2.get("pin_cards")) != null) {
            if (!(obj instanceof String)) {
                obj = null;
            }
            mapLIZ.put("pin_cards", obj);
        }
        if ((map2 == null || map2.get("livehead_info_json") == null) && (requestParamsV22 = liveLocalLifeRoomInfoLJFF.getRequestParamsV2()) != null && (obj2 = requestParamsV22.get("livehead_info_json")) != null) {
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            mapLIZ.put("livehead_info_json", obj2);
        }
        Map<String, String> mapLIZ2 = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.LIVE_SHELF);
        if (mapLIZ2 == null) {
            mapLIZ2 = new LinkedHashMap<>();
        }
        LiveGoodsShelvesResponse value2 = goodsShelvesRepository.LIZIZ.b.getValue();
        if (value2 != null) {
            boolIsTalentShowcase = value2.isTalentShowcase();
        } else {
            boolIsTalentShowcase = null;
        }
        if ((str4 == null || str4.length() == 0) && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(goodsShelvesRepository.LIZ)) != null) {
            liveLocalLifeViewModelLIZ.L = null;
        }
        Single singleCompose = goodsShelvesRepository.LIZJ.getPagedGoodsShelvesList(string, goodsShelvesRepository.LIZJ().LIZIZ, goodsShelvesRepository.LIZJ().LIZJ, goodsShelvesRepository.LIZJ().LIZLLL, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(goodsShelvesRepository.LIZJ().LJFF), Integer.valueOf(ShelfDefaultTabManager.LIZIZ()), Integer.valueOf(C784260Uir.LIZ()), mapLIZ, mapLIZ2).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).map(new AFunctionS482S0100000_51((Function1) new Function1<String, C2341741Gen>() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository$getLiveGoodsShelvesList$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ X.C2341741Gen invoke(java.lang.String r19) {
                /*
                    Method dump skipped, instructions count: 844
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository$getLiveGoodsShelvesList$6.invoke(java.lang.Object):java.lang.Object");
            }
        }, 16)).compose(new SingleTransformer() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository$getLiveGoodsShelvesList$7
            @Override // io.reactivex.SingleTransformer
            public final SingleSource<C2341741Gen> apply(Single<C2341741Gen> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.flatMap(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(90), 16));
            }
        });
        long times = C2340181GcH.LIZ.LIZIZ().getTimes();
        final ALambdaS95S0201000_51 aLambdaS95S0201000_51 = new ALambdaS95S0201000_51(goodsShelvesRepository, (GoodsShelvesRepository) i3, (int) mapLIZ, (Map<String, String>) 4);
        final boolean z3 = z2;
        final InterfaceC2341641Ged interfaceC2341641Ged3 = interfaceC2341641Ged2;
        final Map map7 = map4;
        Disposable disposableSubscribe = singleCompose.retry(times, new Predicate(aLambdaS95S0201000_51) { // from class: X.1Gf7
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS95S0201000_51, "function");
                this.a = aLambdaS95S0201000_51;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj3) {
                return ((Boolean) this.a.invoke(obj3)).booleanValue();
            }
        }).flatMap(new AFunctionS482S0100000_51((Function1) new Function1<C2341741Gen, SingleSource<? extends C2341741Gen>>() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository$getLiveGoodsShelvesList$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ SingleSource<? extends C2341741Gen> invoke(C2341741Gen c2341741Gen) {
                boolean z4;
                Integer numValueOf;
                int status_code;
                String string2;
                LiveGoodsShelvesResponse value3;
                C2341741Gen orgPagingResponse = c2341741Gen;
                Intrinsics.checkNotNullParameter(orgPagingResponse, "orgPagingResponse");
                LiveGoodsShelvesResponse liveGoodsShelvesResponse = orgPagingResponse.e;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                boolean z5 = true;
                int offset = 0;
                if (goodsShelvesRepository.LIZIZ.b.getValue() != null && (value3 = goodsShelvesRepository.LIZIZ.b.getValue()) != null && value3.hasCardData()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                goodsShelvesRepository.LIZIZ.y = z4;
                if (liveGoodsShelvesResponse == null || liveGoodsShelvesResponse.getStatus_code() != 0) {
                    z5 = false;
                }
                String str6 = "0";
                if (z5) {
                    LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = goodsShelvesRepository.LIZIZ;
                    int status_code2 = liveGoodsShelvesResponse.getStatus_code();
                    C1GS9 c1gs9 = goodsShelvesRepository.LIZJ().LJII;
                    String str7 = mapLIZ.get("from");
                    if (str7 == null) {
                        str7 = "0";
                    }
                    ServerTimeExtra extra = liveGoodsShelvesResponse.getExtra();
                    String strValueOf = String.valueOf(goodsShelvesRepository.LIZJ().LJFF);
                    String strValueOf2 = String.valueOf(i3);
                    Map<String, String> map8 = map4;
                    if (map8 != null) {
                        List<LiveGoodsShelvesCard> card_list = liveGoodsShelvesResponse.getCard_list();
                        if (card_list != null && (string2 = Integer.valueOf(card_list.size()).toString()) != null) {
                            str6 = string2;
                        }
                        map8.put("goods_num", str6);
                        map8.put("content_length", String.valueOf(orgPagingResponse.a.length()));
                    } else {
                        map8 = null;
                    }
                    liveGoodsShelvesViewModel3.getClass();
                    LiveGoodsShelvesViewModel.ql1(status_code2, jElapsedRealtime2, false, c1gs9, str7, extra, strValueOf, strValueOf2, map8);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("server internal error，code : ");
                    if (liveGoodsShelvesResponse != null) {
                        numValueOf = Integer.valueOf(liveGoodsShelvesResponse.getStatus_code());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    String strRelease = StringBuilderCache.release(sb);
                    LiveGoodsShelvesViewModel liveGoodsShelvesViewModel4 = goodsShelvesRepository.LIZIZ;
                    if (liveGoodsShelvesResponse != null) {
                        status_code = liveGoodsShelvesResponse.getStatus_code();
                    } else {
                        status_code = -1;
                    }
                    C1GS9 c1gs92 = goodsShelvesRepository.LIZJ().LJII;
                    String str8 = mapLIZ.get("from");
                    if (str8 != null) {
                        str6 = str8;
                    }
                    String strValueOf3 = String.valueOf(goodsShelvesRepository.LIZJ().LJFF);
                    String strValueOf4 = String.valueOf(i3);
                    liveGoodsShelvesViewModel4.getClass();
                    LiveGoodsShelvesViewModel.ol1(status_code, strRelease, jElapsedRealtime2, z4, c1gs92, str6, strValueOf3, strValueOf4);
                }
                GoodsShelvesRepository goodsShelvesRepository2 = goodsShelvesRepository;
                LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = orgPagingResponse.e;
                if (liveGoodsShelvesResponse2 != null) {
                    offset = liveGoodsShelvesResponse2.getOffset();
                }
                return goodsShelvesRepository2.LJ(orgPagingResponse, offset, z3);
            }
        }, 16)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS95S0201000_51(i3, goodsShelvesRepository, interfaceC2341641Ged2, 3), 39), new AConsumerS138S0100000_51((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository$getLiveGoodsShelvesList$11
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x00d2 A[PHI: r0 r3
              0x00d2: PHI (r0v25 java.lang.String) = (r0v24 java.lang.String), (r0v39 java.lang.String) binds: [B:24:0x00cf, B:14:0x0071] A[DONT_GENERATE, DONT_INLINE]
              0x00d2: PHI (r3v4 int) = (r3v3 int), (r3v7 int) binds: [B:24:0x00cf, B:14:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Throwable r13) {
                /*
                    r12 = this;
                    java.lang.Throwable r13 = (java.lang.Throwable) r13
                    X.1Ged r0 = r2
                    if (r0 == 0) goto L9
                    r0.onLoadFailed()
                L9:
                    com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository r0 = r3
                    com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.d
                    java.lang.Boolean r2 = java.lang.Boolean.FALSE
                    r0.setValue(r2)
                    long r5 = android.os.SystemClock.elapsedRealtime()
                    long r0 = r4
                    long r5 = r5 - r0
                    com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository r3 = r3
                    com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r3.LIZIZ
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.e
                    boolean r0 = r3.LJIIIZ()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r1.setValue(r0)
                    com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository r0 = r3
                    X.1Geu r0 = r0.LIZJ()
                    X.1GS9 r0 = r0.LJII
                    boolean r0 = r0.LIZIZ()
                    if (r0 == 0) goto L43
                    com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository r0 = r3
                    com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.f
                    r0.setValue(r2)
                L43:
                    com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository r0 = r3
                    com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
                    java.lang.Object r1 = r0.getValue()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r7 = r0 ^ 1
                    com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository r0 = r3
                    com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    r0.y = r7
                    boolean r0 = r13 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
                    java.lang.String r4 = ""
                    if (r0 == 0) goto Lc1
                    com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r13 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r13
                    int r0 = r13.getStatusCode()
                    if (r0 == 0) goto Lbc
                    int r3 = r13.getStatusCode()
                L6d:
                    java.lang.String r0 = r13.getMessage()
                    if (r0 != 0) goto Ld2
                L73:
                    com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository r0 = r3
                    com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r1 = r0.LIZIZ
                    X.1Geu r0 = r0.LIZJ()
                    X.1GS9 r8 = r0.LJII
                    java.util.Map<java.lang.String, java.lang.String> r2 = r6
                    java.lang.String r0 = "from"
                    java.lang.Object r9 = r2.get(r0)
                    java.lang.String r9 = (java.lang.String) r9
                    if (r9 != 0) goto L8b
                    java.lang.String r9 = "0"
                L8b:
                    com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository r0 = r3
                    X.1Geu r0 = r0.LIZJ()
                    int r0 = r0.LJFF
                    java.lang.String r10 = java.lang.String.valueOf(r0)
                    int r0 = r7
                    java.lang.String r11 = java.lang.String.valueOf(r0)
                    r1.getClass()
                    com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel.ol1(r3, r4, r5, r7, r8, r9, r10, r11)
                    X.14Oq r1 = new X.14Oq
                    java.lang.String r0 = "live_life_shelf_api_fail"
                    r1.<init>(r0)
                    X.C2238841CdD.LIZ(r1)
                    java.lang.String r0 = "202"
                    X.C2343131Gh2.LJIILJJIL(r0)
                    com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository r0 = r3
                    com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    r0.al1()
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                Lbc:
                    int r3 = r13.getCronetInternalErrorCode()
                    goto L6d
                Lc1:
                    boolean r0 = r13 instanceof com.ss.android.ugc.aweme.live.goodsshelves.manager.LiveLocalLifeApiException
                    if (r0 == 0) goto Ld4
                    com.ss.android.ugc.aweme.live.goodsshelves.manager.LiveLocalLifeApiException r13 = (com.ss.android.ugc.aweme.live.goodsshelves.manager.LiveLocalLifeApiException) r13
                    int r3 = r13.getStatusCode()
                    java.lang.String r0 = r13.getStatusMsg()
                    if (r0 != 0) goto Ld2
                    goto L73
                Ld2:
                    r4 = r0
                    goto L73
                Ld4:
                    boolean r0 = r13 instanceof java.lang.NullPointerException
                    if (r0 == 0) goto Le1
                    java.lang.String r0 = r13.getMessage()
                    if (r0 == 0) goto Ldf
                    r4 = r0
                Ldf:
                    r3 = -2
                    goto L73
                Le1:
                    java.lang.String r0 = r13.getMessage()
                    if (r0 == 0) goto Le8
                    r4 = r0
                Le8:
                    r3 = -10001(0xffffffffffffd8ef, float:NaN)
                    goto L73
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository$getLiveGoodsShelvesList$11.invoke(java.lang.Object):java.lang.Object");
            }
        }, 39));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        goodsShelvesRepository.LIZLLL.add(disposableSubscribe);
    }

    public static final class Companion {
        public final Single<String> getLiveGoodsShelveListPrefetch(String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, @QueryMap Map<String, String> queryMap, Map<String, String> map) {
            String strLJJJ;
            Intrinsics.checkNotNullParameter(queryMap, "queryMap");
            if (C3290019h.LIZ()) {
                C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                if (c2343671Ghu == null || (strLJJJ = c2343671Ghu.LJJIZ()) == null) {
                    strLJJJ = "/data/life/live/agg/card/detail/prefetch/paged/";
                }
            } else {
                C2343671Ghu c2343671Ghu2 = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
                if (c2343671Ghu2 == null || (strLJJJ = c2343671Ghu2.LJJJ()) == null) {
                    strLJJJ = "/data/life/live/agg/card/detail/prefetch/";
                }
            }
            Single<String> singleObserveOn = GoodsShelvesRepository.LJIILJJIL.getGoodsShelvesListPrefetch(strLJJJ, str, str2, str3, str4, num, num2, num3, num4, num5, queryMap, map).subscribeOn(Schedulers.io()).observeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
            return singleObserveOn;
        }
    }
}
