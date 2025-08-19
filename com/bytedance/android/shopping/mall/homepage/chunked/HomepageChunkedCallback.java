package com.bytedance.android.shopping.mall.homepage.chunked;

import X.C0CX7;
import X.C583560Mnv;
import X.C584030Mog;
import X.C588950Mwc;
import X.InterfaceC583980Mob;
import Y.ACallableS111S0200000_14;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECTrackDataDTO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.shopping.api.mall.model.ChunkedSectionData;
import com.bytedance.android.shopping.api.mall.model.ChunkedTrackAndRec;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS20S2300000_14;
import kotlin.jvm.internal.ALambdaS35S0301000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class HomepageChunkedCallback implements InterfaceC583980Mob<HomePageDTO> {
    public final C584030Mog LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final DataEngineWrapper LIZLLL;
    public final Lazy LJ;
    public final AtomicInteger LJFF;
    public final TransmitHandler LJI;
    public final Object LJII;
    public volatile HomePageDTO LJIIIIZZ;
    public volatile HomePageDTO LJIIIZ;
    public volatile int LJIIJ;
    public volatile boolean LJIIJJI;
    public volatile Map<String, String> LJIIL;
    public volatile Map<String, String> LJIILIIL;

    public final void LIZJ() {
        if (this.LJIIJ == 1 || (this.LJIIJ == 2 && this.LJIIIZ != null)) {
            LIZLLL(new ALambdaS845S0100000_14(this, 314));
        }
        this.LJIIJJI = true;
    }

    public final void LIZLLL(final Function0<Unit> function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            AsyncStackHandler.postAtFrontOfQueue(this.LJI, new Runnable() { // from class: X.0JZr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    public HomepageChunkedCallback(C584030Mog config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(301));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(302));
        this.LIZLLL = config.LIZLLL;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 313));
        this.LJFF = new AtomicInteger(0);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HomepageChunkedCallback_<init>_handler");
        this.LJI = transmitHandler;
        this.LJII = new Object();
    }

    public final void LJ(boolean z) {
        ECHybridListVO data;
        ArrayList<ECHybridListSectionVO> sections;
        List<ChunkedSectionData> chunkDataList;
        Object next;
        List<ChunkedTrackAndRec> chunkInfo;
        ECHybridListEngine eCHybridListEngine;
        ECHybridRecyclerView recyclerView;
        ChunkedTrackAndRec chunkedTrackAndRec;
        ECHybridListEngine eCHybridListEngine2;
        BaseViewHolder baseViewHolderFindViewHolderById;
        HashMap<String, Object> trackCommonData;
        String str;
        ECHybridListEngine eCHybridListEngine3 = (ECHybridListEngine) this.LJ.getValue();
        if (eCHybridListEngine3 != null && (data = eCHybridListEngine3.getData()) != null && (sections = data.getSections()) != null) {
            Iterator<ECHybridListSectionVO> it = sections.iterator();
            while (it.hasNext()) {
                ECHybridListSectionVO next2 = it.next();
                HomePageDTO homePageDTO = this.LJIIIZ;
                if (homePageDTO != null && (chunkDataList = homePageDTO.getChunkDataList()) != null) {
                    Iterator<T> it2 = chunkDataList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((ChunkedSectionData) next).getChunkSectionId(), next2.getSectionId())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ChunkedSectionData chunkedSectionData = (ChunkedSectionData) next;
                    if (chunkedSectionData != null && (chunkInfo = chunkedSectionData.getChunkInfo()) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : chunkInfo) {
                            if (((ChunkedTrackAndRec) obj).getId() != null) {
                                arrayList.add(obj);
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            Object next3 = it3.next();
                            String id = ((ChunkedTrackAndRec) next3).getId();
                            Intrinsics.checkNotNull(id);
                            linkedHashMap.put(id, next3);
                        }
                        if (Intrinsics.areEqual(next2.getSectionId(), "favorite_section")) {
                            ArrayList<ECHybridListItemVO> items = next2.getItems();
                            if (items != null) {
                                Iterator<ECHybridListItemVO> it4 = items.iterator();
                                while (it4.hasNext()) {
                                    ECHybridListItemVO next4 = it4.next();
                                    String itemId = next4.getItemId();
                                    if (itemId != null && (chunkedTrackAndRec = (ChunkedTrackAndRec) linkedHashMap.get(itemId)) != null) {
                                        ECTrackDataDTO trackData = chunkedTrackAndRec.getTrackData();
                                        if (trackData != null) {
                                            ECTrackDataDTO.Companion.getClass();
                                            next4.f5307m = C588950Mwc.LIZIZ(trackData, next4);
                                        }
                                        next4.LJIJJ(chunkedTrackAndRec.getRecommendInfo());
                                        String itemId2 = next4.getItemId();
                                        String recommendInfo = chunkedTrackAndRec.getRecommendInfo();
                                        if (itemId2 != null && recommendInfo != null && (eCHybridListEngine2 = (ECHybridListEngine) this.LJ.getValue()) != null && (baseViewHolderFindViewHolderById = eCHybridListEngine2.findViewHolderById(next2.getSectionId(), itemId2)) != null) {
                                            ECTrackDataVO trackData2 = next4.getTrackData();
                                            if (trackData2 != null) {
                                                trackCommonData = trackData2.getTrackCommonData();
                                            } else {
                                                trackCommonData = null;
                                            }
                                            ECTrackDataVO trackData3 = next4.getTrackData();
                                            if (trackData3 != null) {
                                                str = trackData3.h;
                                            } else {
                                                str = null;
                                            }
                                            baseViewHolderFindViewHolderById.k2(new C0CX7(recommendInfo, trackCommonData, str));
                                        }
                                    }
                                }
                            }
                            if (!z && (eCHybridListEngine = (ECHybridListEngine) this.LJ.getValue()) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
                                Iterator it5 = ((ArrayList) recyclerView.V).iterator();
                                while (it5.hasNext()) {
                                    ((Runnable) it5.next()).run();
                                }
                                ((ArrayList) recyclerView.V).clear();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC583980Mob
    public final void onSuccess(Object obj, String apiKey) {
        HomePageDTO homePageDTO = (HomePageDTO) obj;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        this.LIZ.LJI.invoke(homePageDTO);
        if (homePageDTO != null) {
            Single.fromCallable(new ACallableS111S0200000_14(this, homePageDTO, 2)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
        }
    }

    @Override // X.InterfaceC583980Mob
    public final void LIZ(String apiKey, Throwable error, ECHybridNetworkVO eCHybridNetworkVO) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ.LJII.invoke(apiKey, error, eCHybridNetworkVO);
    }

    @Override // X.InterfaceC583980Mob
    public final void LIZIZ(String apiKey, ECHybridNetworkVO eCHybridNetworkVO, String chunkedResult, HomePageDTO homePageDTO) {
        String chunkedSection;
        final HomePageDTO homePageDTO2 = homePageDTO;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(chunkedResult, "chunkedResult");
        this.LIZ.LIZIZ.invoke(homePageDTO2, Boolean.FALSE);
        if (this.LIZ.LIZJ && homePageDTO2 != null && Intrinsics.areEqual(homePageDTO2.getChunkedSection(), "rendering_data")) {
            Runnable runnable = new Runnable() { // from class: X.0Moh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (((Boolean) this.a.LIZIZ.getValue()).booleanValue()) {
                        DataEngineWrapper dataEngineWrapper = this.a.LIZLLL;
                        if (dataEngineWrapper != null) {
                            dataEngineWrapper.LJIILLIIL = true;
                        }
                        DataEngineWrapper dataEngineWrapper2 = this.a.LIZLLL;
                        if (dataEngineWrapper2 != null) {
                            dataEngineWrapper2.LJJIJL(homePageDTO2, true);
                        }
                    }
                }
            };
            if (((Boolean) this.LIZJ.getValue()).booleanValue()) {
                Intrinsics.checkNotNull(Schedulers.io().createWorker().LIZIZ(runnable));
            } else {
                runnable.run();
            }
        }
        int iIncrementAndGet = this.LJFF.incrementAndGet();
        DataEngineWrapper dataEngineWrapper = this.LIZLLL;
        if (dataEngineWrapper != null) {
            dataEngineWrapper.LJIIZILJ(new ALambdaS35S0301000_14(iIncrementAndGet, this, homePageDTO2, eCHybridNetworkVO, 3));
        }
        if (homePageDTO2 != null) {
            chunkedSection = homePageDTO2.getChunkedSection();
        } else {
            chunkedSection = null;
        }
        int i = 1;
        if (Intrinsics.areEqual(chunkedSection, "rendering_data")) {
            this.LJIIIIZZ = homePageDTO2;
            if (this.LJIIIZ != null) {
                C583560Mnv.LIZ(homePageDTO2, this.LJIIIZ);
                i = 2;
            }
            this.LJIIJ = i;
            LIZLLL(new ALambdaS20S2300000_14(this, apiKey, eCHybridNetworkVO, chunkedResult, homePageDTO2, 3));
            return;
        }
        if (!Intrinsics.areEqual(chunkedSection, "tracking_data")) {
            return;
        }
        this.LJIIIZ = homePageDTO2;
        synchronized (this.LJII) {
            if (this.LJIILIIL == null) {
                this.LJIILIIL = new LinkedHashMap();
            }
            List<ChunkedSectionData> chunkDataList = homePageDTO2.getChunkDataList();
            if (chunkDataList != null) {
                Iterator<T> it = chunkDataList.iterator();
                while (it.hasNext()) {
                    List<ChunkedTrackAndRec> chunkInfo = ((ChunkedSectionData) it.next()).getChunkInfo();
                    if (chunkInfo != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : chunkInfo) {
                            if (((ChunkedTrackAndRec) obj).getId() != null) {
                                arrayList.add(obj);
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ChunkedTrackAndRec chunkedTrackAndRec = (ChunkedTrackAndRec) it2.next();
                            String id = chunkedTrackAndRec.getId();
                            Intrinsics.checkNotNull(id);
                            Pair pair = TuplesKt.to(id, chunkedTrackAndRec.getRecommendInfo());
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                        Map<String, String> map = this.LJIILIIL;
                        if (map != null) {
                            map.putAll(linkedHashMap);
                        }
                    }
                }
            }
        }
        if (this.LJIIIIZZ == null || !this.LJIIJJI) {
            return;
        }
        LIZLLL(new ALambdaS845S0100000_14(this, 315));
    }
}
