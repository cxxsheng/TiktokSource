package com.bytedance.im.core.internal.utils;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.internal.link.handler.notify.CheckResult;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.RangeList;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.random.Random;

/* loaded from: classes37.dex */
public final class TestUtils$testMergeIndex$1<T> implements ITaskRunnable {
    public final /* synthetic */ TestUtils a;

    public TestUtils$testMergeIndex$1(TestUtils testUtils) {
        this.a = testUtils;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final Object LJLJLLL() {
        int i;
        TestUtils testUtils = this.a;
        testUtils.getClass();
        int i2 = 0;
        do {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Range range = null;
            int i3 = 0;
            while (true) {
                Random.Default r4 = Random.Default;
                int i4 = i3 + 1;
                int i5 = i4 * 1000;
                long jNextInt = r4.nextInt(i5);
                long jNextInt2 = r4.nextInt(i5);
                if (jNextInt < jNextInt2 && (range == null || range.end < jNextInt)) {
                    range = new Range(jNextInt, jNextInt2);
                    arrayList2.add(range);
                    i3 = i4;
                    if (i3 >= 10) {
                        break;
                    }
                }
            }
            if (arrayList2.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new Comparator() { // from class: com.bytedance.im.core.internal.utils.TestUtils$testCheckLeakWithRange$lambda$3$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Range) t2).start), Long.valueOf(((Range) t3).start));
                    }
                });
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append(" time: checkIntegrityByRange checkRange leak list ");
            sb.append(arrayList2);
            testUtils.logi(StringBuilderCache.release(sb));
            int i6 = 0;
            int i7 = 0;
            while (true) {
                if (i6 >= 10000) {
                    break;
                }
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Range range2 = (Range) it.next();
                        long j = i6;
                        if (j >= range2.start && j <= range2.end) {
                            arrayList.add(-1);
                            i7++;
                            break;
                        }
                    } else {
                        arrayList.add(Integer.valueOf(i6));
                        break;
                    }
                }
                i6++;
            }
            RangeList rangeList = new RangeList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (i = 10000; linkedHashMap.size() != i; i = 10000) {
                int iNextInt = Random.Default.nextInt(i);
                if (iNextInt >= 0 && iNextInt < i) {
                    if (((Number) arrayList.get(iNextInt)).intValue() != -1) {
                        rangeList.merge(new Range(((Number) arrayList.get(iNextInt)).intValue(), ((Number) arrayList.get(iNextInt)).intValue()));
                    }
                    linkedHashMap.put(Integer.valueOf(iNextInt), Boolean.TRUE);
                }
            }
            Random.Default r2 = Random.Default;
            long jNextLong = r2.nextLong(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            long jNextLong2 = r2.nextLong(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            while (jNextLong2 < jNextLong) {
                jNextLong2 = Random.Default.nextLong(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
            Range range3 = new Range(jNextLong, jNextLong2);
            CheckResult checkResultG3 = testUtils.getCmdMsgIntegrityManager().g3(range3, new ArrayList<>(rangeList.ranges));
            int i8 = 0;
            int i9 = 0;
            do {
                long j2 = i8;
                if (j2 >= jNextLong && j2 <= jNextLong2 && ((Number) arrayList.get(i8)).intValue() == -1) {
                    i9++;
                }
                i8++;
            } while (i8 < 10000);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("total range list ");
            sb2.append(rangeList.ranges);
            sb2.append(" leak range ");
            sb2.append(arrayList2);
            sb2.append(" check range ");
            sb2.append(range3);
            sb2.append(" , real leak count ");
            sb2.append(i9);
            sb2.append(" check result ");
            sb2.append(checkResultG3.LIZ);
            sb2.append(' ');
            sb2.append(checkResultG3.LIZIZ);
            sb2.append(' ');
            sb2.append(i7);
            sb2.append("  ");
            sb2.append(arrayList);
            testUtils.logi(StringBuilderCache.release(sb2));
            if (i9 != checkResultG3.LIZ) {
                testUtils.loge("============================================== check not equal ===============================================");
            }
            i2++;
        } while (i2 < 1000);
        return Unit.INSTANCE;
    }
}
