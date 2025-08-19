package com.ss.android.ugc.aweme.homepage.smooth.preload;

import X.C1BQ6;
import X.C2208231BNy;
import X.C2208461BOv;
import X.C781640Ued;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy;
import com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class HomeTabPreloadStrategy extends AbsHomePageStrategy<Pair<? extends List<? extends String>, ? extends Integer>> {
    public final String LIZIZ = "home_tab_preload_strategy";
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 765));
    public final C781640Ued LIZLLL;

    public HomeTabPreloadStrategy() {
        C781640Ued c781640Ued = C1BQ6.LIZ;
        if (c781640Ued == null) {
            c781640Ued = (C781640Ued) ABManager.getInstance().getValueSafely(true, "home_tab_preload_exp", 31744, C781640Ued.class, C1BQ6.LIZ);
            C1BQ6.LIZ = c781640Ued;
        }
        this.LIZLLL = c781640Ued;
    }

    public static List LIZLLL() {
        ArrayList arrayList = new ArrayList();
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        List<C2208231BNy> listLJFF = C2208461BOv.LIZIZ().LJFF();
        int size = listLJFF.size() - 1;
        while (size >= 0) {
            C2208231BNy c2208231BNy = listLJFF.get(size);
            size--;
            String strLIZLLL = c2208231BNy.LIZLLL();
            if (strLIZLLL != null) {
                arrayList.add(strLIZLLL);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public HomeTabPreloadStrategy LIZ() {
        Integer numLIZLLL;
        Integer numLIZIZ;
        C781640Ued c781640Ued = this.LIZLLL;
        if (c781640Ued != null) {
            numLIZLLL = c781640Ued.LIZLLL();
        } else {
            numLIZLLL = null;
        }
        C781640Ued c781640Ued2 = this.LIZLLL;
        if (c781640Ued2 != null) {
            numLIZIZ = c781640Ued2.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        if (numLIZLLL == null || numLIZLLL.intValue() <= 0 || numLIZIZ == null || numLIZIZ.intValue() <= 0) {
            return null;
        }
        if (numLIZLLL.intValue() == 1) {
            return new HomeTabPreloadStrategy() { // from class: X.1BQ8
                @Override // com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy, com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy
                public final AbsHomePageStrategy<Pair<? extends List<? extends String>, ? extends Integer>> LIZ() {
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy
                /* renamed from: LIZJ */
                public final HomeTabPreloadStrategy LIZ() {
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy
                public final void LJ(String tabId) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                }

                @Override // com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy
                public final Pair<? extends List<? extends String>, ? extends Integer> LIZIZ() {
                    Integer numLIZIZ2;
                    C781640Ued c781640Ued3 = this.LIZLLL;
                    if (c781640Ued3 == null || (numLIZIZ2 = c781640Ued3.LIZIZ()) == null) {
                        return null;
                    }
                    int iIntValue = numLIZIZ2.intValue();
                    List listLIZLLL = HomeTabPreloadStrategy.LIZLLL();
                    Iterator it = ((ArrayList) listLIZLLL).iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    return TuplesKt.to(listLIZLLL, Integer.valueOf(iIntValue));
                }
            };
        }
        if (numLIZLLL.intValue() == 2) {
            return new HomeTabPreloadStrategy() { // from class: X.1BQ7
                public final String LJ = "last_landing_tab";

                @Override // com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy, com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy
                public final AbsHomePageStrategy<Pair<? extends List<? extends String>, ? extends Integer>> LIZ() {
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy
                /* renamed from: LIZJ */
                public final HomeTabPreloadStrategy LIZ() {
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy
                public final Pair<? extends List<? extends String>, ? extends Integer> LIZIZ() {
                    Integer numLIZIZ2;
                    C781640Ued c781640Ued3 = this.LIZLLL;
                    if (c781640Ued3 == null || (numLIZIZ2 = c781640Ued3.LIZIZ()) == null) {
                        return null;
                    }
                    int iIntValue = numLIZIZ2.intValue();
                    List listLIZLLL = HomeTabPreloadStrategy.LIZLLL();
                    Object value = this.LIZJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    String string = ((Keva) value).getString(this.LJ, null);
                    if (string != null && string.length() > 0) {
                        ((ArrayList) listLIZLLL).add(0, string);
                    }
                    return TuplesKt.to(listLIZLLL, Integer.valueOf(iIntValue));
                }

                @Override // com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy
                public final void LJ(String tabId) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    switch (tabId.hashCode()) {
                        case -1763074219:
                            if (!tabId.equals("homepage_mediumvideo")) {
                                return;
                            }
                            break;
                        case -1619900752:
                            if (!tabId.equals("homepage_tablive")) {
                                return;
                            }
                            break;
                        case -1051643920:
                            if (!tabId.equals("homepage_nearby")) {
                                return;
                            }
                            break;
                        case -873489584:
                            if (!tabId.equals("homepage_pad_hot")) {
                                return;
                            }
                            break;
                        case -502800305:
                            if (!tabId.equals("homepage_learning")) {
                                return;
                            }
                            break;
                        case 356663956:
                            if (!tabId.equals("homepage_shopping_lite")) {
                                return;
                            }
                            break;
                        case 625896011:
                            if (!tabId.equals("homepage_hangout")) {
                                return;
                            }
                            break;
                        case 910603205:
                            if (!tabId.equals("homepage_mall")) {
                                return;
                            }
                            break;
                        default:
                            return;
                    }
                    Object value = this.LIZJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((Keva) value).storeString(this.LJ, tabId);
                }
            };
        }
        if (numLIZLLL.intValue() != 3) {
            return null;
        }
        return new HomeTabPreloadStrategy() { // from class: X.1BQ9
            @Override // com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy, com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy
            public final AbsHomePageStrategy<Pair<? extends List<? extends String>, ? extends Integer>> LIZ() {
                return this;
            }

            @Override // com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy
            /* renamed from: LIZJ */
            public final HomeTabPreloadStrategy LIZ() {
                return this;
            }

            @Override // com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy
            public final void LJ(String tabId) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
            }

            @Override // com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy
            public final Pair<? extends List<? extends String>, ? extends Integer> LIZIZ() {
                Integer numLIZIZ2;
                List<String> listLIZJ;
                C781640Ued c781640Ued3 = this.LIZLLL;
                if (c781640Ued3 == null || (numLIZIZ2 = c781640Ued3.LIZIZ()) == null) {
                    return null;
                }
                int iIntValue = numLIZIZ2.intValue();
                C781640Ued c781640Ued4 = this.LIZLLL;
                if (c781640Ued4 == null || (listLIZJ = c781640Ued4.LIZJ()) == null) {
                    return null;
                }
                return TuplesKt.to(CollectionsKt___CollectionsKt.toList(listLIZJ), Integer.valueOf(iIntValue));
            }
        };
    }

    public void LJ(String tabId) {
        HomeTabPreloadStrategy homeTabPreloadStrategy;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (this.LIZ.getValue() != null && (this.LIZ.getValue() instanceof HomeTabPreloadStrategy)) {
            AbsHomePageStrategy absHomePageStrategy = (AbsHomePageStrategy) this.LIZ.getValue();
            if ((absHomePageStrategy instanceof HomeTabPreloadStrategy) && (homeTabPreloadStrategy = (HomeTabPreloadStrategy) absHomePageStrategy) != null) {
                homeTabPreloadStrategy.LJ(tabId);
            }
        }
    }
}
