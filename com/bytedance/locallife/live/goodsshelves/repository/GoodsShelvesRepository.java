package com.bytedance.locallife.live.goodsshelves.repository;

import X.C02JJ;
import X.C1511280pJz;
import X.C1511300pK1;
import X.C1GSS;
import X.C2340211GcK;
import X.C2340331GcW;
import X.C2340471Gck;
import X.C2340481Gcl;
import X.C2341281Ge3;
import X.C2341301Ge5;
import X.C2341541GeT;
import X.C2341671Geg;
import X.C2341701Gej;
import X.C2341721Gel;
import X.C2341761Gep;
import X.C2341801Get;
import X.C2341851Gey;
import X.C2342301Gfh;
import X.C2342471Gfy;
import X.C2343681Ghv;
import X.C5822028r;
import X.C5828028x;
import X.InterfaceC1511430pKE;
import X.InterfaceC2341631Gec;
import android.app.Activity;
import android.os.SystemClock;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.host.growth.ILifeUserGrowthService;
import com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.bytedance.locallife.live.experiment.LiveLocalLifeMultiThreadOPT;
import com.bytedance.locallife.live.goodsshelves.api.LiveGoodsShelvesApi;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.bean.ServerTimeExtra;
import com.bytedance.locallife.live.goodsshelves.manager.LiveLocalLifeApiException;
import com.bytedance.locallife.live.goodsshelves.manager.PagedCacheManager;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository;
import com.bytedance.locallife.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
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
import kotlin.jvm.internal.ALambdaS520S0200000_48;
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
    public C2341801Get LJII;
    public MutableLiveData LJIIIIZZ;
    public final C2341541GeT LJIIIZ;
    public LiveData<PagedList<C2342471Gfy>> LJIIJ;
    public final C2341721Gel LJIIJJI;

    public final C2341801Get LIZJ() {
        C2341801Get c2341801Get = this.LJII;
        if (c2341801Get != null) {
            return c2341801Get;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestParams");
        return null;
    }

    static {
        LiveGoodsShelvesApi.LIZ.getClass();
        LJIILJJIL = C2340211GcK.LIZ();
    }

    public final boolean LJIIIIZZ() {
        C2341761Gep value;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        if (this.LIZIZ.I.getValue() == null || (((value = this.LIZIZ.I.getValue()) != null && (liveGoodsShelvesResponse = value.e) != null && !liveGoodsShelvesResponse.hasCardData()) || this.LJIIIZ.LIZIZ(Integer.valueOf(LIZJ().LJFF)) == null)) {
            return true;
        }
        return false;
    }

    public final C2341761Gep LIZ() {
        PagedList<C2342471Gfy> value;
        PagedList pagedListLJIJI;
        PagedList<C2342471Gfy> value2;
        LiveData<PagedList<C2342471Gfy>> liveData = this.LJIIJ;
        C2341761Gep c2341761GepClone = null;
        if (liveData == null || (value = liveData.getValue()) == null || (pagedListLJIJI = value.LJIJI()) == null || pagedListLJIJI.isEmpty()) {
            return null;
        }
        C2341761Gep value3 = this.LIZIZ.I.getValue();
        if (value3 != null) {
            c2341761GepClone = value3.clone();
            LiveData<PagedList<C2342471Gfy>> liveData2 = this.LJIIJ;
            if (liveData2 != null && (value2 = liveData2.getValue()) != null) {
                PagedList it = value2.LJIJI();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                c2341761GepClone.l = it;
            }
        }
        return c2341761GepClone;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final void LJI(boolean z) {
        C2341701Gej c2341701Gej;
        MutableLiveData mutableLiveData = this.LJIIIIZZ;
        if (mutableLiveData != null && (c2341701Gej = (C2341701Gej) mutableLiveData.getValue()) != null) {
            if (z) {
                ?? r0 = c2341701Gej.LJIIIZ;
                if (r0 != 0) {
                    r0.invoke();
                }
                c2341701Gej.LJIIIZ = null;
                return;
            }
            ?? r02 = c2341701Gej.LJIIJ;
            if (r02 != 0) {
                r02.invoke();
            }
            c2341701Gej.LJIIJ = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Gel] */
    public GoodsShelvesRepository(String uniqueKey, LiveGoodsShelvesViewModel shelfViewModel) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(shelfViewModel, "shelfViewModel");
        this.LIZ = uniqueKey;
        this.LIZIZ = shelfViewModel;
        LiveGoodsShelvesApi.LIZ.getClass();
        this.LIZJ = C2340211GcK.LIZ();
        this.LIZLLL = new CopyOnWriteArrayList<>();
        this.LJ = "";
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJIIIZ = new C2341541GeT(uniqueKey);
        this.LJIIJJI = new InterfaceC1511430pKE() { // from class: X.1Gel
            @Override // X.InterfaceC1511430pKE
            public final boolean LIZIZ() {
                if (!LiveLocalLifeMultiThreadOPT.LIZIZ()) {
                    return false;
                }
                return !this.LIZ.LJFF.isEmpty();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1511430pKE
            public final void LIZ(Object obj) {
                List<Map<String, Object>> list;
                C2341761Gep c2341761Gep;
                Object next;
                PagedList pagedListLJIJI;
                C2341701Gej c2341701Gej;
                PagedList<C2342471Gfy> value;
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
                        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("callbackMap 不包含回调 lastUuid: ");
                        sb.append(this.LIZ.LJ);
                        sb.append(" newUuid: ");
                        sb.append(obj2);
                        sb.append(" hashCode: ");
                        sb.append(hashCode());
                        interfaceC1912620zlJLJ.e("LiveGoodsShelvesDSLResponse", StringBuilderCache.release(sb));
                        C2340411Gce.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-85"), TuplesKt.to("error_msg", "callbackMap 不包含回调")), false);
                        return;
                    }
                    if (list != null && !list.isEmpty()) {
                        try {
                            if (Intrinsics.areEqual(TrackLoadSettingsAtom.TYPE, ((Map) obj).get("data_update_type"))) {
                                Long l = (Long) TypeIntrinsics.asMutableMap(this.LIZ.LJI).remove(obj2);
                                if (l != null) {
                                    C2340411Gce.LIZ("live_life_dsl_process", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - l.longValue())), TuplesKt.to("count", String.valueOf(list.size())), TuplesKt.to("location", "shelf")), true);
                                }
                                Function1 function1 = (Function1) TypeIntrinsics.asMutableMap(this.LIZ.LJFF).remove(obj2);
                                if (function1 != null) {
                                    function1.invoke(list);
                                }
                            } else {
                                try {
                                    if (Intrinsics.areEqual("update", ((Map) obj).get("data_update_type"))) {
                                        Object obj4 = ((Map) obj).get("tab_id");
                                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Double");
                                        int iDoubleValue = (int) ((Double) obj4).doubleValue();
                                        GoodsShelvesRepository goodsShelvesRepository = this.LIZ;
                                        if (goodsShelvesRepository.LIZIZ.K.LIZ != iDoubleValue) {
                                            try {
                                                for (Map<String, Object> map : list) {
                                                    Object obj5 = map.get("card_id");
                                                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                                                    String str = (String) obj5;
                                                    Object obj6 = map.get("clone_flag");
                                                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Double");
                                                    int iDoubleValue2 = (int) ((Double) obj6).doubleValue();
                                                    C2341551GeU c2341551GeULIZIZ = goodsShelvesRepository.LJIIIZ.LIZIZ(Integer.valueOf(iDoubleValue));
                                                    if (c2341551GeULIZIZ != null && (c2341761Gep = c2341551GeULIZIZ.LIZ) != null) {
                                                        Iterator<T> it = c2341761Gep.l.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                next = it.next();
                                                                C2342471Gfy c2342471Gfy = (C2342471Gfy) next;
                                                                if (Intrinsics.areEqual(c2342471Gfy.LIZ.getCardId(), str) && c2342471Gfy.LIZ.getCloneFlag() == iDoubleValue2) {
                                                                    break;
                                                                }
                                                            } else {
                                                                next = null;
                                                                break;
                                                            }
                                                        }
                                                        C2342471Gfy c2342471Gfy2 = (C2342471Gfy) next;
                                                        if (c2342471Gfy2 != null) {
                                                            c2342471Gfy2.LIZJ = map;
                                                            c2342471Gfy2.LIZLLL = true;
                                                        }
                                                    }
                                                }
                                            } catch (Exception e) {
                                                e = e;
                                                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.rep.GoodsShelvesRepository$dataReceiver$1", "onDataReceived", "java/lang/Exception", ProfileManager.VERSION);
                                                C2340411Gce.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-85"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                                                Function1 function12 = (Function1) TypeIntrinsics.asMutableMap(this.LIZ.LJFF).remove(obj2);
                                                if (function12 != null) {
                                                    function12.invoke(null);
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            ArrayList arrayList = new ArrayList();
                                            LiveData<PagedList<C2342471Gfy>> liveData = this.LIZ.LJIIJ;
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
                                                        C2342471Gfy c2342471Gfy3 = (C2342471Gfy) next2;
                                                        if (Intrinsics.areEqual(c2342471Gfy3.LIZ.getCardId(), str2) && c2342471Gfy3.LIZ.getCloneFlag() == iDoubleValue3) {
                                                            c2342471Gfy3.LIZJ = map2;
                                                            c2342471Gfy3.LIZLLL = true;
                                                            arrayList.add(Integer.valueOf(i));
                                                        }
                                                        i = i2;
                                                    }
                                                }
                                            }
                                            if (arrayList.size() > 0) {
                                                this.LIZ.LJIIIZ.LIZLLL();
                                                MutableLiveData mutableLiveData = this.LIZ.LJIIIIZZ;
                                                if (mutableLiveData != null && (c2341701Gej = (C2341701Gej) mutableLiveData.getValue()) != null) {
                                                    GoodsShelvesRepository goodsShelvesRepository2 = this.LIZ;
                                                    goodsShelvesRepository2.LJIIIZ.LJ(goodsShelvesRepository2.LIZJ().LJFF, goodsShelvesRepository2.LIZ(), c2341701Gej.LJI, c2341701Gej.LJII, c2341701Gej.LJIIIIZZ);
                                                }
                                                this.LIZ.LIZIZ.hl1(arrayList);
                                            }
                                        }
                                        Long l2 = (Long) TypeIntrinsics.asMutableMap(this.LIZ.LJI).remove(obj2);
                                        if (l2 != null) {
                                            C2340411Gce.LIZ("live_life_dsl_process", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - l2.longValue())), TuplesKt.to("count", String.valueOf(list.size())), TuplesKt.to("location", "shelf")), true);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            }
                            Function1 function13 = (Function1) TypeIntrinsics.asMutableMap(this.LIZ.LJFF).remove(obj2);
                            if (function13 != null) {
                                function13.invoke(list);
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } else {
                        InterfaceC1912620zlJ interfaceC1912620zlJLJ2 = LiveLifeSaaSUtil.LJ();
                        String str3 = GoodsShelvesRepository.LJIILIIL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("从 lynxModule 返回结果不包含数据列表 ");
                        sb2.append(obj);
                        interfaceC1912620zlJLJ2.e(str3, StringBuilderCache.release(sb2));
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

    public final void LJ(int i, LiveLocalLifeMessage liveLocalLifeMessage) {
        int localOrder;
        int i2;
        String str;
        String str2;
        String string;
        C2341851Gey c2341851Gey;
        LiveGoodsShelvesCard liveGoodsShelvesCard;
        Activity currentActivity;
        this.LJIIIZ.LIZLLL();
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZIZ;
        C2341671Geg c2341671Geg = new C2341671Geg(4);
        c2341671Geg.LJ = i;
        c2341671Geg.LJFF = liveLocalLifeMessage;
        if (!liveGoodsShelvesViewModel.Yk1(c2341671Geg)) {
            return;
        }
        if (LiveLifeSaaSUtil.LJIIIIZZ() && (currentActivity = LiveLifeSaaSUtil.LIZLLL().getCurrentActivity()) != null) {
            ToastUtils.LIZ(currentActivity, "shelf data has been updated", 0);
        }
        int i3 = LIZJ().LJIIIIZZ;
        C2342471Gfy c2342471GfyCl1 = this.LIZIZ.cl1();
        if (c2342471GfyCl1 != null && (liveGoodsShelvesCard = c2342471GfyCl1.LIZ) != null) {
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
        if (liveLocalLifeMessage == null || (c2341851Gey = liveLocalLifeMessage.messageBody) == null || (str = c2341851Gey.LJIIJ) == null) {
            str = "";
        }
        linkedHashMap.put("request_reason", str);
        if (liveLocalLifeMessage != null && (string = Integer.valueOf(liveLocalLifeMessage.getUpdateType()).toString()) != null) {
            str3 = string;
        }
        linkedHashMap.put("update_type", str3);
        if (liveLocalLifeMessage != null && liveLocalLifeMessage.isRefreshSingleCard() && C5822028r.LIZ()) {
            List<String> listLIZIZ = liveLocalLifeMessage.getMessageBody().LIZIZ();
            if (listLIZIZ != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                LIZIZ(this, iCoerceAtLeast, i3, false, 2, null, str2, null, linkedHashMap, 16);
                return;
            }
            return;
        }
        LIZIZ(this, iCoerceAtLeast, i3, false, 2, null, null, new InterfaceC2341631Gec() { // from class: X.1Gef
            @Override // X.InterfaceC2341631Gec
            public final void onLoadFailed() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2341631Gec
            public final void LIZ(C2341761Gep pagingResponse) {
                int selectedTabId;
                C2341701Gej c2341701Gej;
                int offset;
                String strValueOf;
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
                if (i5 == selectedTabId && !this.LIZIZ.el1(selectedTabId)) {
                    InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
                    String str4 = GoodsShelvesRepository.LJIILIIL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tab 不匹配 混存当前返回数据 到指定tab：");
                    sb.append(selectedTabId);
                    interfaceC1912620zlJLJ.e(str4, StringBuilderCache.release(sb));
                    C2341541GeT c2341541GeT = this.LJIIIZ;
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
                    c2341541GeT.LJ(selectedTabId, pagingResponse, offset2, localOrder2, nextOffset);
                    return;
                }
                int i6 = 1;
                if (i5 != selectedTabId) {
                    this.LIZJ().LJFF = selectedTabId;
                    LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.LIZIZ;
                    C1511280pJz c1511280pJz = new C1511280pJz(selectedTabId, false);
                    liveGoodsShelvesViewModel2.getClass();
                    liveGoodsShelvesViewModel2.K = c1511280pJz;
                    LiveLocalLifeGoodsDisplayService liveLocalLifeGoodsDisplayService = LiveLocalLifeGoodsDisplayService.LIZ;
                    C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
                    if (selectedTabId != 1) {
                        if (selectedTabId != 2) {
                            strValueOf = String.valueOf(selectedTabId);
                        } else {
                            strValueOf = "nearby";
                        }
                    } else {
                        strValueOf = "all";
                    }
                    liveLocalLifeGoodsDisplayService.setCurrentListTabName(strValueOf);
                    i6 = 2;
                }
                MutableLiveData mutableLiveData = this.LJIIIIZZ;
                if (mutableLiveData != null && (c2341701Gej = (C2341701Gej) mutableLiveData.getValue()) != null) {
                    C2341541GeT c2341541GeT2 = this.LJIIIZ;
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse5 = pagingResponse.e;
                    if (liveGoodsShelvesResponse5 != null) {
                        offset = liveGoodsShelvesResponse5.getOffset();
                    } else {
                        offset = 0;
                    }
                    int i7 = c2341701Gej.LJII;
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse6 = pagingResponse.e;
                    if (liveGoodsShelvesResponse6 != null) {
                        nextOffset2 = liveGoodsShelvesResponse6.getNextOffset();
                    }
                    c2341541GeT2.LJ(selectedTabId, pagingResponse, offset, i7, nextOffset2);
                    c2341701Gej.LIZLLL.LJIILIIL = i6;
                    c2341701Gej.LJFF();
                }
            }
        }, linkedHashMap, 48);
    }

    public final Single<C2341761Gep> LIZLLL(final C2341761Gep c2341761Gep, final int i, final boolean z) {
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = c2341761Gep.e;
        if (liveGoodsShelvesResponse != null && liveGoodsShelvesResponse.getLynxTopbarData() != null) {
            this.LIZIZ.b.postValue(c2341761Gep.e);
        }
        Single<C2341761Gep> singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository$processPagingResponseByDslEngine$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C2341761Gep> emitter) {
                String str;
                List<LiveGoodsShelvesCard> card_list;
                int iLIZIZ;
                String strLJIIIZ;
                int i2;
                String str2;
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
                String str3;
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl13;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                GoodsShelvesRepository goodsShelvesRepository = this.LIZ;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                goodsShelvesRepository.getClass();
                goodsShelvesRepository.LJ = string;
                if (z && C5822028r.LIZ()) {
                    str = "update";
                } else {
                    str = TrackLoadSettingsAtom.TYPE;
                }
                GoodsShelvesRepository goodsShelvesRepository2 = this.LIZ;
                goodsShelvesRepository2.LJFF.put(goodsShelvesRepository2.LJ, new ALambdaS520S0200000_48(c2341761Gep, (C2341761Gep) emitter, (SingleEmitter<C2341761Gep>) 2));
                GoodsShelvesRepository goodsShelvesRepository3 = this.LIZ;
                goodsShelvesRepository3.LJI.put(goodsShelvesRepository3.LJ, Long.valueOf(SystemClock.elapsedRealtime()));
                LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = c2341761Gep.e;
                if (liveGoodsShelvesResponse2 != null && (card_list = liveGoodsShelvesResponse2.getCard_list()) != null && !card_list.isEmpty()) {
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = c2341761Gep.e;
                    if (liveGoodsShelvesResponse3 != null) {
                        iLIZIZ = liveGoodsShelvesResponse3.getSelectedTabId();
                    } else {
                        iLIZIZ = ShelfDefaultTabManager.LIZIZ();
                    }
                    LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine = this.LIZ.LIZIZ.F;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    GoodsShelvesRepository goodsShelvesRepository4 = this.LIZ;
                    C2341761Gep c2341761Gep2 = c2341761Gep;
                    int i3 = i;
                    linkedHashMap.put("call_id", goodsShelvesRepository4.LJ);
                    linkedHashMap.put("data_update_type", str);
                    linkedHashMap.put("server_data", c2341761Gep2.LIZJ());
                    linkedHashMap.put("offset", Integer.valueOf(i3));
                    linkedHashMap.put("room_data", C2340471Gck.LIZ(goodsShelvesRepository4.LIZ));
                    PagedCacheManager pagedCacheManager = goodsShelvesRepository4.LJIIIZ.LIZ;
                    if (pagedCacheManager != null) {
                        strLJIIIZ = pagedCacheManager.LJIIIZ(iLIZIZ);
                    } else {
                        strLJIIIZ = "2";
                    }
                    C1GSS c1gss = c2341761Gep2.b;
                    String str4 = c1gss.LIZ;
                    if (str4 == null) {
                        str4 = "icon";
                    }
                    String str5 = c1gss.LIZLLL;
                    if (str5 == null) {
                        str5 = "life_icon_click";
                    }
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(goodsShelvesRepository4.LIZ);
                    if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl13 = liveLocalLifeViewModelLIZ.dl1(1)) != null && liveGoodsShelvesViewModelDl13.A) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    int i4 = i2 ^ 1;
                    if (c2341761Gep2.b.LJFF) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_type", Integer.valueOf(c2341761Gep2.h)), TuplesKt.to("shelf_action_type", Integer.valueOf(c2341761Gep2.c)), TuplesKt.to("shelf_data_type", Integer.valueOf(c2341761Gep2.d)), TuplesKt.to("is_location_enabled", Integer.valueOf(LiveLifeSaaSUtil.LJFF().isLocationEnabled() ? 1 : 0)), TuplesKt.to("data_cache_type", strLJIIIZ), TuplesKt.to("page_source", str4), TuplesKt.to("room_unique_key", goodsShelvesRepository4.LIZ), TuplesKt.to("shelf_id", String.valueOf(c2341761Gep2.h)), TuplesKt.to("shelf_from_position", str5), TuplesKt.to("disable_report_shelf_show", Integer.valueOf(i4)), TuplesKt.to("current_screen_mode", str2));
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(goodsShelvesRepository4.LIZ);
                    if (liveLocalLifeViewModelLIZ2 != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ2.dl1(1)) != null && (str3 = liveGoodsShelvesViewModelDl12.z) != null) {
                        mapMutableMapOf.put("btm_page_id", str3);
                    }
                    Map mapLJIIJ = C2342301Gfh.LJIIJ();
                    if (mapLJIIJ != null) {
                        mapMutableMapOf.put("settings", mapLJIIJ);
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
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(this.LIZ.LIZ);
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
        Intrinsics.checkNotNullExpressionValue(singleCreate, "private fun processPagin…        }\n        }\n    }");
        return singleCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(int i, String str, boolean z) {
        MutableLiveData mutableLiveData;
        C2341701Gej c2341701Gej;
        Activity currentActivity;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZIZ;
        C2341671Geg c2341671Geg = new C2341671Geg(5);
        c2341671Geg.LIZIZ = i;
        c2341671Geg.LJI = str;
        c2341671Geg.LJII = z;
        if (!liveGoodsShelvesViewModel.Yk1(c2341671Geg)) {
            return;
        }
        if (LiveLifeSaaSUtil.LJIIIIZZ() && (currentActivity = LiveLifeSaaSUtil.LIZLLL().getCurrentActivity()) != null) {
            ToastUtils.LIZ(currentActivity, "anchor to target product", 0);
        }
        if (z && (mutableLiveData = this.LJIIIIZZ) != null && (c2341701Gej = (C2341701Gej) mutableLiveData.getValue()) != null) {
            this.LJIIIZ.LJ(LIZJ().LJFF, LIZ(), c2341701Gej.LJI, c2341701Gej.LJII, c2341701Gej.LJIIIIZZ);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_reason", "anchor_product");
        LIZJ().LJI = 1;
        LIZJ().LJFF = i;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.LIZIZ;
        C1511280pJz c1511280pJz = new C1511280pJz(i, false);
        liveGoodsShelvesViewModel2.getClass();
        liveGoodsShelvesViewModel2.K = c1511280pJz;
        LIZIZ(this, 0, LIZJ().LJIIIIZZ, false, 2, str, null, new InterfaceC2341631Gec() { // from class: X.1Gee
            @Override // X.InterfaceC2341631Gec
            public final void onLoadFailed() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2341631Gec
            public final void LIZ(C2341761Gep pagingResponse) {
                int selectedTabId;
                MutableLiveData mutableLiveData2;
                C2341701Gej c2341701Gej2;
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
                if (liveGoodsShelvesViewModel3.el1(selectedTabId) && (mutableLiveData2 = this.LIZ.LJIIIIZZ) != null && (c2341701Gej2 = (C2341701Gej) mutableLiveData2.getValue()) != null) {
                    C2341541GeT c2341541GeT = this.LIZ.LJIIIZ;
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
                    int i2 = c2341701Gej2.LJII;
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse4 = pagingResponse.e;
                    if (liveGoodsShelvesResponse4 != null) {
                        nextOffset = liveGoodsShelvesResponse4.getNextOffset();
                    } else {
                        nextOffset = 0;
                    }
                    c2341541GeT.LJ(selectedTabId2, pagingResponse, offset, i2, nextOffset);
                    c2341701Gej2.LIZLLL.LJIILIIL = 3;
                    c2341701Gej2.LJFF();
                }
            }
        }, linkedHashMap, 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(int i, int i2, boolean z, boolean z2) {
        MutableLiveData mutableLiveData;
        C2341701Gej c2341701Gej;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZIZ;
        C1511280pJz c1511280pJz = new C1511280pJz(i, z);
        liveGoodsShelvesViewModel.getClass();
        liveGoodsShelvesViewModel.K = c1511280pJz;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.LIZIZ;
        C2341671Geg c2341671Geg = new C2341671Geg(3);
        c2341671Geg.LIZIZ = i;
        c2341671Geg.LIZLLL = i2;
        c2341671Geg.LIZJ = z;
        if (liveGoodsShelvesViewModel2.Yk1(c2341671Geg) && LIZJ().LJFF != i && (mutableLiveData = this.LJIIIIZZ) != null && (c2341701Gej = (C2341701Gej) mutableLiveData.getValue()) != null) {
            if (!z2) {
                this.LJIIIZ.LJ(LIZJ().LJFF, LIZ(), c2341701Gej.LJI, c2341701Gej.LJII, c2341701Gej.LJIIIIZZ);
            }
            LIZJ().LJFF = i;
            LIZJ().LJI = 3;
            c2341701Gej.LIZLLL.LJIILIIL = i2;
            c2341701Gej.LJFF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(final GoodsShelvesRepository goodsShelvesRepository, int i, int i2, final boolean z, final int i3, String str, String str2, InterfaceC2341631Gec interfaceC2341631Gec, Map map, int i4) {
        C2341671Geg c2341671Geg;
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
        MutableLiveData<C2341281Ge3> mutableLiveDataEl1;
        C2341281Ge3 value;
        C2341301Ge5 c2341301Ge5LIZLLL;
        Long lLIZ;
        final Map map4 = map;
        final InterfaceC2341631Gec interfaceC2341631Gec2 = interfaceC2341631Gec;
        String str4 = str2;
        String str5 = str;
        if ((i4 & 16) != 0) {
            str5 = null;
        }
        if ((i4 & 32) != 0) {
            str4 = null;
        }
        if ((i4 & 64) != 0) {
            interfaceC2341631Gec2 = null;
        }
        if ((i4 & 128) != 0) {
            map4 = null;
        }
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = goodsShelvesRepository.LIZIZ;
        C2341801Get requestParams = goodsShelvesRepository.LIZJ();
        liveGoodsShelvesViewModel.getClass();
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        int i5 = requestParams.LJI;
        if (i5 == 4) {
            c2341671Geg = new C2341671Geg(2);
        } else if (i5 == 1) {
            if (str5 != null) {
                c2341671Geg = new C2341671Geg(5);
            } else {
                c2341671Geg = new C2341671Geg(4);
            }
        } else if (i5 == 3) {
            c2341671Geg = new C2341671Geg(3);
        } else {
            c2341671Geg = null;
        }
        liveGoodsShelvesViewModel.L = c2341671Geg;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(goodsShelvesRepository.LIZ);
        if (liveLocalLifeViewModelLIZ2 == null || (mutableLiveDataEl1 = liveLocalLifeViewModelLIZ2.el1()) == null || (value = mutableLiveDataEl1.getValue()) == null || (c2341301Ge5LIZLLL = value.LIZLLL()) == null || (lLIZ = c2341301Ge5LIZLLL.LIZ()) == null || (string = lLIZ.toString()) == null || string.length() == 0) {
            string = goodsShelvesRepository.LIZJ().LIZ;
        }
        final Map<String, String> mapLIZ = goodsShelvesRepository.LIZJ().LJII.LIZ();
        if (!mapLIZ.containsKey("source_type")) {
            mapLIZ.put("source_type", String.valueOf(goodsShelvesRepository.LIZJ().LJ));
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(goodsShelvesRepository.LIZ);
        if (liveLocalLifeViewModelLIZ3 != null && (map3 = liveLocalLifeViewModelLIZ3.z) != null) {
            map2 = map3.get(goodsShelvesRepository.LIZJ().LJII.LIZIZ);
            if (map2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    if (C2340471Gck.LIZJ(entry.getValue())) {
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
        if (liveGoodsShelvesViewModel2.f8013t <= 0 || jElapsedRealtime == 0) {
            liveGoodsShelvesViewModel2.f8013t = jElapsedRealtime;
        }
        if (i3 == 0) {
            str3 = "click";
        } else {
            str3 = "update";
        }
        mapLIZ.put(Scene.SCENE_SERVICE, str3);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(goodsShelvesRepository.LIZ);
        mapLIZ.put("enter_from_merge", liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge());
        mapLIZ.put("enter_method", liveLocalLifeRoomInfoLIZLLL.getEnterMethod());
        mapLIZ.put("action_type", liveLocalLifeRoomInfoLIZLLL.getActionType());
        mapLIZ.put("sale_channel", liveLocalLifeRoomInfoLIZLLL.getSaleChannel());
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
        if ((map2 == null || map2.get("pin_cards") == null) && (requestParamsV2 = liveLocalLifeRoomInfoLIZLLL.getRequestParamsV2()) != null && (obj = requestParamsV2.get("pin_cards")) != null) {
            if (!(obj instanceof String)) {
                obj = null;
            }
            mapLIZ.put("pin_cards", obj);
        }
        if ((map2 == null || map2.get("livehead_info_json") == null) && (requestParamsV22 = liveLocalLifeRoomInfoLIZLLL.getRequestParamsV2()) != null && (obj2 = requestParamsV22.get("livehead_info_json")) != null) {
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            mapLIZ.put("livehead_info_json", obj2);
        }
        Map<String, String> mapLIZ2 = HostServiceUtilsKt.LJJL().LIZ(ILifeUserGrowthService.SaaSTraceBizTag.LIVE_SHELF);
        LiveGoodsShelvesResponse value2 = goodsShelvesRepository.LIZIZ.b.getValue();
        if (value2 != null) {
            boolIsTalentShowcase = value2.isTalentShowcase();
        } else {
            boolIsTalentShowcase = null;
        }
        if ((str4 == null || str4.length() == 0) && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(goodsShelvesRepository.LIZ)) != null) {
            liveLocalLifeViewModelLIZ.L = null;
        }
        Single singleRetry = goodsShelvesRepository.LIZJ.getPagedGoodsShelvesList(string, goodsShelvesRepository.LIZJ().LIZIZ, goodsShelvesRepository.LIZJ().LIZJ, goodsShelvesRepository.LIZJ().LIZLLL, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(goodsShelvesRepository.LIZJ().LJFF), Integer.valueOf(ShelfDefaultTabManager.LIZIZ()), Integer.valueOf(C02JJ.LIZ()), mapLIZ, mapLIZ2).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).map(new Function() { // from class: X.1Geo
            /* JADX WARN: Removed duplicated region for block: B:77:0x0151  */
            @Override // io.reactivex.functions.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r20) {
                /*
                    Method dump skipped, instructions count: 833
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2341751Geo.apply(java.lang.Object):java.lang.Object");
            }
        }).compose(new SingleTransformer() { // from class: X.1Gi2
            @Override // io.reactivex.SingleTransformer
            public final SingleSource<C2341761Gep> apply(Single<C2341761Gep> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.flatMap(new Function() { // from class: X.1Ghx
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object obj3) {
                        int status_code;
                        String status_msg;
                        C2341761Gep res = (C2341761Gep) obj3;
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
        }).retry(C2340331GcW.LIZ.LIZIZ().getTimes(), new Predicate() { // from class: X.1GeJ
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj3) {
                int cronetInternalErrorCode;
                String str6;
                Throwable throwable = (Throwable) obj3;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (throwable instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) throwable;
                    if (cronetIOException.getStatusCode() != 0) {
                        cronetInternalErrorCode = cronetIOException.getStatusCode();
                    } else {
                        cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
                    }
                    str6 = cronetIOException.url;
                    Intrinsics.checkNotNullExpressionValue(str6, "throwable.url");
                } else {
                    cronetInternalErrorCode = -1;
                    str6 = "/data/life/live/agg/card/detail/";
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
                        mapLIZ.put("from", ProfileManager.VERSION);
                        C2342261Gfd.LIZJ(cronetInternalErrorCode, str6, String.valueOf(this.a.LIZJ().LJFF), String.valueOf(i3), true);
                        return true;
                    }
                }
                C2342261Gfd.LIZJ(cronetInternalErrorCode, str6, String.valueOf(this.a.LIZJ().LJFF), String.valueOf(i3), false);
                return false;
            }
        });
        final boolean z3 = z2;
        final InterfaceC2341631Gec interfaceC2341631Gec3 = interfaceC2341631Gec2;
        final Map map7 = map4;
        Disposable disposableSubscribe = singleRetry.flatMap(new Function() { // from class: X.1GeZ
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj3) {
                boolean z4;
                Integer numValueOf;
                int status_code;
                String string2;
                LiveGoodsShelvesResponse value3;
                C2341761Gep orgPagingResponse = (C2341761Gep) obj3;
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
                    C1GSS c1gss = goodsShelvesRepository.LIZJ().LJII;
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
                    LiveGoodsShelvesViewModel.ml1(status_code2, jElapsedRealtime2, false, c1gss, str7, extra, strValueOf, strValueOf2, map8);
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
                    C1GSS c1gss2 = goodsShelvesRepository.LIZJ().LJII;
                    String str8 = mapLIZ.get("from");
                    if (str8 != null) {
                        str6 = str8;
                    }
                    String strValueOf3 = String.valueOf(goodsShelvesRepository.LIZJ().LJFF);
                    String strValueOf4 = String.valueOf(i3);
                    liveGoodsShelvesViewModel4.getClass();
                    LiveGoodsShelvesViewModel.kl1(status_code, strRelease, jElapsedRealtime2, z4, c1gss2, str6, strValueOf3, strValueOf4);
                }
                GoodsShelvesRepository goodsShelvesRepository2 = goodsShelvesRepository;
                LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = orgPagingResponse.e;
                if (liveGoodsShelvesResponse2 != null) {
                    offset = liveGoodsShelvesResponse2.getOffset();
                }
                return goodsShelvesRepository2.LIZLLL(orgPagingResponse, offset, z3);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.1Geb
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj3) {
                LiveGoodsShelvesResponse liveGoodsShelvesResponse;
                C2343681Ghv c2343681GhvLJFF;
                C2341761Gep c2341761Gep = (C2341761Gep) obj3;
                if (c2341761Gep != null && (liveGoodsShelvesResponse = c2341761Gep.e) != null && liveGoodsShelvesResponse.getStatus_code() == 0) {
                    List<LiveGoodsShelvesCard> card_list = liveGoodsShelvesResponse.getCard_list();
                    if (card_list != null && !card_list.isEmpty()) {
                        if (i3 != 1) {
                            goodsShelvesRepository.LIZIZ.I.setValue(c2341761Gep);
                        }
                        InterfaceC2341631Gec interfaceC2341631Gec4 = interfaceC2341631Gec2;
                        if (interfaceC2341631Gec4 != null) {
                            interfaceC2341631Gec4.LIZ(c2341761Gep);
                        }
                        HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_shelf_api_success");
                    } else if (goodsShelvesRepository.LJIIIIZZ() && ((c2343681GhvLJFF = C2342301Gfh.LJFF()) == null || c2343681GhvLJFF.LJIIJ() == 1)) {
                        goodsShelvesRepository.LIZIZ.d.setValue(Boolean.FALSE);
                        goodsShelvesRepository.LIZIZ.e.setValue(Boolean.TRUE);
                        GoodsShelvesRepository goodsShelvesRepository2 = goodsShelvesRepository;
                        goodsShelvesRepository2.LIZIZ.f.setValue(Boolean.valueOf(goodsShelvesRepository2.LIZJ().LJII.LIZIZ()));
                        LiveGoodShelvesShowAndClickTrackerKt.sendShelfShowErrorLog("204");
                    } else {
                        GoodsShelvesRepository goodsShelvesRepository3 = goodsShelvesRepository;
                        if (goodsShelvesRepository3.LIZJ().LJII.LIZIZ() && goodsShelvesRepository3.LJIIIIZZ()) {
                            MutableLiveData<Boolean> mutableLiveData = goodsShelvesRepository.LIZIZ.e;
                            Boolean bool = Boolean.TRUE;
                            mutableLiveData.setValue(bool);
                            goodsShelvesRepository.LIZIZ.f.setValue(bool);
                            LiveGoodShelvesShowAndClickTrackerKt.sendShelfShowErrorLog("204");
                        } else {
                            LiveGoodShelvesShowAndClickTrackerKt.sendShelfShowErrorLog("204");
                        }
                    }
                } else {
                    InterfaceC2341631Gec interfaceC2341631Gec5 = interfaceC2341631Gec2;
                    if (interfaceC2341631Gec5 != null) {
                        interfaceC2341631Gec5.onLoadFailed();
                    }
                    GoodsShelvesRepository goodsShelvesRepository4 = goodsShelvesRepository;
                    goodsShelvesRepository4.LIZIZ.e.setValue(Boolean.valueOf(goodsShelvesRepository4.LJIIIIZZ()));
                    LiveGoodShelvesShowAndClickTrackerKt.sendShelfShowErrorLog("203");
                }
                goodsShelvesRepository.LIZIZ.al1();
            }
        }, new Consumer() { // from class: X.1GeY
            /* JADX WARN: Removed duplicated region for block: B:26:0x00d0 A[PHI: r0 r3
              0x00d0: PHI (r0v25 java.lang.String) = (r0v24 java.lang.String), (r0v38 java.lang.String) binds: [B:24:0x00cd, B:14:0x0072] A[DONT_GENERATE, DONT_INLINE]
              0x00d0: PHI (r3v4 int) = (r3v3 int), (r3v7 int) binds: [B:24:0x00cd, B:14:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // io.reactivex.functions.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(java.lang.Object r13) {
                /*
                    r12 = this;
                    java.lang.Throwable r13 = (java.lang.Throwable) r13
                    X.1Gec r0 = r1
                    if (r0 == 0) goto L9
                    r0.onLoadFailed()
                L9:
                    com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository r0 = r2
                    com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.d
                    java.lang.Boolean r2 = java.lang.Boolean.FALSE
                    r0.setValue(r2)
                    long r5 = android.os.SystemClock.elapsedRealtime()
                    long r0 = r3
                    long r5 = r5 - r0
                    com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository r3 = r2
                    com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r3.LIZIZ
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.e
                    boolean r0 = r3.LJIIIIZZ()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r1.setValue(r0)
                    com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository r0 = r2
                    X.1Get r0 = r0.LIZJ()
                    X.1GSS r0 = r0.LJII
                    boolean r0 = r0.LIZIZ()
                    if (r0 == 0) goto L43
                    com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository r0 = r2
                    com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.f
                    r0.setValue(r2)
                L43:
                    com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository r0 = r2
                    com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
                    java.lang.Object r1 = r0.getValue()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    r7 = r0 ^ 1
                    com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository r0 = r2
                    com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    r0.y = r7
                    boolean r0 = r13 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
                    java.lang.String r4 = ""
                    if (r0 == 0) goto Lbf
                    r1 = r13
                    com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r1 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r1
                    int r0 = r1.getStatusCode()
                    if (r0 == 0) goto Lba
                    int r3 = r1.getStatusCode()
                L6e:
                    java.lang.String r0 = r13.getMessage()
                    if (r0 != 0) goto Ld0
                L74:
                    com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository r0 = r2
                    com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r1 = r0.LIZIZ
                    X.1Get r0 = r0.LIZJ()
                    X.1GSS r8 = r0.LJII
                    java.util.Map<java.lang.String, java.lang.String> r2 = r5
                    java.lang.String r0 = "from"
                    java.lang.Object r9 = r2.get(r0)
                    java.lang.String r9 = (java.lang.String) r9
                    if (r9 != 0) goto L8c
                    java.lang.String r9 = "0"
                L8c:
                    com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository r0 = r2
                    X.1Get r0 = r0.LIZJ()
                    int r0 = r0.LJFF
                    java.lang.String r10 = java.lang.String.valueOf(r0)
                    int r0 = r6
                    java.lang.String r11 = java.lang.String.valueOf(r0)
                    r1.getClass()
                    com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel.kl1(r3, r4, r5, r7, r8, r9, r10, r11)
                    X.1GcU r1 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJLIIIJ()
                    java.lang.String r0 = "live_life_shelf_api_fail"
                    r1.LIZ(r0)
                    java.lang.String r0 = "202"
                    com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt.sendShelfShowErrorLog(r0)
                    com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository r0 = r2
                    com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.LIZIZ
                    r0.al1()
                    return
                Lba:
                    int r3 = r1.getCronetInternalErrorCode()
                    goto L6e
                Lbf:
                    boolean r0 = r13 instanceof com.bytedance.locallife.live.goodsshelves.manager.LiveLocalLifeApiException
                    if (r0 == 0) goto Ld2
                    com.bytedance.locallife.live.goodsshelves.manager.LiveLocalLifeApiException r13 = (com.bytedance.locallife.live.goodsshelves.manager.LiveLocalLifeApiException) r13
                    int r3 = r13.getStatusCode()
                    java.lang.String r0 = r13.getStatusMsg()
                    if (r0 != 0) goto Ld0
                    goto L74
                Ld0:
                    r4 = r0
                    goto L74
                Ld2:
                    boolean r0 = r13 instanceof java.lang.NullPointerException
                    if (r0 == 0) goto Ldf
                    java.lang.String r0 = r13.getMessage()
                    if (r0 == 0) goto Ldd
                    r4 = r0
                Ldd:
                    r3 = -2
                    goto L74
                Ldf:
                    java.lang.String r0 = r13.getMessage()
                    if (r0 == 0) goto Le6
                    r4 = r0
                Le6:
                    r3 = -10001(0xffffffffffffd8ef, float:NaN)
                    goto L74
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2341591GeY.accept(java.lang.Object):void");
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "fun getLiveGoodsShelvesL… }).addSelfToList()\n    }");
        goodsShelvesRepository.LIZLLL.add(disposableSubscribe);
    }

    public static final class Companion {
        public final Single<String> getLiveGoodsShelveListPrefetch(String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, @QueryMap Map<String, String> queryMap, Map<String, String> map) {
            String strLJJJ;
            Intrinsics.checkNotNullParameter(queryMap, "queryMap");
            if (C5828028x.LIZ()) {
                C2343681Ghv c2343681GhvLJFF = C2342301Gfh.LJFF();
                if (c2343681GhvLJFF == null || (strLJJJ = c2343681GhvLJFF.LJJIZ()) == null) {
                    strLJJJ = "/data/life/live/agg/card/detail/prefetch/paged/";
                }
            } else {
                C2343681Ghv c2343681GhvLJFF2 = C2342301Gfh.LJFF();
                if (c2343681GhvLJFF2 == null || (strLJJJ = c2343681GhvLJFF2.LJJJ()) == null) {
                    strLJJJ = "/data/life/live/agg/card/detail/prefetch/";
                }
            }
            Single<String> singleObserveOn = GoodsShelvesRepository.LJIILJJIL.getGoodsShelvesListPrefetch(strLJJJ, str, str2, str3, str4, num, num2, num3, num4, num5, queryMap, map).subscribeOn(Schedulers.io()).observeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(singleObserveOn, "api.getGoodsShelvesListP…bserveOn(Schedulers.io())");
            return singleObserveOn;
        }
    }
}
