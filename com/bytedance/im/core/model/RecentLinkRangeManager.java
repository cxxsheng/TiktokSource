package com.bytedance.im.core.model;

import X.InterfaceC20431914qQ;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RecentLinkRangeManager extends MultiInstanceBaseObject implements InterfaceC20431914qQ {
    public ArrayList<Range> a;
    public int b;

    public final boolean k3() {
        return this.imSdkContext.getOptions().getUserMsgOptConfig.LIZ();
    }

    public final synchronized void reset() {
        this.a = new ArrayList<>();
        this.b = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.bytedance.im.core.model.Range p3() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.ArrayList<com.bytedance.im.core.model.Range> r0 = r6.a     // Catch: java.lang.Throwable -> L2e
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L2e
            r5 = 1
            if (r0 <= r5) goto L2b
            com.bytedance.im.core.model.Range r4 = new com.bytedance.im.core.model.Range     // Catch: java.lang.Throwable -> L2e
            java.util.ArrayList<com.bytedance.im.core.model.Range> r1 = r6.a     // Catch: java.lang.Throwable -> L2e
            r0 = 0
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L2e
            com.bytedance.im.core.model.Range r0 = (com.bytedance.im.core.model.Range) r0     // Catch: java.lang.Throwable -> L2e
            long r2 = r0.end     // Catch: java.lang.Throwable -> L2e
            java.util.ArrayList<com.bytedance.im.core.model.Range> r0 = r6.a     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r0 = r0.get(r5)     // Catch: java.lang.Throwable -> L2e
            com.bytedance.im.core.model.Range r0 = (com.bytedance.im.core.model.Range) r0     // Catch: java.lang.Throwable -> L2e
            long r0 = r0.start     // Catch: java.lang.Throwable -> L2e
            r4.<init>(r2, r0)     // Catch: java.lang.Throwable -> L2e
            boolean r0 = r4.isValid()     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L2b
            goto L2c
        L2b:
            r4 = 0
        L2c:
            monitor-exit(r6)
            return r4
        L2e:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.RecentLinkRangeManager.p3():com.bytedance.im.core.model.Range");
    }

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
    public RecentLinkRangeManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new ArrayList<>();
    }

    public final synchronized void o3(final int i) {
        final ArrayList arrayList = new ArrayList(this.a);
        getExecutorFactory().I0().execute(new Runnable() { // from class: com.bytedance.im.core.model.RecentLinkRangeManager$saveLocalRangeList$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String json = GsonUtil.getGson().toJson(arrayList);
                    if (json == null) {
                        json = "";
                    }
                    SPUtils sPUtils = this.getSPUtils();
                    sPUtils.a.putString(sPUtils.g4(i, "recent_conv_range"), json);
                    this.logi("saveLocalRangeList, localRangeList:" + arrayList);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.mo.RecentLinkRangeManager$saveLocalRangeList$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    this.loge("saveLocalRangeList error ", th);
                }
            }
        });
    }

    public final synchronized ArrayList<Range> h3(Range remoteRange) {
        Intrinsics.checkNotNullParameter(remoteRange, "remoteRange");
        if (remoteRange.isValid()) {
            this.a.add(remoteRange);
            ArrayList<Range> arrayList = this.a;
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.bytedance.im.core.model.RecentLinkRangeManager$addToList$$inlined$sortBy$1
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

    @Override // X.InterfaceC20431914qQ
    public final synchronized ArrayList<Range> LLIIJLIL(int i) {
        if (!this.a.isEmpty()) {
            return this.a;
        }
        SPUtils sPUtils = getSPUtils();
        String string = sPUtils.a.getString(sPUtils.g4(i, "recent_conv_range"), "");
        if (TextUtils.isEmpty(string)) {
            return new ArrayList<>();
        }
        try {
            ArrayList arrayList = (ArrayList) GsonUtil.getGson().fromJson(string, new TypeToken<ArrayList<Range>>() { // from class: com.bytedance.im.core.model.RecentLinkRangeManager$getLocalRangeList$rangeList$1
            }.getType());
            if (arrayList != null) {
                this.a.addAll(arrayList);
            }
            logi("getLocalRangeList success, localRangeList:" + this.a);
            return new ArrayList<>(this.a);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.rec147", "glocranli", "java/lang/Throwable", ProfileManager.VERSION);
            loge("getLocalRangeList error, json:" + string, th);
            return new ArrayList<>();
        }
    }

    public final synchronized void m3(int i, long j) {
        if (j < this.a.get(i).start) {
            this.a.get(i).start = j;
        }
    }

    public final synchronized void l3(int i, long j) {
        if ((!this.a.isEmpty()) && this.a.size() > i && j > this.a.get(i).end && j != Long.MAX_VALUE) {
            this.a.get(i).end = j;
        }
    }

    public final synchronized void n3(int i, long j, long j2) {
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
            r5.l3(r3, r0)     // Catch: java.lang.Throwable -> L4d
            goto L4b
        L31:
            if (r2 == r0) goto L3b
            long r0 = r7.longValue()     // Catch: java.lang.Throwable -> L4d
            r5.m3(r2, r0)     // Catch: java.lang.Throwable -> L4d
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.model.RecentLinkRangeManager.g3(java.lang.Long, java.lang.Long, java.lang.Long):void");
    }
}
