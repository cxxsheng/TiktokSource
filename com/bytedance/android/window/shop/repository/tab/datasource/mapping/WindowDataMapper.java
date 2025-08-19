package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C01P2;
import X.C0NJ0;
import X.C0NJW;
import X.C0NJX;
import X.C0NJY;
import X.C0NM6;
import X.C0NP9;
import X.C0NPE;
import X.C2562709uI;
import X.C369201Ot;
import X.C416801cx;
import X.C595980NIz;
import X.C597090NNg;
import X.C597380NOj;
import X.C597910NQk;
import X.C606810NkK;
import X.C606840NkN;
import X.C606880NkR;
import X.C606960NkZ;
import X.C606990Nkc;
import X.C607020Nkf;
import X.C607040Nkh;
import X.C607190Nkw;
import X.C607200Nkx;
import X.C607320Nl9;
import X.C607330NlA;
import X.C607550NlW;
import X.C607560NlX;
import X.C607570NlY;
import X.C607580NlZ;
import X.C607590Nla;
import X.C607600Nlb;
import X.C607610Nlc;
import X.C607680Nlj;
import X.C607800Nlv;
import X.C608790NnW;
import X.C608900Nnh;
import X.C608910Nni;
import X.C608920Nnj;
import X.C609050Nnw;
import X.C609070Nny;
import X.C609680Nox;
import X.C609730Np2;
import X.C609820NpB;
import X.C610010NpU;
import X.C611340Nrd;
import X.C611570Ns0;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.window.shop.holder.factory.WindowDynamicHolderFactory;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.vivo.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class WindowDataMapper {
    public static final Map<Integer, C595980NIz> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(3005, C0NJ0.LIZ(C607200Nkx.class, new WindowDataMapper$customSingleTransformers$1(C607190Nkw.f1883m))), TuplesKt.to(3002, C0NJ0.LIZ(C606990Nkc.class, new WindowDataMapper$customSingleTransformers$2(C606810NkK.n))), TuplesKt.to(2503, C0NJ0.LIZ(C606880NkR.class, new WindowDataMapper$customSingleTransformers$3(C606840NkN.f1880m))), TuplesKt.to(3003, C0NJ0.LIZ(Object.class, new WindowDataMapper$customSingleTransformers$4(C607320Nl9.j))), TuplesKt.to(3004, C0NJ0.LIZ(Object.class, new WindowDataMapper$customSingleTransformers$5(C607330NlA.j))));
    public static final Map<Integer, C595980NIz> LIZIZ;
    public static final Map<Integer, C595980NIz> LIZJ;
    public static final Map<Integer, C595980NIz> LIZLLL;
    public static final Map<Integer, C595980NIz> LJ;
    public static final Map<Integer, C595980NIz> LJFF;
    public static final ConcurrentHashMap<Integer, C595980NIz> LJI;
    public static final Map<Integer, Pair<Class<?>, Function1<Object, List<C0NPE>>>> LJII;

    static {
        C607580NlZ c607580NlZ = C607580NlZ.LIZ;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(101, C0NJ0.LIZ(C609050Nnw.class, new WindowDataMapper$productSingleTransformers$1(c607580NlZ))), TuplesKt.to(103, C0NJ0.LIZ(C609050Nnw.class, new WindowDataMapper$productSingleTransformers$2(c607580NlZ))), TuplesKt.to(Integer.valueOf(BuildConfig.VERSION_CODE), C0NJ0.LIZ(WindowV2ProductItemDTO.class, new WindowDataMapper$productSingleTransformers$3(c607580NlZ))), TuplesKt.to(505, C0NJ0.LIZ(C369201Ot.class, new WindowDataMapper$productSingleTransformers$4(C597910NQk.k))), TuplesKt.to(501, C0NJ0.LIZ(C607610Nlc.class, new WindowDataMapper$productSingleTransformers$5(c607580NlZ))), TuplesKt.to(102, C0NJ0.LIZ(C610010NpU.class, new WindowDataMapper$productSingleTransformers$6(c607580NlZ))));
        C607590Nla c607590Nla = C607590Nla.LIZ;
        LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(201, C0NJ0.LIZ(C608790NnW.class, new WindowDataMapper$videoSingleTransformers$1(c607590Nla))), TuplesKt.to(202, C0NJ0.LIZ(C608790NnW.class, new WindowDataMapper$videoSingleTransformers$2(c607590Nla))), TuplesKt.to(203, C0NJ0.LIZ(C608790NnW.class, new WindowDataMapper$videoSingleTransformers$3(c607590Nla))), TuplesKt.to(204, C0NJ0.LIZ(C608790NnW.class, new WindowDataMapper$videoSingleTransformers$4(c607590Nla))), TuplesKt.to(205, C0NJ0.LIZ(C608790NnW.class, new WindowDataMapper$videoSingleTransformers$5(c607590Nla))), TuplesKt.to(206, C0NJ0.LIZ(C608790NnW.class, new WindowDataMapper$videoSingleTransformers$6(c607590Nla))), TuplesKt.to(207, C0NJ0.LIZ(C611340Nrd.class, new WindowDataMapper$videoSingleTransformers$7(c607590Nla))), TuplesKt.to(208, C0NJ0.LIZ(C611340Nrd.class, new WindowDataMapper$videoSingleTransformers$8(c607590Nla))));
        C607570NlY c607570NlY = C607570NlY.LIZ;
        LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to(303, C0NJ0.LIZ(C607040Nkh.class, new WindowDataMapper$liveHotSingleTransformers$1(c607570NlY))), TuplesKt.to(302, C0NJ0.LIZ(C2562709uI.class, new WindowDataMapper$liveHotSingleTransformers$2(c607570NlY))), TuplesKt.to(301, C0NJ0.LIZ(C607800Nlv.class, new WindowDataMapper$liveHotSingleTransformers$3(c607570NlY))), TuplesKt.to(305, C0NJ0.LIZ(C608900Nnh.class, new WindowDataMapper$liveHotSingleTransformers$4(c607570NlY))), TuplesKt.to(308, C0NJ0.LIZ(C608920Nnj.class, new WindowDataMapper$liveHotSingleTransformers$5(c607570NlY))), TuplesKt.to(307, C0NJ0.LIZ(C608910Nni.class, new WindowDataMapper$liveHotSingleTransformers$6(c607570NlY))), TuplesKt.to(309, C0NJ0.LIZ(C0NM6.class, new WindowDataMapper$liveHotSingleTransformers$7(c607570NlY))));
        LJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(402, C0NJ0.LIZ(C609070Nny.class, new WindowDataMapper$discoverySingleTransformers$1(C607560NlX.LIZ))));
        C607600Nlb c607600Nlb = C607600Nlb.LIZ;
        LJFF = MapsKt__MapsKt.mapOf(TuplesKt.to(701, C0NJ0.LIZ(C609680Nox.class, new WindowDataMapper$headerTransformers$1(c607600Nlb))), TuplesKt.to(702, C0NJ0.LIZ(C609820NpB.class, new WindowDataMapper$headerTransformers$2(c607600Nlb))), TuplesKt.to(703, C0NJ0.LIZ(C609730Np2.class, new WindowDataMapper$headerTransformers$3(c607600Nlb))), TuplesKt.to(704, C0NJ0.LIZ(C416801cx.class, new WindowDataMapper$headerTransformers$4(c607600Nlb))), TuplesKt.to(705, C0NJ0.LIZ(C01P2.class, new WindowDataMapper$headerTransformers$5(c607600Nlb))), TuplesKt.to(998, C0NJ0.LIZ(C01P2.class, new WindowDataMapper$headerTransformers$6(c607600Nlb))), TuplesKt.to(999, C0NJ0.LIZ(Object.class, new WindowDataMapper$headerTransformers$7(c607600Nlb))));
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        WindowDynamicHolderFactory.LIZ.getClass();
        List list = (List) WindowDynamicHolderFactory.LIZIZ.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), C0NJ0.LIZ(C611570Ns0.class, new WindowDataMapper$dynamicTransformers$1$1$1(C607580NlZ.LIZ)));
        }
        concurrentHashMap.putAll(linkedHashMap);
        ConcurrentHashMap<Integer, C595980NIz> concurrentHashMap2 = new ConcurrentHashMap<>();
        concurrentHashMap2.putAll(LIZ);
        concurrentHashMap2.putAll(LIZIZ);
        concurrentHashMap2.putAll(LIZJ);
        concurrentHashMap2.putAll(LIZLLL);
        concurrentHashMap2.putAll(LJ);
        concurrentHashMap2.putAll(LJFF);
        concurrentHashMap2.putAll(concurrentHashMap);
        LJI = concurrentHashMap2;
        C607550NlW c607550NlW = C607550NlW.LIZ;
        LJII = MapsKt__MapsKt.mapOf(TuplesKt.to(503, new Pair(C607680Nlj.class, new WindowDataMapper$multiTransformers$1(c607550NlW))), TuplesKt.to(306, new Pair(C607020Nkf.class, new WindowDataMapper$multiTransformers$2(c607550NlW))));
    }

    public static ECHybridListVO LIZIZ(WindowHybridTabDataListResponseDTO dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        if (dto.getFeed() == null) {
            return new ECHybridListVO();
        }
        ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
        ECHybridListDTO feed = dto.getFeed();
        companion.getClass();
        return ECHybridListDTO.Companion.LIZLLL(feed, false, null);
    }

    public static C0NPE LJFF(C606960NkZ item) {
        C595980NIz c595980NIz;
        C0NPE c0npeInvoke;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LJII() || (c595980NIz = LJI.get(item.LIZJ())) == null) {
            return null;
        }
        Class<?> cls = c595980NIz.LIZ;
        Function1<Object, C0NPE> function1 = c595980NIz.LIZIZ;
        Object objLIZIZ = item.LIZIZ(cls);
        if (objLIZIZ == null || (c0npeInvoke = function1.invoke(objLIZIZ)) == null) {
            return null;
        }
        LIZLLL(item, c0npeInvoke);
        return c0npeInvoke;
    }

    public static List LIZJ(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C606960NkZ c606960NkZ = (C606960NkZ) it.next();
                Integer numLIZJ = c606960NkZ.LIZJ();
                if (numLIZJ != null) {
                    int iIntValue = numLIZJ.intValue();
                    if (C597090NNg.LIZ(iIntValue)) {
                        C0NJY c0njyLJ = LJ(c606960NkZ, iIntValue);
                        if (c0njyLJ != null) {
                            arrayList.add(c0njyLJ);
                        }
                    } else {
                        C0NPE c0npeLJFF = LJFF(c606960NkZ);
                        if (c0npeLJFF != null) {
                            arrayList.add(c0npeLJFF);
                        } else {
                            arrayList.addAll(LJI(c606960NkZ));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static List LJI(C606960NkZ item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LJII()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Pair<Class<?>, Function1<Object, List<C0NPE>>> pair = LJII.get(item.LIZJ());
        if (pair == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Class<?> first = pair.getFirst();
        Function1<Object, List<C0NPE>> second = pair.getSecond();
        Object objLIZIZ = item.LIZIZ(first);
        if (objLIZIZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return second.invoke(objLIZIZ);
    }

    public static C0NJY LJ(C606960NkZ item, int i) {
        C0NJY c0njyLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        C0NJX c0njx = (C0NJX) item.LIZIZ(C0NJX.class);
        if (c0njx == null || !c0njx.LJ() || (c0njyLIZ = C0NJW.LIZ(c0njx, i)) == null) {
            return null;
        }
        LIZLLL(item, c0njyLIZ);
        return c0njyLIZ;
    }

    public static List LIZ(List sections, Function1 function1) {
        C606960NkZ c606960NkZ;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(sections, "sections");
        ArrayList arrayList = new ArrayList();
        Iterator it = sections.iterator();
        while (it.hasNext()) {
            C0NP9 c0np9 = (C0NP9) it.next();
            List<C606960NkZ> listLIZ = c0np9.LIZ();
            if (listLIZ != null && (c606960NkZ = (C606960NkZ) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null && (numLIZJ = c606960NkZ.LIZJ()) != null) {
                int iIntValue = numLIZJ.intValue();
                if (function1 == null || ((Boolean) function1.invoke(c0np9)).booleanValue()) {
                    if (C597090NNg.LIZ(iIntValue)) {
                        C0NJY c0njyLJ = LJ(c606960NkZ, iIntValue);
                        if (c0njyLJ != null) {
                            c0njyLJ.h = c0np9.LIZIZ();
                            arrayList.add(c0njyLJ);
                        }
                    } else {
                        C0NPE c0npeLJFF = LJFF(c606960NkZ);
                        if (c0npeLJFF != null) {
                            c0npeLJFF.h = c0np9.LIZIZ();
                            arrayList.add(c0npeLJFF);
                        } else {
                            arrayList.addAll(LJI(c606960NkZ));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static void LIZLLL(C606960NkZ dtoItem, C0NPE vo) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(dtoItem, "dtoItem");
        Intrinsics.checkNotNullParameter(vo, "vo");
        Integer numLIZ = dtoItem.LIZ();
        if (numLIZ == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(numLIZ.intValue() + 1);
        }
        vo.c = numValueOf;
        vo.d = dtoItem.LJI();
        vo.e = dtoItem.LJFF();
        Map<String, String> mapLJ = dtoItem.LJ();
        if (!mapLJ.isEmpty()) {
            vo.g.LIZLLL(C597380NOj.LIZ, mapLJ);
        }
        vo.LIZJ();
    }
}
