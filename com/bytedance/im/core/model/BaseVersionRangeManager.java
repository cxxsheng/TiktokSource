package com.bytedance.im.core.model;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseVersionRangeManager extends MultiInstanceBaseObject {
    public ArrayList<Range> a;

    public abstract ArrayList<Range> n3(int i);

    public abstract void o3(int i);

    public final synchronized void j3() {
        ArrayList<Range> arrayList = new ArrayList<>();
        Iterator<Range> it = this.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        Range range = null;
        while (it.hasNext()) {
            Range next = it.next();
            if (next.isValid()) {
                if (range != null) {
                    long j = range.end;
                    if (j >= next.start) {
                        long j2 = next.end;
                        next = j >= j2 ? new Range(range.start, j) : new Range(range.start, j2);
                    } else {
                        arrayList.add(range);
                    }
                }
                range = next;
            }
        }
        if (range != null) {
            arrayList.add(range);
        }
        if (!arrayList.isEmpty()) {
            this.a = arrayList;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseVersionRangeManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new ArrayList<>();
    }

    public final synchronized void q3(int i) {
        o3(i);
    }

    public final synchronized ArrayList<Range> h3(Range range) {
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.isValid()) {
            this.a.add(range);
            ArrayList<Range> arrayList = this.a;
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.bytedance.im.core.model.BaseVersionRangeManager$addToList$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Range) t2).start), Long.valueOf(((Range) t3).start));
                    }
                });
            }
        }
        return new ArrayList<>(this.a);
    }

    public final synchronized ArrayList<Range> m3(int i) {
        if (!this.a.isEmpty()) {
            return new ArrayList<>(this.a);
        }
        this.a = n3(i);
        return new ArrayList<>(this.a);
    }

    public final synchronized int i3(Long l) {
        int i = -1;
        if (l == null) {
            return -1;
        }
        Iterator<Range> it = this.a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i2 = -1;
        while (it.hasNext()) {
            Range next = it.next();
            i2++;
            if (next.isValid() && next.start <= l.longValue() && next.end >= l.longValue()) {
                i = i2;
            }
        }
        return i;
    }

    public final synchronized void l3(int i, long j) {
        if (j < this.a.get(i).start) {
            this.a.get(i).start = j;
        }
    }

    public final synchronized void k3(int i, long j) {
        if ((!this.a.isEmpty()) && this.a.size() > i && j > this.a.get(i).end && j != Long.MAX_VALUE) {
            this.a.get(i).end = j;
        }
    }

    public final synchronized void p3(int i, long j, long j2) {
        if ((!this.a.isEmpty()) && this.a.size() > i && j != Long.MAX_VALUE && j2 != Long.MAX_VALUE && j <= this.a.get(i).end) {
            this.a.get(i).end = j2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void g3(java.lang.Long r6, java.lang.Long r7, java.lang.Long r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            if (r6 == 0) goto L50
            if (r7 == 0) goto L50
            if (r8 == 0) goto L50
            int r3 = r5.i3(r6)     // Catch: java.lang.Throwable -> L4d
            int r2 = r5.i3(r8)     // Catch: java.lang.Throwable -> L4d
            r0 = -1
            if (r3 == r0) goto L31
            if (r2 == r0) goto L27
            if (r3 == r2) goto L27
            com.bytedance.im.core.model.Range r4 = new com.bytedance.im.core.model.Range     // Catch: java.lang.Throwable -> L4d
            long r2 = r6.longValue()     // Catch: java.lang.Throwable -> L4d
            long r0 = r8.longValue()     // Catch: java.lang.Throwable -> L4d
            r4.<init>(r2, r0)     // Catch: java.lang.Throwable -> L4d
            r5.h3(r4)     // Catch: java.lang.Throwable -> L4d
            goto L4b
        L27:
            if (r3 == r0) goto L31
            long r0 = r7.longValue()     // Catch: java.lang.Throwable -> L4d
            r5.k3(r3, r0)     // Catch: java.lang.Throwable -> L4d
            goto L4b
        L31:
            if (r2 == r0) goto L3b
            long r0 = r7.longValue()     // Catch: java.lang.Throwable -> L4d
            r5.l3(r2, r0)     // Catch: java.lang.Throwable -> L4d
            goto L4b
        L3b:
            com.bytedance.im.core.model.Range r4 = new com.bytedance.im.core.model.Range     // Catch: java.lang.Throwable -> L4d
            long r2 = r7.longValue()     // Catch: java.lang.Throwable -> L4d
            long r0 = r7.longValue()     // Catch: java.lang.Throwable -> L4d
            r4.<init>(r2, r0)     // Catch: java.lang.Throwable -> L4d
            r5.h3(r4)     // Catch: java.lang.Throwable -> L4d
        L4b:
            monitor-exit(r5)
            return
        L4d:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L50:
            monitor-exit(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.BaseVersionRangeManager.g3(java.lang.Long, java.lang.Long, java.lang.Long):void");
    }
}
