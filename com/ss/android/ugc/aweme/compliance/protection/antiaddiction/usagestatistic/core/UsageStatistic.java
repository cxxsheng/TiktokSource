package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core;

import X.C1316590kFy;
import X.C1317500kHR;
import X.C1318460kIz;
import X.InterfaceC1317520kHT;
import Y.ACallableS123S0200000_28;
import Y.AComparatorS81S0000000_28;
import bolts.Task;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.UsageStatisticPersistence;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS37S0200100_28;
import kotlin.jvm.internal.ALambdaS604S0200000_28;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes22.dex */
public final class UsageStatistic {
    public final String LIZ;
    public final InterfaceC1317520kHT LIZIZ;
    public final Stopwatch LIZJ;
    public C1316590kFy LIZLLL;

    public final void LJI() {
        C1316590kFy c1316590kFy = this.LIZLLL;
        if (c1316590kFy == null) {
            return;
        }
        c1316590kFy.LJFF(this.LIZJ.elapsed(TimeUnit.MILLISECONDS));
        Task.callInBackground(new ACallableS123S0200000_28(this, c1316590kFy, 5));
    }

    public final void LIZJ() {
        LJI();
        String str = this.LIZ;
        Platform.LIZ.getClass();
        this.LIZLLL = new C1316590kFy(str, System.currentTimeMillis(), 0L);
        this.LIZJ.reset();
        this.LIZJ.start();
    }

    public final C1317500kHR LIZLLL(LongRange periodRange) {
        Intrinsics.checkNotNullParameter(periodRange, "periodRange");
        List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.sortedWith(this.LIZIZ.LIZ(this.LIZ, new ALambdaS604S0200000_28(this, periodRange, 0)), new AComparatorS81S0000000_28(0)));
        return new C1317500kHR(periodRange.getFirst(), LJFF(list, periodRange), list);
    }

    public final List<C1317500kHR> LIZIZ(int i) {
        Platform.LIZ.getClass();
        LongRange longRangeLIZLLL = Platform.LIZLLL(i, System.currentTimeMillis());
        long millis = TimeUnit.DAYS.toMillis(1L);
        Sequence<C1316590kFy> sequenceLIZ = this.LIZIZ.LIZ(this.LIZ, new ALambdaS957S0100000_20(new LongRange(longRangeLIZLLL.getFirst() - (14 * millis), longRangeLIZLLL.getLast()), 13));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1316590kFy c1316590kFy : sequenceLIZ) {
            long jLIZLLL = c1316590kFy.LIZLLL() + c1316590kFy.LJ();
            while (jLIZLLL > c1316590kFy.LIZLLL()) {
                Platform.LIZ.getClass();
                long first = Platform.LIZLLL(i, jLIZLLL).getFirst();
                Long lValueOf = Long.valueOf(first);
                Object arrayList = linkedHashMap.get(lValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(lValueOf, arrayList);
                }
                ((List) arrayList).add(c1316590kFy);
                jLIZLLL = first - 1;
            }
        }
        long[] jArr = new long[14];
        int i2 = 0;
        do {
            jArr[i2] = longRangeLIZLLL.getFirst() - ((13 - i2) * TimeUnit.DAYS.toMillis(1L));
            i2++;
        } while (i2 < 14);
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(ArraysKt___ArraysKt.asSequence(jArr), new ALambdaS37S0200100_28((Map) linkedHashMap, (Map<Long, List<C1316590kFy>>) millis, (long) this, (UsageStatistic) 0)));
    }

    public UsageStatistic(String tag, UsageStatisticPersistence persistence) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        this.LIZ = tag;
        this.LIZIZ = persistence;
        this.LIZJ = Stopwatch.createUnstarted();
        Task.callInBackground(new Callable() { // from class: X.0kHS
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Platform.LIZ.getClass();
                this.a.LIZIZ.LIZJ(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(31L));
                return Unit.INSTANCE;
            }
        });
    }

    public static C1317500kHR LIZ(Sequence sequence, LongRange longRange) {
        ArrayList arrayList = new ArrayList();
        Iterator it = sequence.iterator();
        while (it.hasNext()) {
            C1316590kFy c1316590kFy = (C1316590kFy) it.next();
            if (LJII(c1316590kFy.LIZLLL(), c1316590kFy.LJ(), longRange)) {
                arrayList.add(c1316590kFy);
            }
        }
        return new C1317500kHR(longRange.getFirst(), LJFF(arrayList, longRange), arrayList);
    }

    public static long LJFF(List list, LongRange longRange) {
        long jMin;
        Iterator it = list.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            C1316590kFy c1316590kFy = (C1316590kFy) it.next();
            long jLIZLLL = c1316590kFy.LIZLLL() + c1316590kFy.LJ();
            if (c1316590kFy.LIZLLL() < longRange.getFirst() && jLIZLLL > longRange.getFirst()) {
                jMin = Math.min(longRange.getLast(), jLIZLLL) - longRange.getFirst();
            } else {
                long first = longRange.getFirst();
                long last = longRange.getLast();
                long jLIZLLL2 = c1316590kFy.LIZLLL();
                if (first <= jLIZLLL2 && jLIZLLL2 <= last) {
                    jMin = Math.min(longRange.getLast(), jLIZLLL) - c1316590kFy.LIZLLL();
                } else {
                    jMin = 0;
                }
            }
            d += jMin;
        }
        return RangesKt___RangesKt.coerceIn((long) d, 0L, longRange.getLast() - longRange.getFirst());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1318460kIz<Long, C1317500kHR> LJ(Set<Long> timeRangesSet, boolean z) {
        Intrinsics.checkNotNullParameter(timeRangesSet, "timeRangesSet");
        Date date = new Date();
        Platform.LIZ.getClass();
        LongRange longRangeLIZLLL = Platform.LIZLLL(5, System.currentTimeMillis());
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(timeRangesSet, 10)), 16));
        for (Object obj : timeRangesSet) {
            long jLongValue = ((Number) obj).longValue();
            Platform.LIZ.getClass();
            linkedHashMap.put(obj, Platform.LIZ(date, (int) jLongValue));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!z || ((LongRange) entry.getValue()).contains(date.getTime())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        C1318460kIz c1318460kIz = new C1318460kIz(longRangeLIZLLL, linkedHashMap2);
        Sequence sequenceSortedWith = SequencesKt___SequencesKt.sortedWith(this.LIZIZ.LIZ(this.LIZ, new ALambdaS604S0200000_28(this, (UsageStatistic) c1318460kIz, (C1318460kIz<Long, LongRange>) 1)), new AComparatorS81S0000000_28(1));
        C1317500kHR c1317500kHRLIZ = LIZ(sequenceSortedWith, (LongRange) c1318460kIz.LIZ);
        Map mapLIZ = c1318460kIz.LIZ();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ.size()));
        for (Map.Entry entry2 : mapLIZ.entrySet()) {
            linkedHashMap3.put(entry2.getKey(), LIZ(sequenceSortedWith, (LongRange) entry2.getValue()));
        }
        return new C1318460kIz<>(c1317500kHRLIZ, linkedHashMap3);
    }

    public static boolean LJII(long j, long j2, LongRange longRange) {
        long first = longRange.getFirst();
        if (j <= longRange.getLast() && first <= j) {
            return true;
        }
        long first2 = longRange.getFirst();
        long last = longRange.getLast();
        long j3 = j2 + j;
        if (first2 <= j3 && j3 <= last) {
            return true;
        }
        if (j < longRange.getFirst() && longRange.getLast() < j3) {
            return true;
        }
        return false;
    }
}
