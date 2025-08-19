package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import X.C1009520cGh;
import X.C1532150pre;
import X.C967660bBB;
import X.C967680bBD;
import X.C986290bfE;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS45S0000100_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("nearby_c2_feed_lynx_prerender_opt")
/* loaded from: classes17.dex */
public final class NearbyC2FeedPreRenderExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(280));
    public static final Map<C986290bfE, Integer> LIZIZ = new LinkedHashMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(285));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(283));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(278));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(279));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(282));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(281));
    public static List<C986290bfE> LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final boolean LJIIJ;
    public static final boolean LJIIJJI;
    public static final Lazy LJIIL;
    public static final boolean LJIILIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Strategy {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Strategy[] $VALUES;
        public static final Strategy IDLE_HIT;
        public static final Strategy SCROLL_HIT;

        public static EnumEntries<Strategy> getEntries() {
            return $ENTRIES;
        }

        public static Strategy[] values() {
            return (Strategy[]) $VALUES.clone();
        }

        static {
            Strategy strategy = new Strategy("IDLE_HIT", 0);
            IDLE_HIT = strategy;
            Strategy strategy2 = new Strategy("SCROLL_HIT", 1);
            SCROLL_HIT = strategy2;
            Strategy[] strategyArr = {strategy, strategy2};
            $VALUES = strategyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(strategyArr);
        }

        public static Strategy valueOf(String str) {
            return (Strategy) Enum.valueOf(Strategy.class, str);
        }

        public Strategy(String str, int i) {
        }
    }

    public static C967660bBB LIZ() {
        return (C967660bBB) LIZ.getValue();
    }

    static {
        List<C986290bfE> mutableList;
        boolean z;
        boolean z2;
        boolean z3;
        C967660bBB c967660bBBLIZ;
        C967660bBB c967660bBBLIZ2;
        List<C986290bfE> list;
        List<C967680bBD> listLJIIJ;
        C967660bBB c967660bBBLIZ3 = LIZ();
        boolean z4 = true;
        if (c967660bBBLIZ3 != null && (listLJIIJ = c967660bBBLIZ3.LJIIJ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIJ) {
                C967680bBD c967680bBD = (C967680bBD) obj;
                if (C1009520cGh.LIZ(c967680bBD.LIZIZ()) && C1009520cGh.LIZ(c967680bBD.LIZ())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C967680bBD c967680bBD2 = (C967680bBD) it.next();
                String strLIZIZ = c967680bBD2.LIZIZ();
                Intrinsics.checkNotNull(strLIZIZ);
                String strLIZ = c967680bBD2.LIZ();
                Intrinsics.checkNotNull(strLIZ);
                arrayList2.add(new C986290bfE(strLIZIZ, strLIZ));
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        } else {
            mutableList = null;
        }
        LJIIIIZZ = mutableList;
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPreRenderExp.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C986290bfE> mutableList2;
                List<C967680bBD> listLJIIJ2;
                long jLongValue;
                C967660bBB c967660bBBLIZ4 = NearbyC2FeedPreRenderExp.LIZ();
                if (c967660bBBLIZ4 != null && (listLJIIJ2 = c967660bBBLIZ4.LJIIJ()) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : listLJIIJ2) {
                        C967680bBD c967680bBD3 = (C967680bBD) obj2;
                        C1532150pre c1532150pre = C1532150pre.LJ;
                        c1532150pre.getClass();
                        Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), c967680bBD3.LIZIZ());
                        if (latestChannelVersion != null) {
                            jLongValue = latestChannelVersion.longValue();
                        } else {
                            jLongValue = -1;
                        }
                        new ALambdaS45S0000100_23(jLongValue, 1);
                        if (jLongValue >= c967680bBD3.LIZLLL() && C1009520cGh.LIZ(c967680bBD3.LIZIZ()) && C1009520cGh.LIZ(c967680bBD3.LIZ())) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        C967680bBD c967680bBD4 = (C967680bBD) it2.next();
                        String strLIZIZ2 = c967680bBD4.LIZIZ();
                        Intrinsics.checkNotNull(strLIZIZ2);
                        String strLIZ2 = c967680bBD4.LIZ();
                        Intrinsics.checkNotNull(strLIZ2);
                        arrayList4.add(new C986290bfE(strLIZIZ2, strLIZ2));
                    }
                    mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
                } else {
                    mutableList2 = null;
                }
                NearbyC2FeedPreRenderExp.LJIIIIZZ = mutableList2;
            }
        });
        C967660bBB c967660bBBLIZ4 = LIZ();
        if (c967660bBBLIZ4 != null && c967660bBBLIZ4.LIZJ() == 1 && (list = LJIIIIZZ) != null && !list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        LJIIIZ = z;
        if (z && (c967660bBBLIZ2 = LIZ()) != null && c967660bBBLIZ2.LIZLLL() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJIIJ = z2;
        if (LJIIIZ && (c967660bBBLIZ = LIZ()) != null && c967660bBBLIZ.LJIIJJI() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LJIIJJI = z3;
        LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(284));
        C967660bBB c967660bBBLIZ5 = LIZ();
        if (c967660bBBLIZ5 == null || c967660bBBLIZ5.LJI() != 1) {
            z4 = false;
        }
        LJIILIIL = z4;
    }
}
