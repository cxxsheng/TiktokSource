package com.bytedance.im.core.model;

import X.InterfaceC20418014oB;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkLoadOlderMsgWithLeakAB;
import com.bytedance.im.core.internal.link.handler.LeakMsgRepairToOldHandler;
import com.bytedance.im.core.internal.link.handler.LoadMsgByIndexV2RangeHandler;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.LeakMsgRepairModel;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes37.dex */
public class LeakMsgRepairModel extends MultiInstanceBaseObject {
    public final String a;
    public ExecutorType b;
    public ITaskCallback<Pair<Boolean, List<Message>>> c;
    public final List<Message> d;
    public final LeakMsgRepairInfo e;
    public final boolean f;
    public final Handler g;

    /* renamed from: com.bytedance.im.core.model.LeakMsgRepairModel$9, reason: invalid class name */
    public class AnonymousClass9 implements InterfaceC20418014oB<Boolean> {
        public final /* synthetic */ boolean LIZ;
        public final /* synthetic */ InterfaceC20418014oB LIZIZ;

        public final void LIZ() {
            int i;
            boolean z = this.LIZ;
            if (!z) {
                LeakMsgRepairModel.this.e.LJFF = false;
            }
            LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
            LeakMsgRepairInfo leakMsgRepairInfo = leakMsgRepairModel.e;
            if (z) {
                i = 5;
            } else {
                i = 6;
            }
            leakMsgRepairInfo.LJJIII = i;
            leakMsgRepairInfo.LJJIIZI = leakMsgRepairModel.getLeakMsgRepairedRangeStore().get(LeakMsgRepairModel.this.a);
            LeakMsgRepairInfo leakMsgRepairInfo2 = LeakMsgRepairModel.this.e;
            SystemClock.uptimeMillis();
            leakMsgRepairInfo2.getClass();
            LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("repairDBOlderToBase end, cid:");
            sb.append(LeakMsgRepairModel.this.a);
            sb.append(", before:");
            sb.append(LeakMsgRepairModel.this.e.LJJIIZ);
            sb.append(", after:");
            sb.append(LeakMsgRepairModel.this.e.LJJIIZI);
            leakMsgRepairModel2.logi(StringBuilderCache.release(sb));
            this.LIZIZ.onNext(Boolean.TRUE);
        }

        @Override // X.InterfaceC20418014oB
        public final /* bridge */ /* synthetic */ void onNext(Boolean bool) {
            LIZ();
        }

        public AnonymousClass9(boolean z, long j, InterfaceC20418014oB interfaceC20418014oB) {
            this.LIZ = z;
            this.LIZIZ = interfaceC20418014oB;
        }
    }

