package com.ss.android.ugc.aweme.homepage.tab.data;

import X.C1BNJ;
import X.C1BNU;
import X.C1BNV;
import X.C1BOR;
import X.C1BOV;
import X.C1BOY;
import X.C1BOZ;
import X.C2208231BNy;
import X.C2208251BOa;
import X.C806920VeJ;
import X.InterfaceC2208311BOg;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public final class HomeTabDataSourceDefault implements InterfaceC2208311BOg {
    public static final HomeTabDataSourceDefault LIZ = new HomeTabDataSourceDefault();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(330));
    public static List<C2208231BNy> LIZJ;
    public static Map<String, C2208231BNy> LIZLLL;
    public static List<String> LJ;
    public static List<C1BOZ> LJFF;
    public static List<C1BNJ> LJI;
    public static Map<String, C1BNJ> LJII;
    public static List<String> LJIIIIZZ;
    public static List<C1BOY> LJIIIZ;

    @Override // X.InterfaceC2208311BOg
    public final /* synthetic */ void LJIIIIZZ() {
    }

    @Override // X.InterfaceC2208311BOg
    public final List<String> LJIILIIL() {
        return null;
    }

    @Override // X.InterfaceC2208311BOg
    public final /* synthetic */ int getSourceType() {
        return 0;
    }

    public static C1BOV LJIILLIIL() {
        return (C1BOV) LIZIZ.getValue();
    }

    @Override // X.InterfaceC2208311BOg
    public final String LIZIZ() {
        LJIILLIIL().LIZIZ();
        return null;
    }

    @Override // X.InterfaceC2208311BOg
    public final List<C1BNJ> LJ() {
        List<C1BNJ> list = LJI;
        if (list != null) {
            return list;
        }
        return LJIILJJIL();
    }

    @Override // X.InterfaceC2208311BOg
    public final List<C2208231BNy> LJFF() {
        List<C2208231BNy> list = LIZJ;
        if (list != null) {
            return list;
        }
        return LJIILL();
    }

    @Override // X.InterfaceC2208311BOg
    public final String LJI() {
        LJIILLIIL().LJI();
        return null;
    }

    @Override // X.InterfaceC2208311BOg
    public final synchronized void refresh() {
        LIZJ = null;
        LJ = null;
        LJFF = null;
        LIZLLL = null;
        LJI = null;
        LJIIIIZZ = null;
        LJIIIZ = null;
        LJII = null;
        LJFF();
    }

    @Override // X.InterfaceC2208311BOg
    public final List<String> LIZJ() {
        boolean z;
        List<String> list = LJIIIIZZ;
        if (list != null) {
            return list;
        }
        synchronized (this) {
            List<String> list2 = LJIIIIZZ;
            if (list2 != null) {
                return list2;
            }
            List<C1BNJ> listLJ = LJ();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJ) {
                String strLIZLLL = ((C1BNJ) obj).LIZLLL();
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZLLL2 = ((C1BNJ) it.next()).LIZLLL();
                Intrinsics.checkNotNull(strLIZLLL2);
                arrayList2.add(strLIZLLL2);
            }
            LJIIIIZZ = arrayList2;
            return arrayList2;
        }
    }

    @Override // X.InterfaceC2208311BOg
    public final List<String> LIZLLL() {
        boolean z;
        List<String> list = LJ;
        if (list != null) {
            return list;
        }
        synchronized (this) {
            List<String> list2 = LJ;
            if (list2 != null) {
                return list2;
            }
            List<C2208231BNy> listLJFF = LJFF();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJFF) {
                C2208231BNy c2208231BNy = (C2208231BNy) obj;
                boolean z2 = false;
                if (c2208231BNy.LJIILL()) {
                    String strLIZLLL = c2208231BNy.LIZLLL();
                    if (strLIZLLL != null && strLIZLLL.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        z2 = true;
                    }
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZLLL2 = ((C2208231BNy) it.next()).LIZLLL();
                Intrinsics.checkNotNull(strLIZLLL2);
                arrayList2.add(strLIZLLL2);
            }
            LJ = arrayList2;
            return arrayList2;
        }
    }

    @Override // X.InterfaceC2208311BOg
    public final List<C1BOZ> LJIIJ() {
        boolean z;
        List<C1BOZ> list = LJFF;
        if (list != null) {
            return list;
        }
        synchronized (this) {
            List<C1BOZ> list2 = LJFF;
            if (list2 != null) {
                return list2;
            }
            List<C2208231BNy> listLJFF = LJFF();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJFF) {
                C2208231BNy c2208231BNy = (C2208231BNy) obj;
                boolean z2 = false;
                if (c2208231BNy.LJIILL()) {
                    String strLIZLLL = c2208231BNy.LIZLLL();
                    if (strLIZLLL == null || strLIZLLL.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = true;
                    }
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZLLL2 = ((C2208231BNy) it.next()).LIZLLL();
                Intrinsics.checkNotNull(strLIZLLL2);
                arrayList2.add(new C1BOZ(strLIZLLL2, Boolean.TRUE, null));
            }
            LJFF = arrayList2;
            return arrayList2;
        }
    }

    public final synchronized List<C1BNJ> LJIILJJIL() {
        List<C1BNJ> list = LJI;
        if (list != null) {
            return list;
        }
        List<C1BNJ> listLJ = LJIILLIIL().LJ();
        LJI = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJ);
        List<C1BNJ> listLJ2 = LIZ.LJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ2, 10)), 16));
        for (Object obj : listLJ2) {
            String strLIZLLL = ((C1BNJ) obj).LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL);
            linkedHashMap.put(strLIZLLL, obj);
        }
        LJII = linkedHashMap;
        return listLJ;
    }

    public final synchronized List<C2208231BNy> LJIILL() {
        List<C2208231BNy> list = LIZJ;
        if (list != null) {
            return list;
        }
        List<C2208231BNy> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LJIILLIIL().LJFF());
        C1BOR.LIZ(mutableList);
        LIZJ = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList);
        List<C2208231BNy> listLJFF = LIZ.LJFF();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10)), 16));
        for (Object obj : listLJFF) {
            String strLIZLLL = ((C2208231BNy) obj).LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL);
            linkedHashMap.put(strLIZLLL, obj);
        }
        LIZLLL = linkedHashMap;
        return mutableList;
    }

    @Override // X.InterfaceC2208311BOg
    public final List<C1BOY> LJIIIZ() {
        List<C2208231BNy> listLIZ;
        boolean z;
        C1BNV c1bnvLIZJ;
        List<C2208231BNy> listLIZ2;
        C1BNV c1bnvLIZJ2;
        List<C1BOY> list = LJIIIZ;
        if (list != null) {
            return list;
        }
        synchronized (this) {
            List<C1BOY> list2 = LJIIIZ;
            if (list2 != null) {
                return list2;
            }
            List<C1BNJ> listLJ = LJ();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listLJ.iterator();
            while (true) {
                boolean z2 = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String strLIZLLL = ((C1BNJ) next).LIZLLL();
                if (strLIZLLL == null || strLIZLLL.length() == 0) {
                    z2 = true;
                }
                if (!z2) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C1BNJ c1bnj = (C1BNJ) it2.next();
                String strLIZLLL2 = c1bnj.LIZLLL();
                Intrinsics.checkNotNull(strLIZLLL2);
                C1BOY c1boy = new C1BOY(strLIZLLL2, Boolean.TRUE, null);
                if (Intrinsics.areEqual(c1bnj.LIZLLL(), "homepage_home")) {
                    List<C2208231BNy> listLJFF = LIZ.LJFF();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                    for (C2208231BNy c2208231BNy : listLJFF) {
                        String strLIZLLL3 = c2208231BNy.LIZLLL();
                        if (strLIZLLL3 == null) {
                            strLIZLLL3 = "";
                        }
                        C1BOZ c1boz = new C1BOZ(strLIZLLL3, Boolean.valueOf(c2208231BNy.LIZ), null);
                        C1BNU c1bnuLJIILIIL = c2208231BNy.LJIILIIL();
                        ArrayList arrayList4 = null;
                        if (c1bnuLJIILIIL != null && (c1bnvLIZJ2 = c1bnuLJIILIIL.LIZJ()) != null) {
                            listLIZ = c1bnvLIZJ2.LIZ();
                        } else {
                            listLIZ = null;
                        }
                        if (listLIZ != null && !listLIZ.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            C1BNU c1bnuLJIILIIL2 = c2208231BNy.LJIILIIL();
                            if (c1bnuLJIILIIL2 != null && (c1bnvLIZJ = c1bnuLJIILIIL2.LIZJ()) != null && (listLIZ2 = c1bnvLIZJ.LIZ()) != null) {
                                arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
                                for (C2208231BNy c2208231BNy2 : listLIZ2) {
                                    String strLIZLLL4 = c2208231BNy2.LIZLLL();
                                    if (strLIZLLL4 == null) {
                                        strLIZLLL4 = "";
                                    }
                                    arrayList4.add(new C2208251BOa(strLIZLLL4, Boolean.valueOf(c2208231BNy2.LIZ)));
                                }
                            }
                            c1boz.LIZJ(arrayList4);
                        }
                        arrayList3.add(c1boz);
                    }
                    c1boy.LIZLLL(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
                }
                arrayList2.add(c1boy);
            }
            C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildEditedTopTabs: ");
            sb.append(arrayList2);
            c806920VeJ.LIZLLL("HomeTabDataSourceDefault", StringBuilderCache.release(sb));
            LJIIIZ = arrayList2;
            return arrayList2;
        }
    }

    @Override // X.InterfaceC2208311BOg
    public final String LIZ(String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        return LJIILLIIL().LIZ(parentTabId);
    }

    @Override // X.InterfaceC2208311BOg
    public final C2208231BNy LJIIJJI(String str) {
        if (LIZLLL == null) {
            LJIILL();
        }
        Map<String, C2208231BNy> map = LIZLLL;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // X.InterfaceC2208311BOg
    public final C1BNJ LJIIL(String str) {
        if (LJII == null) {
            LJIILJJIL();
        }
        Map<String, C1BNJ> map = LJII;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // X.InterfaceC2208311BOg
    public final String LJII(String parentTabId, boolean z) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        return LJIILLIIL().LIZJ(parentTabId);
    }
}
