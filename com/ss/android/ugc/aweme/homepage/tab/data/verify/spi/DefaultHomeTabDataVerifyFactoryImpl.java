package com.ss.android.ugc.aweme.homepage.tab.data.verify.spi;

import X.C1BON;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.experiment.HomeDataVerifyRecommendSortListExp;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.ui.maintabconfig.DragType;
import com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DefaultHomeTabDataVerifyFactoryImpl implements IHomeTabDataVerifyFactory {
    public static volatile DefaultHomeTabDataVerifyFactoryImpl LIZ;

    public static DefaultHomeTabDataVerifyFactoryImpl LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultHomeTabDataVerifyFactoryImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultHomeTabDataVerifyFactoryImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.IHomeTabDataVerifyFactory
    public final List<C1BON> LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C1BON[]{new C1BON() { // from class: X.1BOL
            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZIZ(C1BOO data) {
                Object next;
                String strLIZLLL;
                List<C2208231BNy> listLJFF;
                Intrinsics.checkNotNullParameter(data, "data");
                List<C1BNJ> listLJFF2 = data.LJFF();
                if (listLJFF2 != null) {
                    Iterator<T> it = listLJFF2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1BNJ c1bnj = (C1BNJ) next;
                    if (c1bnj != null) {
                        C1BOD c1bodLJIILIIL = c1bnj.LJIILIIL();
                        if (c1bodLJIILIIL != null && (strLIZLLL = c1bodLJIILIIL.LIZLLL()) != null && strLIZLLL.length() != 0) {
                            C1BOD c1bodLJIILIIL2 = c1bnj.LJIILIIL();
                            if (c1bodLJIILIIL2 != null && (listLJFF = c1bodLJIILIIL2.LJFF()) != null) {
                                Iterator<T> it2 = listLJFF.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    Object next2 = it2.next();
                                    C2208231BNy c2208231BNy = (C2208231BNy) next2;
                                    if (Intrinsics.areEqual(c2208231BNy.LIZLLL(), strLIZLLL) && c2208231BNy.LJIILL()) {
                                        if (next2 != null) {
                                            return HomeTabDataVerifyResult.SUCCESS;
                                        }
                                    }
                                }
                            }
                            return HomeTabDataVerifyResult.NO_HOME_CONTAINS_MAIN_TAB;
                        }
                        return HomeTabDataVerifyResult.NO_HOME_MAIN_TAB;
                    }
                }
                C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "no homepage_home.");
                return HomeTabDataVerifyResult.NO_HOME_TAB;
            }

            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZ(C1BOO data, boolean z) {
                Intrinsics.checkNotNullParameter(data, "data");
                return LIZIZ(data);
            }
        }, new C1BON() { // from class: X.1BOI
            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZIZ(C1BOO data) {
                List<C394101Yi> listLJI;
                C1BOD c1bodLJIILIIL;
                List<C2208231BNy> listLJFF;
                Intrinsics.checkNotNullParameter(data, "data");
                if (((Boolean) HomeDataVerifyRecommendSortListExp.LIZIZ.getValue()).booleanValue()) {
                    return HomeTabDataVerifyResult.SUCCESS;
                }
                C1918630zv0 c1918630zv0LIZLLL = data.LIZLLL();
                if (c1918630zv0LIZLLL != null && (listLJI = c1918630zv0LIZLLL.LJI()) != null) {
                    if (listLJI.isEmpty()) {
                        return HomeTabDataVerifyResult.SUCCESS;
                    }
                    if (data.LJFF() == null) {
                        return HomeTabDataVerifyResult.TAB_LIST_EMPTY;
                    }
                    List<C1BNJ> listLJFF2 = data.LJFF();
                    Object obj = null;
                    if (listLJFF2 != null) {
                        Iterator<T> it = listLJFF2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                                obj = next;
                                break;
                            }
                        }
                        C1BNJ c1bnj = (C1BNJ) obj;
                        if (c1bnj != null && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null && (listLJFF = c1bodLJIILIIL.LJFF()) != null) {
                            if (listLJFF.size() != listLJI.size()) {
                                return HomeTabDataVerifyResult.RECOMMEND_SORT_LIST_SIZE_ERROR;
                            }
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                            int i = 0;
                            for (C2208231BNy c2208231BNy : listLJFF) {
                                if (c2208231BNy != null) {
                                    C394101Yi c394101Yi = listLJI.get(i);
                                    C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("tabId: ");
                                    sb.append(c2208231BNy.LIZLLL());
                                    sb.append(", recommendTabId: ");
                                    sb.append(c394101Yi.LIZ());
                                    String strRelease = StringBuilderCache.release(sb);
                                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                                        c806920VeJ.getClass();
                                        PLog.LJFF("RecommendTabSortListVerify", strRelease);
                                    }
                                    String strLIZ = c394101Yi.LIZ();
                                    String str = "";
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    if (strLIZ.length() == 0) {
                                        return HomeTabDataVerifyResult.RECOMMEND_SORT_LIST_TAB_ID_EMPTY_ERROR;
                                    }
                                    if (linkedHashSet2.contains(strLIZ)) {
                                        return HomeTabDataVerifyResult.RECOMMEND_SORT_LIST_TAB_ID_REPEAT_ERROR;
                                    }
                                    String strLIZLLL = c2208231BNy.LIZLLL();
                                    if (strLIZLLL != null) {
                                        str = strLIZLLL;
                                    }
                                    linkedHashSet.add(str);
                                    linkedHashSet2.add(strLIZ);
                                    i++;
                                }
                            }
                            linkedHashSet.retainAll(linkedHashSet2);
                            if (linkedHashSet.size() == listLJFF.size() && linkedHashSet.size() == listLJI.size()) {
                                return HomeTabDataVerifyResult.SUCCESS;
                            }
                            return HomeTabDataVerifyResult.RECOMMEND_SORT_LIST_TAB_ID_ERROR;
                        }
                    }
                    return HomeTabDataVerifyResult.TAB_LIST_EMPTY;
                }
                return HomeTabDataVerifyResult.SUCCESS;
            }

            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZ(C1BOO data, boolean z) {
                Intrinsics.checkNotNullParameter(data, "data");
                return LIZIZ(data);
            }
        }});
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.IHomeTabDataVerifyFactory
    public final List<C1BON> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C1BON[]{new C1BON() { // from class: X.1BOG
            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZIZ(C1BOO data) {
                boolean z;
                Object next;
                List<C2208231BNy> listLJFF;
                Object next2;
                Intrinsics.checkNotNullParameter(data, "data");
                C1BOE.LIZIZ.getDefaultConfig().LIZ();
                List<C1BNJ> listLJFF2 = data.LJFF();
                if (listLJFF2 != null && !listLJFF2.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    List<C1BNJ> listLJFF3 = data.LJFF();
                    Intrinsics.checkNotNull(listLJFF3);
                    if (listLJFF3.size() >= 5) {
                        List<C1BNJ> listLJFF4 = data.LJFF();
                        Intrinsics.checkNotNull(listLJFF4);
                        Iterator<C1BNJ> it = listLJFF4.iterator();
                        while (it.hasNext()) {
                            if (it.next() == null) {
                                C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "remove empty bottom tab.");
                                it.remove();
                            }
                        }
                        List<C1BNJ> listLJFF5 = data.LJFF();
                        Object obj = null;
                        if (listLJFF5 != null) {
                            Iterator<T> it2 = listLJFF5.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C1BNJ c1bnj = (C1BNJ) next;
                            if (c1bnj != null) {
                                C1BOD c1bodLJIILIIL = c1bnj.LJIILIIL();
                                if (c1bodLJIILIIL != null && (listLJFF = c1bodLJIILIIL.LJFF()) != null) {
                                    String strLIZIZ = C1BOC.LIZIZ(c1bnj, true);
                                    Iterator<T> it3 = listLJFF.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            next2 = it3.next();
                                            if (Intrinsics.areEqual(((C1BNK) next2).LIZLLL(), strLIZIZ)) {
                                                break;
                                            }
                                        } else {
                                            next2 = null;
                                            break;
                                        }
                                    }
                                    C2208231BNy c2208231BNy = (C2208231BNy) next2;
                                    if (c2208231BNy == null) {
                                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "no main_tab.");
                                        return HomeTabDataVerifyResult.NO_HOME_MAIN_TAB;
                                    }
                                    if (!c2208231BNy.LJIILL()) {
                                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "main_tab unshow.");
                                        return HomeTabDataVerifyResult.MAIN_TAB_NOT_SHOW;
                                    }
                                    Iterator<T> it4 = listLJFF.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        Object next3 = it4.next();
                                        if (((C2208231BNy) next3).LJIIL() == DragType.FIXED) {
                                            obj = next3;
                                            break;
                                        }
                                    }
                                    C2208231BNy c2208231BNy2 = (C2208231BNy) obj;
                                    if (c2208231BNy2 == null) {
                                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "no fixed_tab.");
                                        return HomeTabDataVerifyResult.NO_FIXED_TAB;
                                    }
                                    if (c2208231BNy2.LJIIL() != DragType.FIXED) {
                                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "fixed_tab movable.");
                                        return HomeTabDataVerifyResult.NO_FIXED_TAB_MOVABLE;
                                    }
                                    if (!c2208231BNy2.LJIILL()) {
                                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "fixed_tab unshow.");
                                        return HomeTabDataVerifyResult.FIXED_TAB_NOT_SHOW;
                                    }
                                    Iterator<C2208231BNy> it5 = listLJFF.iterator();
                                    while (it5.hasNext()) {
                                        if (it5.next() == null) {
                                            C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "remove empty top tab.");
                                            it5.remove();
                                        }
                                    }
                                    return HomeTabDataVerifyResult.SUCCESS;
                                }
                                return HomeTabDataVerifyResult.TAB_LIST_EMPTY;
                            }
                        }
                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "no homepage_home.");
                        return HomeTabDataVerifyResult.NO_HOME_TAB;
                    }
                }
                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bottom list size < ");
                sb.append(5);
                sb.append('.');
                c806920VeJ.LIZ("HomeTabDataValidHandler", StringBuilderCache.release(sb));
                return HomeTabDataVerifyResult.BOTTOM_TAB_SIZE_INVALID;
            }

            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZ(C1BOO data, boolean z) {
                Intrinsics.checkNotNullParameter(data, "data");
                return LIZIZ(data);
            }
        }, new C1BON() { // from class: X.1BOM
            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZIZ(C1BOO data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return HomeTabDataVerifyResult.SUCCESS;
            }

            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZ(C1BOO data, boolean z) {
                Object next;
                List<C2208231BNy> listLJFF;
                String strLIZLLL;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LJFF() == null) {
                    return HomeTabDataVerifyResult.TAB_LIST_EMPTY;
                }
                List<C1BNJ> listLJFF2 = data.LJFF();
                if (listLJFF2 != null) {
                    Iterator<T> it = listLJFF2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1BNJ c1bnj = (C1BNJ) next;
                    if (c1bnj != null) {
                        C1BOD c1bodLJIILIIL = c1bnj.LJIILIIL();
                        if (c1bodLJIILIIL != null && c1bodLJIILIIL.LJFF() != null) {
                            C1BOD c1bodLJIILIIL2 = c1bnj.LJIILIIL();
                            if (c1bodLJIILIIL2 != null && (listLJFF = c1bodLJIILIIL2.LJFF()) != null && (r3 = listLJFF.iterator()) != null) {
                                for (C2208231BNy c2208231BNy : listLJFF) {
                                    if (c2208231BNy != null) {
                                        strLIZLLL = c2208231BNy.LIZLLL();
                                    } else {
                                        strLIZLLL = null;
                                    }
                                    if (Intrinsics.areEqual(strLIZLLL, "homepage_xtab")) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("invalid top tab type: ");
                                        sb.append(c2208231BNy.LJFF());
                                        sb.append(", id: ");
                                        sb.append(c2208231BNy.LIZLLL());
                                        String strRelease = StringBuilderCache.release(sb);
                                        HomeTabDataVerifyResult homeTabDataVerifyResult = HomeTabDataVerifyResult.INVALID_TOP_TAB;
                                        homeTabDataVerifyResult.setMessage(strRelease);
                                        return homeTabDataVerifyResult;
                                    }
                                }
                            }
                            return HomeTabDataVerifyResult.SUCCESS;
                        }
                        return HomeTabDataVerifyResult.TAB_LIST_EMPTY;
                    }
                }
                return HomeTabDataVerifyResult.TOP_TAB_EMPTY;
            }
        }, new C1BON() { // from class: X.1BOH
            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZIZ(C1BOO data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return HomeTabDataVerifyResult.SUCCESS;
            }

            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZ(C1BOO data, boolean z) {
                Object next;
                boolean z2;
                C1BNV c1bnvLIZJ;
                List<C2208231BNy> listLIZ;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LJFF() == null) {
                    return HomeTabDataVerifyResult.TAB_LIST_EMPTY;
                }
                List<C1BNJ> listLJFF = data.LJFF();
                Intrinsics.checkNotNull(listLJFF);
                for (C1BNJ c1bnj : listLJFF) {
                    if (c1bnj == null) {
                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "empty bottom tab");
                        HomeTabDataVerifyResult homeTabDataVerifyResult = HomeTabDataVerifyResult.EMPTY_ITEM;
                        homeTabDataVerifyResult.setMessage("empty bottom tab");
                        return homeTabDataVerifyResult;
                    }
                    if (c1bnj.LIZLLL() == null) {
                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "empty bottom tab id");
                        HomeTabDataVerifyResult homeTabDataVerifyResult2 = HomeTabDataVerifyResult.EMPTY_TAB_ID;
                        homeTabDataVerifyResult2.setMessage("empty bottom tab id");
                        return homeTabDataVerifyResult2;
                    }
                    String strLJ = c1bnj.LJ();
                    if (strLJ != null && strLJ.length() != 0) {
                        String strLIZ = c1bnj.LIZ();
                        if (strLIZ != null && strLIZ.length() != 0) {
                            if (C8385039g.LIZ(c1bnj.LJFF()) == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("invalid bottom tab ");
                                sb.append(c1bnj.LIZLLL());
                                String strRelease = StringBuilderCache.release(sb);
                                C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", strRelease);
                                HomeTabDataVerifyResult homeTabDataVerifyResult3 = HomeTabDataVerifyResult.INVALID_BOTTOM_TAB;
                                homeTabDataVerifyResult3.setMessage(strRelease);
                                return homeTabDataVerifyResult3;
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("empty enter_from ");
                            sb2.append(c1bnj.LIZLLL());
                            String strRelease2 = StringBuilderCache.release(sb2);
                            C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", strRelease2);
                            HomeTabDataVerifyResult homeTabDataVerifyResult4 = HomeTabDataVerifyResult.EMPTY_ENTER_FROM;
                            homeTabDataVerifyResult4.setMessage(strRelease2);
                            return homeTabDataVerifyResult4;
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("empty tab title ");
                        sb3.append(c1bnj.LIZLLL());
                        String strRelease3 = StringBuilderCache.release(sb3);
                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", strRelease3);
                        HomeTabDataVerifyResult homeTabDataVerifyResult5 = HomeTabDataVerifyResult.EMPTY_TAB_TITLE;
                        homeTabDataVerifyResult5.setMessage(strRelease3);
                        return homeTabDataVerifyResult5;
                    }
                }
                List<C1BNJ> listLJFF2 = data.LJFF();
                if (listLJFF2 != null) {
                    Iterator<T> it = listLJFF2.iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home"));
                    C1BNJ c1bnj2 = (C1BNJ) next;
                    if (c1bnj2 != null) {
                        C1BOD c1bodLJIILIIL = c1bnj2.LJIILIIL();
                        if (c1bodLJIILIIL != null && c1bodLJIILIIL.LJFF() != null) {
                            C1BOD c1bodLJIILIIL2 = c1bnj2.LJIILIIL();
                            Intrinsics.checkNotNull(c1bodLJIILIIL2);
                            List<C2208231BNy> listLJFF3 = c1bodLJIILIIL2.LJFF();
                            Intrinsics.checkNotNull(listLJFF3);
                            Iterator<C2208231BNy> it2 = listLJFF3.iterator();
                            while (it2.hasNext()) {
                                C2208231BNy next2 = it2.next();
                                if (next2 == null) {
                                    C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "empty top tab");
                                    HomeTabDataVerifyResult homeTabDataVerifyResult6 = HomeTabDataVerifyResult.EMPTY_ITEM;
                                    homeTabDataVerifyResult6.setMessage("empty top tab");
                                    return homeTabDataVerifyResult6;
                                }
                                if (next2.LIZLLL() == null) {
                                    C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "empty top tab id");
                                    HomeTabDataVerifyResult homeTabDataVerifyResult7 = HomeTabDataVerifyResult.EMPTY_TAB_ID;
                                    homeTabDataVerifyResult7.setMessage("empty top tab id");
                                    return homeTabDataVerifyResult7;
                                }
                                String strLJ2 = next2.LJ();
                                if (strLJ2 != null && strLJ2.length() != 0) {
                                    String strLIZ2 = next2.LIZ();
                                    if (strLIZ2 != null && strLIZ2.length() != 0) {
                                        if (C8385039g.LIZIZ(next2.LJFF()) != null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (!z2) {
                                            C2208691BPs c2208691BPs = C2208691BPs.LIZ;
                                            String strLIZLLL = next2.LIZLLL();
                                            c2208691BPs.getClass();
                                            if (!C2208691BPs.LIZIZ.containsKey(strLIZLLL)) {
                                                if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                                                    return HomeTabDataVerifyResult.SUCCESS;
                                                }
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("invalid top tab type: ");
                                                sb4.append(next2.LJFF());
                                                sb4.append(", id: ");
                                                sb4.append(next2.LIZLLL());
                                                String strRelease4 = StringBuilderCache.release(sb4);
                                                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                                                c806920VeJ.LIZ("HomeTabDataValidHandler", strRelease4);
                                                if (z) {
                                                    StringBuilder sb5 = StringBuilderCache.get();
                                                    sb5.append("removeUnSupportedTab is true, remove invalid tab: ");
                                                    sb5.append(next2.LIZLLL());
                                                    c806920VeJ.LIZ("HomeTabDataValidHandler", StringBuilderCache.release(sb5));
                                                    it2.remove();
                                                } else {
                                                    HomeTabDataVerifyResult homeTabDataVerifyResult8 = HomeTabDataVerifyResult.INVALID_TOP_TAB;
                                                    homeTabDataVerifyResult8.setMessage(strRelease4);
                                                    return homeTabDataVerifyResult8;
                                                }
                                            }
                                        }
                                        C1BNU c1bnuLJIILIIL = next2.LJIILIIL();
                                        if (c1bnuLJIILIIL != null && (c1bnvLIZJ = c1bnuLJIILIIL.LIZJ()) != null && (listLIZ = c1bnvLIZJ.LIZ()) != null) {
                                            if (!listLIZ.isEmpty()) {
                                                Iterator<C2208231BNy> it3 = listLIZ.iterator();
                                                while (it3.hasNext()) {
                                                    C2208231BNy next3 = it3.next();
                                                    if (next3 == null) {
                                                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "empty sub tab");
                                                        HomeTabDataVerifyResult homeTabDataVerifyResult9 = HomeTabDataVerifyResult.EMPTY_ITEM;
                                                        homeTabDataVerifyResult9.setMessage("empty sub tab");
                                                        return homeTabDataVerifyResult9;
                                                    }
                                                    if (next3.LIZLLL() == null) {
                                                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", "empty sub tab id");
                                                        HomeTabDataVerifyResult homeTabDataVerifyResult10 = HomeTabDataVerifyResult.EMPTY_TAB_ID;
                                                        homeTabDataVerifyResult10.setMessage("empty sub tab id");
                                                        return homeTabDataVerifyResult10;
                                                    }
                                                    if (C8385039g.LIZIZ(next3.LJFF()) == null) {
                                                        C2208691BPs c2208691BPs2 = C2208691BPs.LIZ;
                                                        String strLIZLLL2 = next3.LIZLLL();
                                                        c2208691BPs2.getClass();
                                                        if (C2208691BPs.LIZIZ.containsKey(strLIZLLL2)) {
                                                            continue;
                                                        } else {
                                                            if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                                                                return HomeTabDataVerifyResult.SUCCESS;
                                                            }
                                                            StringBuilder sb6 = StringBuilderCache.get();
                                                            sb6.append("invalid sub tab type: ");
                                                            sb6.append(next3.LJFF());
                                                            sb6.append(", id: ");
                                                            sb6.append(next3.LIZLLL());
                                                            String strRelease5 = StringBuilderCache.release(sb6);
                                                            C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                                                            c806920VeJ2.LIZ("HomeTabDataValidHandler", strRelease5);
                                                            if (z) {
                                                                StringBuilder sb7 = StringBuilderCache.get();
                                                                sb7.append("removeUnSupportedTab is true, remove invalid subtab: ");
                                                                sb7.append(next3.LIZLLL());
                                                                c806920VeJ2.LIZ("HomeTabDataValidHandler", StringBuilderCache.release(sb7));
                                                                it3.remove();
                                                            } else {
                                                                HomeTabDataVerifyResult homeTabDataVerifyResult11 = HomeTabDataVerifyResult.INVALID_TOP_TAB;
                                                                homeTabDataVerifyResult11.setMessage(strRelease5);
                                                                return homeTabDataVerifyResult11;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                StringBuilder sb8 = StringBuilderCache.get();
                                                sb8.append(next2.LIZLLL());
                                                sb8.append(" sub tab empty.");
                                                String strRelease6 = StringBuilderCache.release(sb8);
                                                C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", strRelease6);
                                                HomeTabDataVerifyResult homeTabDataVerifyResult12 = HomeTabDataVerifyResult.SUB_TAB_LIST_EMPTY;
                                                homeTabDataVerifyResult12.setMessage(strRelease6);
                                                return homeTabDataVerifyResult12;
                                            }
                                        } else if (Intrinsics.areEqual(next2.LJFF(), "xtab_container")) {
                                            StringBuilder sb82 = StringBuilderCache.get();
                                            sb82.append(next2.LIZLLL());
                                            sb82.append(" sub tab empty.");
                                            String strRelease62 = StringBuilderCache.release(sb82);
                                            C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", strRelease62);
                                            HomeTabDataVerifyResult homeTabDataVerifyResult122 = HomeTabDataVerifyResult.SUB_TAB_LIST_EMPTY;
                                            homeTabDataVerifyResult122.setMessage(strRelease62);
                                            return homeTabDataVerifyResult122;
                                        }
                                    } else {
                                        StringBuilder sb9 = StringBuilderCache.get();
                                        sb9.append("empty enter_from ");
                                        sb9.append(next2.LIZLLL());
                                        String strRelease7 = StringBuilderCache.release(sb9);
                                        C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", strRelease7);
                                        HomeTabDataVerifyResult homeTabDataVerifyResult13 = HomeTabDataVerifyResult.EMPTY_ENTER_FROM;
                                        homeTabDataVerifyResult13.setMessage(strRelease7);
                                        return homeTabDataVerifyResult13;
                                    }
                                } else {
                                    StringBuilder sb10 = StringBuilderCache.get();
                                    sb10.append("empty tab title ");
                                    sb10.append(next2.LIZLLL());
                                    String strRelease8 = StringBuilderCache.release(sb10);
                                    C806920VeJ.LIZIZ.LIZ("HomeTabDataValidHandler", strRelease8);
                                    HomeTabDataVerifyResult homeTabDataVerifyResult14 = HomeTabDataVerifyResult.EMPTY_TAB_TITLE;
                                    homeTabDataVerifyResult14.setMessage(strRelease8);
                                    return homeTabDataVerifyResult14;
                                }
                            }
                            return HomeTabDataVerifyResult.SUCCESS;
                        }
                        return HomeTabDataVerifyResult.SUCCESS;
                    }
                }
                return HomeTabDataVerifyResult.SUCCESS;
            }
        }, new C1BON() { // from class: X.1BOK
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
            /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
            /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
            @Override // X.C1BON
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult LIZIZ(X.C1BOO r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "data"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.util.List r0 = r8.LJFF()
                    if (r0 != 0) goto Le
                    com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult r0 = com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult.TAB_LIST_EMPTY
                    return r0
                Le:
                    java.util.List r1 = r8.LJFF()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    java.util.ArrayList r5 = new java.util.ArrayList
                    r4 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
                    r5.<init>(r0)
                    java.util.Iterator r1 = r1.iterator()
                L24:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L38
                    java.lang.Object r0 = r1.next()
                    X.1BNK r0 = (X.C1BNK) r0
                    java.lang.String r0 = r0.LIZLLL()
                    r5.add(r0)
                    goto L24
                L38:
                    java.util.List r0 = r8.LJFF()
                    r6 = 0
                    if (r0 == 0) goto L8e
                    java.util.Iterator r3 = r0.iterator()
                L43:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L5d
                    java.lang.Object r2 = r3.next()
                    r0 = r2
                    X.1BNK r0 = (X.C1BNK) r0
                    java.lang.String r1 = r0.LIZLLL()
                    java.lang.String r0 = "homepage_home"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L43
                    r6 = r2
                L5d:
                    X.1BNJ r6 = (X.C1BNJ) r6
                    if (r6 == 0) goto L8e
                    X.1BOD r0 = r6.LJIILIIL()
                    if (r0 == 0) goto L8e
                    java.util.List r1 = r0.LJFF()
                    if (r1 == 0) goto L8e
                    java.util.ArrayList r2 = new java.util.ArrayList
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
                    r2.<init>(r0)
                    java.util.Iterator r1 = r1.iterator()
                L7a:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L92
                    java.lang.Object r0 = r1.next()
                    X.1BNK r0 = (X.C1BNK) r0
                    java.lang.String r0 = r0.LIZLLL()
                    r2.add(r0)
                    goto L7a
                L8e:
                    java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
                L92:
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r3.<init>()
                    java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r5)
                    r3.addAll(r0)
                    java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r2)
                    r3.addAll(r0)
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r4)
                    int r1 = kotlin.collections.MapsKt.mapCapacity(r0)
                    r0 = 16
                    int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
                    java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                    r2.<init>(r0)
                    java.util.Iterator r1 = r3.iterator()
                Lbc:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto Lca
                    java.lang.Object r0 = r1.next()
                    r2.put(r0, r0)
                    goto Lbc
                Lca:
                    int r1 = r2.size()
                    int r0 = r3.size()
                    if (r1 != r0) goto Ld7
                    com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult r0 = com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult.SUCCESS
                    return r0
                Ld7:
                    X.0VeJ r2 = X.C806920VeJ.LIZIZ
                    java.lang.String r1 = "HomeTabDataValidHandler"
                    java.lang.String r0 = "has duplicate tabs."
                    r2.LIZ(r1, r0)
                    com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult r0 = com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult.HAS_DUPLICATE_TAB
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BOK.LIZIZ(X.1BOO):com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult");
            }

            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZ(C1BOO data, boolean z) {
                Intrinsics.checkNotNullParameter(data, "data");
                return LIZIZ(data);
            }
        }, new C1BON() { // from class: X.1BOB
            /* JADX WARN: Code restructure failed: missing block: B:55:0x00d1, code lost:
            
                r2 = r10.iterator();
             */
            /* JADX WARN: Code restructure failed: missing block: B:57:0x00d9, code lost:
            
                if (r2.hasNext() == false) goto L156;
             */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x00db, code lost:
            
                r1 = r2.next();
             */
            /* JADX WARN: Code restructure failed: missing block: B:59:0x00ea, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(((X.C1BNK) r1).LIZLLL(), r6) == false) goto L164;
             */
            /* JADX WARN: Code restructure failed: missing block: B:60:0x00ec, code lost:
            
                if (r1 != null) goto L160;
             */
            /* JADX WARN: Code restructure failed: missing block: B:62:0x00f0, code lost:
            
                return com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult.BOTTOM_2_REPLACEABLE_TABS_NOT_EXIST;
             */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
            @Override // X.C1BON
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult LIZIZ(X.C1BOO r13) {
                /*
                    Method dump skipped, instructions count: 532
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BOB.LIZIZ(X.1BOO):com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult");
            }

            @Override // X.C1BON
            public final HomeTabDataVerifyResult LIZ(C1BOO data, boolean z) {
                Intrinsics.checkNotNullParameter(data, "data");
                return LIZIZ(data);
            }
        }});
    }
}