    public final void j3() {
        Range range;
        ArrayList arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repair start, cid:");
        sb.append(this.a);
        logi(StringBuilderCache.release(sb));
        int i = 1;
        this.g.sendEmptyMessageDelayed(1, 60000L);
        this.e.LIZIZ = SystemClock.uptimeMillis();
        final RangeList rangeListCopy = getLeakMsgRepairedRangeStore().get(this.a).copy();
        getLeakMsgRepairedRangeStore().g3(this.a, rangeListCopy);
        this.e.LIZJ = rangeListCopy.copy();
        this.e.LJIILLIIL = getSPUtils().getBaseMsgIndexV2();
        List<Range> list = rangeListCopy.ranges;
        int i2 = 0;
        if (list != null && list.size() > 1) {
            final InterfaceC20418014oB<Boolean> interfaceC20418014oB = new InterfaceC20418014oB<Boolean>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.4
                @Override // X.InterfaceC20418014oB
                public final void onNext(Boolean bool) {
                    RangeList rangeListCopy2 = LeakMsgRepairModel.this.getLeakMsgRepairedRangeStore().get(LeakMsgRepairModel.this.a).copy();
                    LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("repair end, cid:");
                    sb2.append(LeakMsgRepairModel.this.a);
                    sb2.append(", before:");
                    sb2.append(LeakMsgRepairModel.this.e.LIZJ);
                    sb2.append(", after:");
                    sb2.append(rangeListCopy2);
                    leakMsgRepairModel.logi(StringBuilderCache.release(sb2));
                    LeakMsgRepairInfo leakMsgRepairInfo = LeakMsgRepairModel.this.e;
                    leakMsgRepairInfo.LIZLLL = rangeListCopy2;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                    leakMsgRepairInfo.LJ = jUptimeMillis - leakMsgRepairModel2.e.LIZIZ;
                    QmiHandler.removeMessages2(leakMsgRepairModel2.g, 1);
                    IMPerfMonitor iMPerfMonitor = LeakMsgRepairModel.this.getIMPerfMonitor();
                    LeakMsgRepairModel leakMsgRepairModel3 = LeakMsgRepairModel.this;
                    iMPerfMonitor.S3(leakMsgRepairModel3.a, leakMsgRepairModel3.e, false);
                    LeakMsgRepairModel leakMsgRepairModel4 = LeakMsgRepairModel.this;
                    if (leakMsgRepairModel4.c != null) {
                        leakMsgRepairModel4.getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.4.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ITaskCallback<Pair<Boolean, List<Message>>> iTaskCallback = LeakMsgRepairModel.this.c;
                                if (iTaskCallback != null) {
                                    iTaskCallback.LLIIJI(new Pair<>(Boolean.TRUE, LeakMsgRepairModel.this.d));
                                }
                            }
                        });
                    }
                }
            };
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("repairRange start, cid:");
            sb2.append(this.a);
            sb2.append(", repairedRangeList:");
            sb2.append(rangeListCopy);
            logi(StringBuilderCache.release(sb2));
            List<Range> list2 = rangeListCopy.ranges;
            ArrayList arrayList2 = new ArrayList();
            int i3 = 0;
            while (i3 < list2.size() - i) {
                final Range range2 = list2.get(i3);
                i3++;
                final Range range3 = list2.get(i3);
                List list3 = (List) executeReadBlock("repairRange.getIndexV2ListByRange", DbType.MSG, DbExePriority.NORMAL, new ArrayList(i2), new ITaskRunnable() { // from class: X.14o5
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        LeakMsgRepairModel leakMsgRepairModel = this.a;
                        return leakMsgRepairModel.getIMMsgDaoDelegate().getIndexV2ListByRange(leakMsgRepairModel.a, new Range(range2.end, range3.start));
                    }
                });
                if (CollectionUtils.LIZ(list3)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("repairRange indexList error, range:");
                    sb3.append(range2);
                    sb3.append("nextRange:");
                    sb3.append(range3);
                    loge(StringBuilderCache.release(sb3));
                    arrayList2.add(new Range(range2.end, range3.start));
                } else {
                    if (!list3.contains(Long.valueOf(range2.end))) {
                        list3.add(i2, Long.valueOf(range2.end));
                    }
                    if (!list3.contains(Long.valueOf(range3.start))) {
                        list3.add(Long.valueOf(range3.start));
                    }
                    Range range4 = new Range(range2.end + 1, range3.start - 1);
                    List<Long> listH3 = h3(list3);
                    if (CollectionUtils.LIZ(listH3)) {
                        getLeakMsgRepairModelMultiInstanceExt().h3(this.a, range4);
                    } else {
                        List<Range> listG3 = getLeakMsgRepairModelMultiInstanceExt().g3(listH3);
                        if (CollectionUtils.LIZ(listG3)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("repairRange leakRangeList error, leakIndexList:");
                            sb4.append(listH3);
                            loge(StringBuilderCache.release(sb4));
                            getLeakMsgRepairModelMultiInstanceExt().h3(this.a, range4);
                        } else {
                            arrayList2.addAll(listG3);
                            getLeakMsgRepairModelMultiInstanceExt().j3(this.a, range4, listG3);
                        }
                    }
                }
                i = 1;
                i2 = 0;
            }
            this.e.LJII = new RangeList(arrayList2);
            if (arrayList2.isEmpty()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("repairRange end, empty leakRanges, cid:");
                sb5.append(this.a);
                sb5.append(", repairedRangeList:");
                sb5.append(rangeListCopy);
                loge(StringBuilderCache.release(sb5));
                this.e.LJI = i;
                l3(new Range(list2.get(i2).start, list2.get(list2.size() - i).end), interfaceC20418014oB);
                return;
            }
            LeakMsgRepairModelMultiInstanceExt leakMsgRepairModelMultiInstanceExt = getLeakMsgRepairModelMultiInstanceExt();
            leakMsgRepairModelMultiInstanceExt.getClass();
            if (arrayList2.size() <= i) {
                arrayList = arrayList2;
            } else {
                arrayList = new ArrayList();
                Range range5 = (Range) arrayList2.get(i2);
                int i4 = 1;
                while (true) {
                    if (i4 >= arrayList2.size()) {
                        break;
                    }
                    Range range6 = (Range) arrayList2.get(i4);
                    if (range6.start - range5.end >= 8) {
                        arrayList.add(range5);
                        if (i4 == arrayList2.size() - 1) {
                            arrayList.add(range6);
                            break;
                        } else {
                            i4++;
                            range5 = range6;
                        }
                    } else {
                        long j = range6.end;
                        long j2 = range5.start;
                        if (j - j2 >= 40) {
                            arrayList.add(new Range(j2, j));
                            if (i4 == arrayList2.size() - 1) {
                                break;
                            }
                            i4++;
                            range5 = (Range) arrayList2.get(i4);
                        } else if (i4 == arrayList2.size() - 1) {
                            arrayList.add(new Range(range5.start, range6.end));
                            break;
                        } else {
                            i4++;
                            range5 = new Range(range5.start, range6.end);
                        }
                    }
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("mergeLeakRange, leakRanges:");
                sb6.append(arrayList2);
                sb6.append(", merged:");
                sb6.append(arrayList);
                leakMsgRepairModelMultiInstanceExt.logi(StringBuilderCache.release(sb6));
            }
            this.e.LJIIIIZZ = new RangeList(arrayList);
            if (arrayList.isEmpty()) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("repairRange, empty mergedLeakRanges, cid:");
                sb7.append(this.a);
                sb7.append(", leakRanges:");
                sb7.append(arrayList2);
                loge(StringBuilderCache.release(sb7));
                arrayList.addAll(arrayList2);
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("repairRange start real, cid:");
            sb8.append(this.a);
            sb8.append(", leakRanges:");
            sb8.append(arrayList2);
            sb8.append(", mergedLeakRanges:");
            sb8.append(arrayList);
            logi(StringBuilderCache.release(sb8));
            final long jUptimeMillis = SystemClock.uptimeMillis();
            this.e.LJIIIZ = rangeListCopy;
            k3(arrayList, new InterfaceC20418014oB<Pair<Boolean, List<String>>>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.5
                @Override // X.InterfaceC20418014oB
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void onNext(Pair<Boolean, List<String>> pair) throws InterruptedException {
                    LeakMsgRepairModel.this.e.LJIILIIL = ((Boolean) pair.first).booleanValue();
                    LeakMsgRepairModel.this.e.LJIIL = pair.second.toString();
                    RangeList rangeListCopy2 = LeakMsgRepairModel.this.getLeakMsgRepairedRangeStore().get(LeakMsgRepairModel.this.a).copy();
                    List<Range> list4 = rangeListCopy2.ranges;
                    LeakMsgRepairModel.this.e.LJIIJJI = SystemClock.uptimeMillis() - jUptimeMillis;
                    LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                    leakMsgRepairModel.e.LJIIJ = rangeListCopy2;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("repairRange end, cid:");
                    sb9.append(LeakMsgRepairModel.this.a);
                    sb9.append(", before:");
                    sb9.append(rangeListCopy);
                    sb9.append(", after:");
                    sb9.append(rangeListCopy2);
                    leakMsgRepairModel.logi(StringBuilderCache.release(sb9));
                    if (!CollectionUtils.LIZ(list4)) {
                        if (list4.size() > 1) {
                            LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                            leakMsgRepairModel2.e.LJI = 2;
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("repairRange part error, cid:");
                            sb10.append(LeakMsgRepairModel.this.a);
                            leakMsgRepairModel2.loge(StringBuilderCache.release(sb10));
                            LeakMsgRepairModel.this.m3(list4.get(list4.size() - 1).end, interfaceC20418014oB);
                            return;
                        }
                        LeakMsgRepairModel leakMsgRepairModel3 = LeakMsgRepairModel.this;
                        leakMsgRepairModel3.e.LJI = 3;
                        leakMsgRepairModel3.l3(list4.get(list4.size() - 1), interfaceC20418014oB);
                        return;
                    }
                    LeakMsgRepairModel leakMsgRepairModel4 = LeakMsgRepairModel.this;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("repairRange definitely error, cid:");
                    sb11.append(LeakMsgRepairModel.this.a);
                    leakMsgRepairModel4.loge(StringBuilderCache.release(sb11));
                    LeakMsgRepairModel leakMsgRepairModel5 = LeakMsgRepairModel.this;
                    leakMsgRepairModel5.e.LJI = 4;
                    leakMsgRepairModel5.l3(null, interfaceC20418014oB);
                }
            });
            return;
        }
        if (!CollectionUtils.LIZ(list)) {
            range = list.get(0);
        } else {
            range = null;
        }
        l3(range, new InterfaceC20418014oB<Boolean>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.4
            @Override // X.InterfaceC20418014oB
            public final void onNext(Boolean bool) {
                RangeList rangeListCopy2 = LeakMsgRepairModel.this.getLeakMsgRepairedRangeStore().get(LeakMsgRepairModel.this.a).copy();
                LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("repair end, cid:");
                sb22.append(LeakMsgRepairModel.this.a);
                sb22.append(", before:");
                sb22.append(LeakMsgRepairModel.this.e.LIZJ);
                sb22.append(", after:");
                sb22.append(rangeListCopy2);
                leakMsgRepairModel.logi(StringBuilderCache.release(sb22));
                LeakMsgRepairInfo leakMsgRepairInfo = LeakMsgRepairModel.this.e;
                leakMsgRepairInfo.LIZLLL = rangeListCopy2;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                leakMsgRepairInfo.LJ = jUptimeMillis2 - leakMsgRepairModel2.e.LIZIZ;
                QmiHandler.removeMessages2(leakMsgRepairModel2.g, 1);
                IMPerfMonitor iMPerfMonitor = LeakMsgRepairModel.this.getIMPerfMonitor();
                LeakMsgRepairModel leakMsgRepairModel3 = LeakMsgRepairModel.this;
                iMPerfMonitor.S3(leakMsgRepairModel3.a, leakMsgRepairModel3.e, false);
                LeakMsgRepairModel leakMsgRepairModel4 = LeakMsgRepairModel.this;
                if (leakMsgRepairModel4.c != null) {
                    leakMsgRepairModel4.getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.4.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ITaskCallback<Pair<Boolean, List<Message>>> iTaskCallback = LeakMsgRepairModel.this.c;
                            if (iTaskCallback != null) {
                                iTaskCallback.LLIIJI(new Pair<>(Boolean.TRUE, LeakMsgRepairModel.this.d));
                            }
                        }
                    });
                }
            }
        });
    }

    /* renamed from: com.bytedance.im.core.model.LeakMsgRepairModel$12, reason: invalid class name */
    public class AnonymousClass12 implements InterfaceC20418014oB<Boolean> {
        public final /* synthetic */ boolean LIZ;
        public final /* synthetic */ List LIZIZ;
        public final /* synthetic */ InterfaceC20418014oB LIZJ;

        @Override // X.InterfaceC20418014oB
        public final void onNext(Boolean bool) {
            if (!this.LIZ) {
                LeakMsgRepairModel.this.e.LJFF = false;
            }
            LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("repairByRange end, cid:");
            sb.append(LeakMsgRepairModel.this.a);
            sb.append(", infoList:");
            sb.append(this.LIZIZ);
            leakMsgRepairModel.logi(StringBuilderCache.release(sb));
            this.LIZJ.onNext(new Pair(Boolean.valueOf(this.LIZ), this.LIZIZ));
        }

        public AnonymousClass12(boolean z, List list, InterfaceC20418014oB interfaceC20418014oB) {
            this.LIZ = z;
            this.LIZIZ = list;
            this.LIZJ = interfaceC20418014oB;
        }
    }

    public static List h3(List list) {
        ArrayList arrayList = new ArrayList();
        for (long jLongValue = ((Long) list.get(0)).longValue(); jLongValue <= ((Long) list.get(list.size() - 1)).longValue(); jLongValue++) {
            if (!list.contains(Long.valueOf(jLongValue)) && !arrayList.contains(Long.valueOf(jLongValue))) {
                arrayList.add(Long.valueOf(jLongValue));
            }
        }
        return arrayList;
    }

    public final void i3(InterfaceC20418014oB<Boolean> interfaceC20418014oB) throws InterruptedException {
        long jLongValue = ((Long) executeReadBlock("fullRepairDB.getMaxIndexV2", DbType.MSG, DbExePriority.NORMAL, -1L, new ITaskRunnable() { // from class: X.14oA
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeakMsgRepairModel leakMsgRepairModel = this.a;
                return Long.valueOf(leakMsgRepairModel.getIMMsgDaoDelegate().getMaxIndexV2(leakMsgRepairModel.a));
            }
        })).longValue();
        long baseMsgIndexV2 = getSPUtils().getBaseMsgIndexV2();
        this.e.getClass();
        LeakMsgRepairInfo leakMsgRepairInfo = this.e;
        leakMsgRepairInfo.LJIILL = jLongValue;
        leakMsgRepairInfo.LJIILLIIL = baseMsgIndexV2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fullRepairDB start, cid:");
        sb.append(this.a);
        sb.append(", maxIndex:");
        sb.append(jLongValue);
        sb.append(", baseIndex:");
        sb.append(baseMsgIndexV2);
        logi(StringBuilderCache.release(sb));
        getLeakMsgRepairedRangeStore().update(this.a, new RangeList(new ArrayList()));
        if (jLongValue <= baseMsgIndexV2) {
            this.e.LJIILJJIL = 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fullRepairDB end, no bigger index, cid:");
            sb2.append(this.a);
            logi(StringBuilderCache.release(sb2));
            if (jLongValue == baseMsgIndexV2) {
                getLeakMsgRepairModelMultiInstanceExt().h3(this.a, new Range(jLongValue, jLongValue));
            }
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        this.e.LJIILJJIL = 2;
        n3(jLongValue, interfaceC20418014oB);
    }

    public final <T> void g3(final InterfaceC20418014oB<T> interfaceC20418014oB, final T t2) {
        this.b.getExecutor(this.imSdkContext).execute(new Runnable(this) { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC20418014oB.onNext(t2);
            }
        });
    }

    public LeakMsgRepairModel(IMSdkContext iMSdkContext, String str) {
        super(iMSdkContext);
        this.d = new ArrayList();
        this.e = new LeakMsgRepairInfo();
        this.f = false;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.1
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message message) {
                try {
                    StackCarrier.replay(message);
                    QmiHandler.removeMessages2(this, 1);
                    IMPerfMonitor iMPerfMonitor = LeakMsgRepairModel.this.getIMPerfMonitor();
                    LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                    iMPerfMonitor.S3(leakMsgRepairModel.a, leakMsgRepairModel.e, true);
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LeakMsgRepairModel_<init>_mTimeoutHandler");
        this.g = transmitHandler;
        this.a = str;
        this.f = ImSdkLoadOlderMsgWithLeakAB.LIZ(iMSdkContext);
    }

    public final void l3(final Range range, final InterfaceC20418014oB<Boolean> interfaceC20418014oB) throws InterruptedException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repairDB start, cid:");
        sb.append(this.a);
        sb.append(", repairedRange:");
        sb.append(range);
        logi(StringBuilderCache.release(sb));
        this.e.LJIJ = range;
        if (range == null) {
            i3(interfaceC20418014oB);
        } else if (!range.isValid()) {
            this.e.LJIIZILJ = true;
            i3(interfaceC20418014oB);
        } else {
            this.e.LJIILJJIL = 3;
            m3(range.end, new InterfaceC20418014oB<Boolean>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.6
                @Override // X.InterfaceC20418014oB
                public final void onNext(Boolean bool) throws InterruptedException {
                    LeakMsgRepairModel.this.n3(range.start, interfaceC20418014oB);
                }
            });
        }
    }

    public final void k3(List<Range> list, final InterfaceC20418014oB<Pair<Boolean, List<String>>> interfaceC20418014oB) throws InterruptedException {
        ArrayList arrayList = new ArrayList();
        if (CollectionUtils.LIZ(list)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("repairByRange, cid:");
            sb.append(this.a);
            sb.append(", invalid ranges:");
            sb.append(list);
            loge(StringBuilderCache.release(sb));
            arrayList.add("repairByRange invalid ranges");
            interfaceC20418014oB.onNext(new Pair<>(Boolean.FALSE, arrayList));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("repairByRange start, cid:");
        sb2.append(this.a);
        sb2.append(", ranges:");
        sb2.append(list);
        logi(StringBuilderCache.release(sb2));
        final int size = list.size();
        final CountDownLatch countDownLatch = new CountDownLatch(size);
        int[] iArr = {0};
        boolean[] zArr = new boolean[1];
        final boolean zLIZ = ImSdkLoadOlderMsgWithLeakAB.LIZ(this.imSdkContext);
        int i = 0;
        while (i < size) {
            final Range range = list.get(i);
            final boolean[] zArr2 = zArr;
            final int[] iArr2 = iArr;
            final ArrayList arrayList2 = arrayList;
            new LoadMsgByIndexV2RangeHandler(this.imSdkContext, new IRequestListener<LoadMsgByIndexV2RangeResult>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.11
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    int[] iArr3 = iArr2;
                    iArr3[0] = iArr3[0] + 1;
                    zArr2[0] = false;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(range.toString());
                    sb3.append(Constants.COLON_SEPARATOR);
                    sb3.append(iMError);
                    String strRelease = StringBuilderCache.release(sb3);
                    LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("repairByRange onFailure, cid:");
                    sb4.append(LeakMsgRepairModel.this.a);
                    sb4.append(", info:");
                    sb4.append(strRelease);
                    leakMsgRepairModel.loge(StringBuilderCache.release(sb4));
                    arrayList2.add(strRelease);
                    LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                    if (leakMsgRepairModel2.b == null) {
                        countDownLatch.countDown();
                        return;
                    }
                    if (iArr2[0] < size) {
                        return;
                    }
                    boolean z = zArr2[0];
                    List list2 = arrayList2;
                    InterfaceC20418014oB interfaceC20418014oB2 = interfaceC20418014oB;
                    leakMsgRepairModel2.getClass();
                    leakMsgRepairModel2.g3(leakMsgRepairModel2.new AnonymousClass12(z, list2, interfaceC20418014oB2), Boolean.TRUE);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
                    LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult2 = loadMsgByIndexV2RangeResult;
                    int[] iArr3 = iArr2;
                    iArr3[0] = iArr3[0] + 1;
                    zArr2[0] = loadMsgByIndexV2RangeResult2.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(range);
                    sb3.append(Constants.COLON_SEPARATOR);
                    sb3.append(loadMsgByIndexV2RangeResult2);
                    String strRelease = StringBuilderCache.release(sb3);
                    LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("repairByRange onSuccess, cid:");
                    sb4.append(LeakMsgRepairModel.this.a);
                    sb4.append(", info:");
                    sb4.append(strRelease);
                    leakMsgRepairModel.logi(StringBuilderCache.release(sb4));
                    arrayList2.add(strRelease);
                    ((ArrayList) LeakMsgRepairModel.this.d).addAll(loadMsgByIndexV2RangeResult2.LJFF);
                    if (!zLIZ) {
                        if (loadMsgByIndexV2RangeResult2.LIZIZ) {
                            LeakMsgRepairModel.this.getLeakMsgRepairModelMultiInstanceExt().h3(LeakMsgRepairModel.this.a, range);
                        }
                    } else if (loadMsgByIndexV2RangeResult2.LJ.isValid()) {
                        LeakMsgRepairModel.this.getLeakMsgRepairModelMultiInstanceExt().h3(LeakMsgRepairModel.this.a, loadMsgByIndexV2RangeResult2.LJ);
                    }
                    if (zLIZ || !LeakMsgRepairModel.this.getIMClient().getOptions().continueConfirmConfig.LIZ()) {
                        LeakMsgRepairModel.this.getObserverUtils().n3(LeakMsgRepairModel.this.a, loadMsgByIndexV2RangeResult2.LJFF);
                    }
                    LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                    if (leakMsgRepairModel2.b == null) {
                        countDownLatch.countDown();
                    } else {
                        if (iArr2[0] < size) {
                            return;
                        }
                        leakMsgRepairModel2.g3(leakMsgRepairModel2.new AnonymousClass12(zArr2[0], arrayList2, interfaceC20418014oB), Boolean.TRUE);
                    }
                }
            }).H3(1, range.start, range.end, this.a);
            i++;
            arrayList = arrayList;
            zArr = zArr2;
            iArr = iArr2;
        }
        if (this.b == null) {
            try {
                countDownLatch.await(120000L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.lea2", "rep1bran", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("repairByRange await interrupt, cid:");
                sb3.append(this.a);
                loge(StringBuilderCache.release(sb3), e);
            }
            new AnonymousClass12(zArr[0], arrayList, interfaceC20418014oB).onNext(Boolean.TRUE);
        }
    }

    public final void m3(final long j, final InterfaceC20418014oB<Boolean> interfaceC20418014oB) throws InterruptedException {
        DbType dbType = DbType.MSG;
        DbExePriority dbExePriority = DbExePriority.NORMAL;
        final long jLongValue = ((Long) executeReadBlock("repairDBNewer.getMaxIndexV2", dbType, dbExePriority, -1L, new ITaskRunnable() { // from class: X.14o7
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeakMsgRepairModel leakMsgRepairModel = this.a;
                return Long.valueOf(leakMsgRepairModel.getIMMsgDaoDelegate().getMaxIndexV2(leakMsgRepairModel.a));
            }
        })).longValue();
        long baseMsgIndexV2 = getSPUtils().getBaseMsgIndexV2();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repairDBNewer start, cid:");
        sb.append(this.a);
        sb.append(", maxIndex:");
        sb.append(jLongValue);
        sb.append(", baseIndex:");
        sb.append(baseMsgIndexV2);
        sb.append(", startIndex:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        this.e.LJJIJIIJI = j;
        if (jLongValue <= baseMsgIndexV2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("repairDBNewer end, no bigger index, cid:");
            sb2.append(this.a);
            logi(StringBuilderCache.release(sb2));
            this.e.LJJIJ = 1;
            if (jLongValue == baseMsgIndexV2) {
                getLeakMsgRepairModelMultiInstanceExt().h3(this.a, new Range(jLongValue, jLongValue));
            }
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        if (j >= jLongValue) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("repairDBNewer end, reach max, cid:");
            sb3.append(this.a);
            logi(StringBuilderCache.release(sb3));
            this.e.LJJIJ = 2;
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        List list = (List) executeReadBlock("repairDBNewer.getIndexV2ListByRange", dbType, dbExePriority, new ArrayList(0), new ITaskRunnable() { // from class: X.14o8
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeakMsgRepairModel leakMsgRepairModel = this.a;
                return leakMsgRepairModel.getIMMsgDaoDelegate().getIndexV2ListByRange(leakMsgRepairModel.a, new Range(j, jLongValue));
            }
        });
        if (CollectionUtils.LIZ(list)) {
            this.e.LJJIJ = 3;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("repairDBNewer error indexList empty, cid:");
            sb4.append(this.a);
            loge(StringBuilderCache.release(sb4));
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        RangeList rangeListCopy = getLeakMsgRepairedRangeStore().get(this.a).copy();
        if (rangeListCopy.check(j) && !list.contains(Long.valueOf(j))) {
            list.add(0, Long.valueOf(j));
        }
        this.e.LJJIJL = rangeListCopy;
        List<Long> listH3 = h3(list);
        if (((ArrayList) listH3).isEmpty()) {
            this.e.LJJIJ = 7;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("repairDBNewer leakIndexList empty, cid:");
            sb5.append(this.a);
            logi(StringBuilderCache.release(sb5));
            getLeakMsgRepairModelMultiInstanceExt().h3(this.a, new Range(j, jLongValue));
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        List<Range> listG3 = getLeakMsgRepairModelMultiInstanceExt().g3(listH3);
        getLeakMsgRepairModelMultiInstanceExt().j3(this.a, new Range(j + 1, jLongValue - 1), listG3);
        LeakMsgRepairInfo leakMsgRepairInfo = this.e;
        leakMsgRepairInfo.LJJIJIIJIL = listH3;
        leakMsgRepairInfo.LJJIJIL = new RangeList(listG3);
        if (((ArrayList) listG3).isEmpty()) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("repairDBNewer error leakRange empty, cid:");
            sb6.append(this.a);
            sb6.append(", leakIndexList:");
            sb6.append(listH3);
            loge(StringBuilderCache.release(sb6));
            this.e.LJJIJ = 4;
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("repairDBNewer start real, cid:");
        sb7.append(this.a);
        logi(StringBuilderCache.release(sb7));
        final long jUptimeMillis = SystemClock.uptimeMillis();
        k3(listG3, new InterfaceC20418014oB<Pair<Boolean, List<String>>>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.10
            @Override // X.InterfaceC20418014oB
            public final void onNext(Pair<Boolean, List<String>> pair) {
                int i;
                Pair<Boolean, List<String>> pair2 = pair;
                LeakMsgRepairInfo leakMsgRepairInfo2 = LeakMsgRepairModel.this.e;
                if (((Boolean) pair2.first).booleanValue()) {
                    i = 5;
                } else {
                    i = 6;
                }
                leakMsgRepairInfo2.LJJIJ = i;
                LeakMsgRepairModel.this.e.LJJIZ = pair2.second.toString();
                LeakMsgRepairModel.this.e.LJJIL = SystemClock.uptimeMillis() - jUptimeMillis;
                LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                leakMsgRepairModel.e.LJJIJLIJ = leakMsgRepairModel.getLeakMsgRepairedRangeStore().get(LeakMsgRepairModel.this.a).copy();
                LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("repairDBNewer end, cid:");
                sb8.append(LeakMsgRepairModel.this.a);
                sb8.append(", before:");
                sb8.append(LeakMsgRepairModel.this.e.LJJIJL);
                sb8.append(", after:");
                sb8.append(LeakMsgRepairModel.this.e.LJJIJLIJ);
                leakMsgRepairModel2.logi(StringBuilderCache.release(sb8));
                interfaceC20418014oB.onNext(Boolean.TRUE);
            }
        });
    }

    public final void n3(final long j, final InterfaceC20418014oB<Boolean> interfaceC20418014oB) throws InterruptedException {
        final long baseMsgIndexV2 = getSPUtils().getBaseMsgIndexV2();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repairDBOlder start, cid:");
        sb.append(this.a);
        sb.append(", startIndex:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        this.e.LJIJJ = j;
        if (j <= baseMsgIndexV2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("repairDBOlder end, reach base, cid:");
            sb2.append(this.a);
            sb2.append(", baseIndex:");
            sb2.append(baseMsgIndexV2);
            sb2.append(", startIndex:");
            sb2.append(j);
            logi(StringBuilderCache.release(sb2));
            this.e.LJIJI = 1;
            if (j == baseMsgIndexV2) {
                getLeakMsgRepairModelMultiInstanceExt().h3(this.a, new Range(j, j));
            }
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        List list = (List) executeReadBlock("repairDBOlder.getIndexV2ListByRange", DbType.MSG, DbExePriority.NORMAL, new ArrayList(0), new ITaskRunnable() { // from class: X.14o9
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeakMsgRepairModel leakMsgRepairModel = this.a;
                return leakMsgRepairModel.getIMMsgDaoDelegate().getIndexV2ListByRange(leakMsgRepairModel.a, new Range(baseMsgIndexV2, j));
            }
        });
        if (CollectionUtils.LIZ(list)) {
            this.e.LJIJI = 2;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("repairDBOlder error indexList empty, cid:");
            sb3.append(this.a);
            loge(StringBuilderCache.release(sb3));
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        RangeList rangeListCopy = getLeakMsgRepairedRangeStore().get(this.a).copy();
        if (rangeListCopy.check(j) && !list.contains(Long.valueOf(j))) {
            list.add(Long.valueOf(j));
        }
        this.e.LJJ = rangeListCopy;
        final long jLongValue = ((Long) list.get(0)).longValue();
        List<Long> listH3 = h3(list);
        if (((ArrayList) listH3).isEmpty()) {
            this.e.LJIJI = 6;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("repairDBOlder leakIndexList empty, cid:");
            sb4.append(this.a);
            logi(StringBuilderCache.release(sb4));
            getLeakMsgRepairModelMultiInstanceExt().h3(this.a, new Range(jLongValue, j));
            o3(jLongValue, interfaceC20418014oB);
            return;
        }
        List<Range> listG3 = getLeakMsgRepairModelMultiInstanceExt().g3(listH3);
        getLeakMsgRepairModelMultiInstanceExt().j3(this.a, new Range(jLongValue + 1, j - 1), listG3);
        LeakMsgRepairInfo leakMsgRepairInfo = this.e;
        leakMsgRepairInfo.LJIJJLI = listH3;
        leakMsgRepairInfo.LJIL = new RangeList(listG3);
        if (((ArrayList) listG3).isEmpty()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("repairDBOlder error leakRange empty, cid:");
            sb5.append(this.a);
            sb5.append(", leakIndexList:");
            sb5.append(listH3);
            loge(StringBuilderCache.release(sb5));
            this.e.LJIJI = 3;
            o3(jLongValue, interfaceC20418014oB);
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("repairDBOlder start real, cid:");
        sb6.append(this.a);
        sb6.append(", leakRanges:");
        sb6.append(listG3);
        logi(StringBuilderCache.release(sb6));
        final long jUptimeMillis = SystemClock.uptimeMillis();
        k3(listG3, new InterfaceC20418014oB<Pair<Boolean, List<String>>>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.7
            @Override // X.InterfaceC20418014oB
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final void onNext(Pair<Boolean, List<String>> pair) throws InterruptedException {
                int i;
                LeakMsgRepairModel.this.e.LJJII = pair.second.toString();
                LeakMsgRepairInfo leakMsgRepairInfo2 = LeakMsgRepairModel.this.e;
                if (((Boolean) pair.first).booleanValue()) {
                    i = 4;
                } else {
                    i = 5;
                }
                leakMsgRepairInfo2.LJIJI = i;
                LeakMsgRepairModel.this.e.LJJIFFI = SystemClock.uptimeMillis() - jUptimeMillis;
                LeakMsgRepairModel.this.o3(jLongValue, new InterfaceC20418014oB<Boolean>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.7.1
                    @Override // X.InterfaceC20418014oB
                    public final void onNext(Boolean bool) {
                        LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                        leakMsgRepairModel.e.LJJI = leakMsgRepairModel.getLeakMsgRepairedRangeStore().get(LeakMsgRepairModel.this.a).copy();
                        LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("repairDBOlder end, cid:");
                        sb7.append(LeakMsgRepairModel.this.a);
                        sb7.append(", before:");
                        sb7.append(LeakMsgRepairModel.this.e.LJJ);
                        sb7.append(", after:");
                        sb7.append(LeakMsgRepairModel.this.e.LJJI);
                        leakMsgRepairModel2.logi(StringBuilderCache.release(sb7));
                        interfaceC20418014oB.onNext(Boolean.TRUE);
                    }
                });
            }
        });
    }

    public final void o3(final long j, final InterfaceC20418014oB<Boolean> interfaceC20418014oB) throws InterruptedException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repairDBOlderToBase start, cid:");
        sb.append(this.a);
        sb.append(", startIndex:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        long baseMsgIndexV2 = getSPUtils().getBaseMsgIndexV2();
        LeakMsgRepairInfo leakMsgRepairInfo = this.e;
        leakMsgRepairInfo.LJJIIJ = j;
        if (j <= baseMsgIndexV2) {
            leakMsgRepairInfo.LJJIII = 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("repairDBOlderToBase end, reach base, cid:");
            sb2.append(this.a);
            sb2.append(", startIndex:");
            sb2.append(j);
            sb2.append(", baseIndex:");
            sb2.append(baseMsgIndexV2);
            logi(StringBuilderCache.release(sb2));
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        long jLongValue = ((Long) executeReadBlock("repairDBOlderToBase", DbType.MSG, DbExePriority.NORMAL, -1L, new ITaskRunnable() { // from class: X.14o6
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LeakMsgRepairModel leakMsgRepairModel = this.a;
                return Long.valueOf(leakMsgRepairModel.getIMMsgDaoDelegate().getIndexByIndexV2(leakMsgRepairModel.a, j));
            }
        })).longValue();
        if (jLongValue <= 0) {
            this.e.LJJIII = 3;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("repairDBOlderToBase end, no indexV1, cid:");
            sb3.append(this.a);
            sb3.append(", startIndex:");
            sb3.append(j);
            loge(StringBuilderCache.release(sb3));
            interfaceC20418014oB.onNext(Boolean.TRUE);
            return;
        }
        LeakMsgRepairInfo leakMsgRepairInfo2 = this.e;
        leakMsgRepairInfo2.LJJIII = 4;
        leakMsgRepairInfo2.LJJIIZ = getLeakMsgRepairedRangeStore().get(this.a);
        final long jUptimeMillis = SystemClock.uptimeMillis();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final boolean[] zArr = new boolean[1];
        new LeakMsgRepairToOldHandler(this.imSdkContext, new IRequestListener<LeakMsgRepairToOldInfo>() { // from class: com.bytedance.im.core.model.LeakMsgRepairModel.8
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("repairDBOlderToBase onFailure, cid:");
                sb4.append(LeakMsgRepairModel.this.a);
                sb4.append(", error:");
                sb4.append(iMError);
                leakMsgRepairModel.loge(StringBuilderCache.release(sb4));
                zArr[0] = false;
                LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                if (leakMsgRepairModel2.b == null) {
                    countDownLatch.countDown();
                } else {
                    leakMsgRepairModel2.g3(leakMsgRepairModel2.new AnonymousClass9(false, jUptimeMillis, interfaceC20418014oB), Boolean.TRUE);
                }
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(LeakMsgRepairToOldInfo leakMsgRepairToOldInfo) {
                boolean z;
                LeakMsgRepairToOldInfo leakMsgRepairToOldInfo2 = leakMsgRepairToOldInfo;
                LeakMsgRepairModel leakMsgRepairModel = LeakMsgRepairModel.this;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("repairDBOlderToBase onSuccess, cid:");
                sb4.append(LeakMsgRepairModel.this.a);
                sb4.append(", result:");
                sb4.append(leakMsgRepairToOldInfo2);
                leakMsgRepairModel.logi(StringBuilderCache.release(sb4));
                LeakMsgRepairModel leakMsgRepairModel2 = LeakMsgRepairModel.this;
                leakMsgRepairModel2.e.LJJIIJZLJL = leakMsgRepairToOldInfo2;
                boolean[] zArr2 = zArr;
                if (leakMsgRepairToOldInfo2 != null && leakMsgRepairToOldInfo2.LIZ) {
                    z = true;
                } else {
                    z = false;
                }
                zArr2[0] = z;
                if (leakMsgRepairModel2.b == null) {
                    countDownLatch.countDown();
                } else {
                    leakMsgRepairModel2.g3(leakMsgRepairModel2.new AnonymousClass9(z, jUptimeMillis, interfaceC20418014oB), Boolean.TRUE);
                }
            }
        }).G3(jLongValue, this.a);
        if (this.b == null) {
            try {
                countDownLatch.await(120000L, TimeUnit.MILLISECONDS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.lea2", "rep1dbold1tbas", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("repairDBOlderToBase interrupt, cid:");
                sb4.append(this.a);
                loge(StringBuilderCache.release(sb4), e);
            }
            new AnonymousClass9(zArr[0], jUptimeMillis, interfaceC20418014oB).onNext(Boolean.TRUE);
        }
    }
}
