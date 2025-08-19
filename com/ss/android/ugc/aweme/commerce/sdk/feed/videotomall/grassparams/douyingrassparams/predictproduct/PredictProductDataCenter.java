package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.predictproduct;

import X.C1026590ciE;
import X.C1026600ciF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PredictProductDataCenter {
    public static final Lazy LIZ;
    public static final long LIZIZ;
    public static final int LIZJ;
    public static final double LIZLLL;
    public static final CopyOnWriteArrayList<String> LJ;
    public static final CopyOnWriteArrayList<C1026600ciF> LJFF;
    public static final CopyOnWriteArrayList<C1026600ciF> LJI;
    public static final CopyOnWriteArrayList<C1026600ciF> LJII;

    static {
        int iIntValue;
        double dDoubleValue;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(249));
        LIZ = lazy;
        Integer numLJIIIZ = ((C1026590ciE) lazy.getValue()).LJIIIZ();
        int iIntValue2 = 0;
        if (numLJIIIZ != null) {
            iIntValue = numLJIIIZ.intValue();
        } else {
            iIntValue = 0;
        }
        LIZIZ = iIntValue * 1 * 60 * 1000;
        Integer numLIZIZ = ((C1026590ciE) lazy.getValue()).LIZIZ();
        if (numLIZIZ != null) {
            iIntValue2 = numLIZIZ.intValue();
        }
        LIZJ = iIntValue2;
        Double dLJI = ((C1026590ciE) lazy.getValue()).LJI();
        if (dLJI != null) {
            dDoubleValue = dLJI.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        LIZLLL = dDoubleValue;
        LJ = new CopyOnWriteArrayList<>();
        LJFF = new CopyOnWriteArrayList<>();
        LJI = new CopyOnWriteArrayList<>();
        LJII = new CopyOnWriteArrayList<>();
    }

    public static void LIZJ() {
        long jLongValue;
        CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList = LJII;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        Iterator<C1026600ciF> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1026600ciF next = it.next();
            Long lLJFF = next.LJFF();
            if (lLJFF != null) {
                jLongValue = lLJFF.longValue();
            } else {
                jLongValue = 0;
            }
            if (jCurrentTimeMillis - jLongValue < LIZIZ) {
                arrayList.add(next);
            }
        }
        CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList2 = LJII;
        copyOnWriteArrayList2.clear();
        copyOnWriteArrayList2.addAll(arrayList);
    }

    public static void LIZIZ() {
        CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList = LJII;
        if (!copyOnWriteArrayList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C1026600ciF> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C1026600ciF next = it.next();
                CopyOnWriteArrayList<String> copyOnWriteArrayList2 = LJ;
                String strLIZLLL = next.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                if (!copyOnWriteArrayList2.contains(strLIZLLL)) {
                    arrayList.add(next);
                }
            }
            CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList3 = LJII;
            copyOnWriteArrayList3.clear();
            copyOnWriteArrayList3.addAll(arrayList);
        }
        CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList4 = LJI;
        if (!copyOnWriteArrayList4.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<C1026600ciF> it2 = copyOnWriteArrayList4.iterator();
            while (it2.hasNext()) {
                C1026600ciF next2 = it2.next();
                CopyOnWriteArrayList<String> copyOnWriteArrayList5 = LJ;
                String strLIZLLL2 = next2.LIZLLL();
                if (strLIZLLL2 == null) {
                    strLIZLLL2 = "";
                }
                if (!copyOnWriteArrayList5.contains(strLIZLLL2)) {
                    arrayList2.add(next2);
                }
            }
            CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList6 = LJI;
            copyOnWriteArrayList6.clear();
            copyOnWriteArrayList6.addAll(arrayList2);
        }
        CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList7 = LJFF;
        if (!copyOnWriteArrayList7.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<C1026600ciF> it3 = copyOnWriteArrayList7.iterator();
            while (it3.hasNext()) {
                C1026600ciF next3 = it3.next();
                CopyOnWriteArrayList<String> copyOnWriteArrayList8 = LJ;
                String strLIZLLL3 = next3.LIZLLL();
                if (strLIZLLL3 == null) {
                    strLIZLLL3 = "";
                }
                if (!copyOnWriteArrayList8.contains(strLIZLLL3)) {
                    arrayList3.add(next3);
                }
            }
            CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList9 = LJFF;
            copyOnWriteArrayList9.clear();
            copyOnWriteArrayList9.addAll(arrayList3);
        }
    }

    public static C1026600ciF LIZ(String str) {
        C1026600ciF next;
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        double dDoubleValue4;
        double dDoubleValue5;
        double dDoubleValue6;
        CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList = LJII;
        Object next2 = null;
        if (copyOnWriteArrayList.isEmpty()) {
            return null;
        }
        LIZJ();
        LIZIZ();
        Lazy lazy = LIZ;
        Integer numLJIIIIZZ = ((C1026590ciE) lazy.getValue()).LJIIIIZZ();
        if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == 1) {
            Iterator<C1026600ciF> it = copyOnWriteArrayList.iterator();
            if (it.hasNext()) {
                next2 = it.next();
                if (it.hasNext()) {
                    Double dLIZ = ((C1026600ciF) next2).LIZ();
                    if (dLIZ != null) {
                        dDoubleValue5 = dLIZ.doubleValue();
                    } else {
                        dDoubleValue5 = 0.0d;
                    }
                    do {
                        C1026600ciF next3 = it.next();
                        Double dLIZ2 = next3.LIZ();
                        if (dLIZ2 != null) {
                            dDoubleValue6 = dLIZ2.doubleValue();
                        } else {
                            dDoubleValue6 = 0.0d;
                        }
                        if (Double.compare(dDoubleValue5, dDoubleValue6) < 0) {
                            next2 = next3;
                            dDoubleValue5 = dDoubleValue6;
                        }
                    } while (it.hasNext());
                }
            }
            return (C1026600ciF) next2;
        }
        Integer numLJIIIIZZ2 = ((C1026590ciE) lazy.getValue()).LJIIIIZZ();
        if (numLJIIIIZZ2 == null || numLJIIIIZZ2.intValue() != 2) {
            return null;
        }
        Iterator<C1026600ciF> it2 = copyOnWriteArrayList.iterator();
        if (!it2.hasNext()) {
            next = null;
        } else {
            next = it2.next();
            if (it2.hasNext()) {
                Double dLIZ3 = next.LIZ();
                if (dLIZ3 != null) {
                    dDoubleValue = dLIZ3.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                do {
                    C1026600ciF next4 = it2.next();
                    Double dLIZ4 = next4.LIZ();
                    if (dLIZ4 != null) {
                        dDoubleValue2 = dLIZ4.doubleValue();
                    } else {
                        dDoubleValue2 = 0.0d;
                    }
                    if (Double.compare(dDoubleValue, dDoubleValue2) < 0) {
                        next = next4;
                        dDoubleValue = dDoubleValue2;
                    }
                } while (it2.hasNext());
            }
        }
        C1026600ciF c1026600ciF = next;
        if (str != null && str.length() != 0) {
            CopyOnWriteArrayList<C1026600ciF> copyOnWriteArrayList2 = LJII;
            ArrayList arrayList = new ArrayList();
            Iterator<C1026600ciF> it3 = copyOnWriteArrayList2.iterator();
            while (it3.hasNext()) {
                C1026600ciF next5 = it3.next();
                if (Intrinsics.areEqual(next5.LIZLLL(), str)) {
                    arrayList.add(next5);
                }
            }
            Iterator it4 = arrayList.iterator();
            if (it4.hasNext()) {
                next2 = it4.next();
                if (it4.hasNext()) {
                    Double dLIZ5 = ((C1026600ciF) next2).LIZ();
                    if (dLIZ5 != null) {
                        dDoubleValue3 = dLIZ5.doubleValue();
                    } else {
                        dDoubleValue3 = 0.0d;
                    }
                    do {
                        Object next6 = it4.next();
                        Double dLIZ6 = ((C1026600ciF) next6).LIZ();
                        if (dLIZ6 != null) {
                            dDoubleValue4 = dLIZ6.doubleValue();
                        } else {
                            dDoubleValue4 = 0.0d;
                        }
                        if (Double.compare(dDoubleValue3, dDoubleValue4) < 0) {
                            next2 = next6;
                            dDoubleValue3 = dDoubleValue4;
                        }
                    } while (it4.hasNext());
                }
            }
            C1026600ciF c1026600ciF2 = (C1026600ciF) next2;
            if (c1026600ciF2 != null) {
                return c1026600ciF2;
            }
            return c1026600ciF;
        }
        return c1026600ciF;
    }
}
