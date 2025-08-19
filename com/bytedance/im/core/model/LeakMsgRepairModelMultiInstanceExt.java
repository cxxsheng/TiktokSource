package com.bytedance.im.core.model;

import android.text.TextUtils;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public class LeakMsgRepairModelMultiInstanceExt extends MultiInstanceBaseObject {
    public LeakMsgRepairModelMultiInstanceExt(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final List<Range> g3(List<Long> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) list;
        if (arrayList2.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findLeakRange, leakIndexList:");
            sb.append(list);
            sb.append(", leakRanges:");
            sb.append(arrayList);
            logi(StringBuilderCache.release(sb));
            return arrayList;
        }
        if (arrayList2.size() == 1) {
            long jLongValue = ((Long) arrayList2.get(0)).longValue();
            arrayList.add(new Range(jLongValue, jLongValue));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("findLeakRange, leakIndexList:");
            sb2.append(list);
            sb2.append(", leakRanges:");
            sb2.append(arrayList);
            logi(StringBuilderCache.release(sb2));
            return arrayList;
        }
        long jLongValue2 = ((Long) arrayList2.get(0)).longValue();
        int i = 1;
        while (true) {
            if (i >= arrayList2.size()) {
                break;
            }
            long jLongValue3 = ((Long) arrayList2.get(i - 1)).longValue();
            long jLongValue4 = ((Long) arrayList2.get(i)).longValue();
            if (jLongValue4 - jLongValue3 >= 8) {
                arrayList.add(new Range(jLongValue2, jLongValue3));
                if (i == arrayList2.size() - 1) {
                    arrayList.add(new Range(jLongValue4, jLongValue4));
                    break;
                }
                i++;
                jLongValue2 = jLongValue4;
            } else if (jLongValue4 - jLongValue2 >= 40) {
                arrayList.add(new Range(jLongValue2, jLongValue4));
                if (i == arrayList2.size() - 1) {
                    break;
                }
                i++;
                jLongValue2 = ((Long) arrayList2.get(i)).longValue();
            } else {
                if (i == arrayList2.size() - 1) {
                    arrayList.add(new Range(jLongValue2, jLongValue4));
                    break;
                }
                i++;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("findLeakRange, leakIndexList:");
        sb3.append(list);
        sb3.append(", leakRanges:");
        sb3.append(arrayList);
        logi(StringBuilderCache.release(sb3));
        return arrayList;
    }

    public final void h3(String str, Range range) {
        i3(str, range, "default");
    }

    public final void i3(final String str, final Range range, final String str2) {
        ensureInSubThread("LeakMsgRepairModelMultiInstanceExt_storeContinueRangeOpt", new ITaskRunnable<Object>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModelMultiInstanceExt.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeakMsgRepairModelMultiInstanceExt leakMsgRepairModelMultiInstanceExt = LeakMsgRepairModelMultiInstanceExt.this;
                String str3 = str;
                Range range2 = range;
                String str4 = str2;
                synchronized (leakMsgRepairModelMultiInstanceExt) {
                    if (!TextUtils.isEmpty(str3) && range2 != null && range2.isValid()) {
                        RangeList rangeList = leakMsgRepairModelMultiInstanceExt.getLeakMsgRepairedRangeStore().get(str3);
                        RangeList rangeListCopy = rangeList.copy();
                        rangeListCopy.merge(range2);
                        leakMsgRepairModelMultiInstanceExt.getLeakMsgRepairedRangeStore().update(str3, rangeListCopy);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("storeContinueRange, cid:");
                        sb.append(str3);
                        sb.append(", range:");
                        sb.append(range2);
                        sb.append(", before:");
                        sb.append(rangeList);
                        sb.append(", after:");
                        sb.append(rangeList);
                        sb.append(", source:");
                        sb.append(str4);
                        leakMsgRepairModelMultiInstanceExt.logi(StringBuilderCache.release(sb));
                        return null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("storeContinueRange invalid, cid:");
                    sb2.append(str3);
                    sb2.append(", range:");
                    sb2.append(range2);
                    sb2.append(", source:");
                    sb2.append(str4);
                    leakMsgRepairModelMultiInstanceExt.loge("LeakMsgRepairModelMultiInstanceExt", StringBuilderCache.release(sb2));
                    return null;
                }
            }
        }, null);
    }

    public final void j3(String str, Range range, List<Range> list) {
        if (CollectionUtils.LIZ(list)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storeRangeByLeak leakRanges empty, cid:");
            sb.append(str);
            sb.append(", sourceRange:");
            sb.append(range);
            sb.append(", leakRanges:");
            sb.append(list);
            logi(StringBuilderCache.release(sb));
            h3(str, range);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) list;
        int i = 0;
        Range range2 = new Range(range.start, ((Range) arrayList2.get(0)).start - 1);
        Range range3 = new Range(((Range) arrayList2.get(arrayList2.size() - 1)).end + 1, range.end);
        if (range2.isValid()) {
            arrayList.add(range2);
        }
        while (i < arrayList2.size() - 1) {
            Range range4 = (Range) arrayList2.get(i);
            i++;
            Range range5 = new Range(range4.end + 1, ((Range) arrayList2.get(i)).start - 1);
            if (range5.isValid()) {
                arrayList.add(range5);
            }
        }
        if (range3.isValid()) {
            arrayList.add(range3);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("storeRangeByLeak, cid:");
        sb2.append(str);
        sb2.append(", sourceRange:");
        sb2.append(range);
        sb2.append(", leakRanges:");
        sb2.append(list);
        sb2.append(", continueRange:");
        sb2.append(arrayList);
        logi(StringBuilderCache.release(sb2));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            h3(str, (Range) it.next());
        }
    }
}
