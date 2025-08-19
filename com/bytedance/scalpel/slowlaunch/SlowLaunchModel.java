package com.bytedance.scalpel.slowlaunch;

import X.C1273260j85;
import X.C1274920jAl;
import X.InterfaceC1273300j89;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfcollector.ScalpelBinderPerfCollector;
import com.bytedance.libcore.perfcollector.ScalpelBlockGcCollector;
import com.bytedance.libcore.perfcollector.ScalpelIoPerfCollector;
import com.bytedance.libcore.perfcollector.ScalpelLockPerfCollector;
import com.bytedance.libcore.perfcollector.ScalpelRunnablePerfCollector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.protos.CustomInfo;
import com.bytedance.scalpel.protos.LaunchBusinessInfo;
import com.bytedance.scalpel.protos.LaunchStepInfo;
import com.bytedance.scalpel.protos.PerfData;
import com.bytedance.scalpel.protos.PerfDataRequest;
import com.bytedance.scalpel.protos.PerformanceInfo;
import com.bytedance.scalpel.protos.SlowLaunch;
import com.bytedance.scalpel.protos.TaskInfo;
import com.bytedance.scalpel.protos.TimeInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class SlowLaunchModel {
    public Long LIZ;
    public Long LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(254));
    public final SlowLaunchBusiness LIZLLL = new SlowLaunchBusiness();
    public final SlowLaunchPerformance LJ = new SlowLaunchPerformance();

    public final void LIZJ() {
        Long lValueOf = Long.valueOf(SystemClock.uptimeMillis());
        this.LIZIZ = lValueOf;
        if (this.LIZ != null && lValueOf != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.LJ.LJFF.getValue();
            ScalpelIoPerfCollector scalpelIoPerfCollector = ScalpelIoPerfCollector.LIZIZ;
            Long l = this.LIZ;
            Intrinsics.checkNotNull(l);
            long jLongValue = l.longValue();
            Long l2 = this.LIZIZ;
            Intrinsics.checkNotNull(l2);
            long jLongValue2 = l2.longValue();
            scalpelIoPerfCollector.getClass();
            copyOnWriteArrayList.addAll(ScalpelIoPerfCollector.LJFF(jLongValue, jLongValue2));
        }
    }

    public static void LIZIZ() {
        long jLaunchTime = SAppContext.LIZ.launchTime();
        try {
            String strLIZ = C1273260j85.LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) strLIZ);
                sb.append('/');
                sb.append(jLaunchTime);
                File file = new File(StringBuilderCache.release(sb), "data.txt");
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.rec.ProbeLocalFileManager", "deleteProbeData", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZ() {
        ((CopyOnWriteArrayList) this.LIZJ.getValue()).clear();
        SlowLaunchBusiness slowLaunchBusiness = this.LIZLLL;
        slowLaunchBusiness.LIZ().clear();
        ((CopyOnWriteArrayList) slowLaunchBusiness.LIZIZ.getValue()).clear();
        SlowLaunchPerformance slowLaunchPerformance = this.LJ;
        ((CopyOnWriteArrayList) slowLaunchPerformance.LIZ.getValue()).clear();
        slowLaunchPerformance.LIZ().clear();
        ((CopyOnWriteArrayList) slowLaunchPerformance.LIZJ.getValue()).clear();
        ((CopyOnWriteArrayList) slowLaunchPerformance.LIZLLL.getValue()).clear();
        ((CopyOnWriteArrayList) slowLaunchPerformance.LJ.getValue()).clear();
        ((CopyOnWriteArrayList) slowLaunchPerformance.LJFF.getValue()).clear();
    }

    public final void LIZLLL(boolean z) {
        SAppContext sAppContext = SAppContext.LIZ;
        Throwable th = null;
        byte[] data = LJ(sAppContext.LIZLLL(), z, null).LIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            String strLIZ = C1273260j85.LIZ();
            if (strLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append('/');
                sb.append(sAppContext.launchTime());
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    file.mkdirs();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "data.txt"));
                try {
                    fileOutputStream.write(data);
                    CloseableKt.closeFinally(fileOutputStream, null);
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.lib.rec.ProbeLocalFileManager", "saveProbeDataFile", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        throw th2;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th2;
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.rec.ProbeLocalFileManager", "saveProbeDataFile", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1274920jAl LJ(long j, boolean z, InterfaceC1273300j89 interfaceC1273300j89) {
        String str;
        if (this.LIZ == null) {
            this.LIZ = Long.valueOf(SystemClock.uptimeMillis());
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = Long.valueOf(SystemClock.uptimeMillis());
        }
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.LJ.LIZLLL.getValue();
        ScalpelBinderPerfCollector scalpelBinderPerfCollector = ScalpelBinderPerfCollector.LIZIZ;
        Long l = this.LIZ;
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        Long l2 = this.LIZIZ;
        Intrinsics.checkNotNull(l2);
        long jLongValue2 = l2.longValue();
        scalpelBinderPerfCollector.getClass();
        copyOnWriteArrayList.addAllAbsent(ScalpelBinderPerfCollector.LJI(jLongValue, jLongValue2));
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) this.LJ.LJ.getValue();
        ScalpelLockPerfCollector scalpelLockPerfCollector = ScalpelLockPerfCollector.LIZIZ;
        Long l3 = this.LIZ;
        Intrinsics.checkNotNull(l3);
        long jLongValue3 = l3.longValue();
        Long l4 = this.LIZIZ;
        Intrinsics.checkNotNull(l4);
        long jLongValue4 = l4.longValue();
        scalpelLockPerfCollector.getClass();
        copyOnWriteArrayList2.addAll(ScalpelLockPerfCollector.LJFF(jLongValue3, jLongValue4));
        CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) this.LJ.LJFF.getValue();
        ScalpelIoPerfCollector scalpelIoPerfCollector = ScalpelIoPerfCollector.LIZIZ;
        Long l5 = this.LIZ;
        Intrinsics.checkNotNull(l5);
        long jLongValue5 = l5.longValue();
        Long l6 = this.LIZIZ;
        Intrinsics.checkNotNull(l6);
        long jLongValue6 = l6.longValue();
        scalpelIoPerfCollector.getClass();
        copyOnWriteArrayList3.addAll(ScalpelIoPerfCollector.LJFF(jLongValue5, jLongValue6));
        CopyOnWriteArrayList copyOnWriteArrayList4 = (CopyOnWriteArrayList) this.LJ.LIZ.getValue();
        ScalpelBlockGcCollector scalpelBlockGcCollector = ScalpelBlockGcCollector.LIZIZ;
        Long l7 = this.LIZ;
        Intrinsics.checkNotNull(l7);
        long jLongValue7 = l7.longValue();
        Long l8 = this.LIZIZ;
        Intrinsics.checkNotNull(l8);
        long jLongValue8 = l8.longValue();
        scalpelBlockGcCollector.getClass();
        copyOnWriteArrayList4.addAll(ScalpelBlockGcCollector.LJFF(jLongValue7, jLongValue8));
        CopyOnWriteArrayList copyOnWriteArrayList5 = (CopyOnWriteArrayList) this.LJ.LIZJ.getValue();
        ScalpelRunnablePerfCollector scalpelRunnablePerfCollector = ScalpelRunnablePerfCollector.LIZIZ;
        Long l9 = this.LIZ;
        Intrinsics.checkNotNull(l9);
        long jLongValue9 = l9.longValue();
        Long l10 = this.LIZIZ;
        Intrinsics.checkNotNull(l10);
        long jLongValue10 = l10.longValue();
        scalpelRunnablePerfCollector.getClass();
        copyOnWriteArrayList5.addAll(ScalpelRunnablePerfCollector.LJFF(jLongValue9, jLongValue10));
        long jLaunchTime = SAppContext.LIZ.launchTime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SlowLaunch.Builder builder = new SlowLaunch.Builder();
        builder.launch_time = Long.valueOf(jLaunchTime);
        Long l11 = this.LIZ;
        Intrinsics.checkNotNull(l11);
        builder.launch_up_time = l11;
        builder.time_cost = Long.valueOf(jCurrentTimeMillis - jLaunchTime);
        builder.stacks.addAll((CopyOnWriteArrayList) this.LIZJ.getValue());
        long jUptimeMillis = SystemClock.uptimeMillis();
        LaunchBusinessInfo.Builder builder2 = new LaunchBusinessInfo.Builder();
        Set<Map.Entry<String, LaunchStepInfo>> setEntrySet = this.LIZLLL.LIZ().entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "slowLaunchBusiness.launchStepInfoMap.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            TimeInfo timeInfo = ((LaunchStepInfo) entry.getValue()).timeInfo;
            if (timeInfo.endCpuTime == null || timeInfo.endWallTime == null) {
                timeInfo.endWallTime = Long.valueOf(jUptimeMillis);
                long jLongValue11 = timeInfo.startCpuTime.longValue();
                Long l12 = timeInfo.startWallTime;
                Intrinsics.checkNotNullExpressionValue(l12, "it.startWallTime");
                timeInfo.endCpuTime = Long.valueOf(jLongValue11 + (jUptimeMillis - l12.longValue()));
            }
            builder2.launch_step_info.add(entry.getValue());
        }
        Iterator it2 = ((CopyOnWriteArrayList) this.LIZLLL.LIZIZ.getValue()).iterator();
        while (it2.hasNext()) {
            TaskInfo taskInfo = (TaskInfo) it2.next();
            TimeInfo timeInfo2 = taskInfo.timeInfo;
            if (timeInfo2.endCpuTime == null || timeInfo2.endWallTime == null) {
                timeInfo2.endWallTime = Long.valueOf(jUptimeMillis);
                long jLongValue12 = timeInfo2.startCpuTime.longValue();
                Long l13 = timeInfo2.startWallTime;
                Intrinsics.checkNotNullExpressionValue(l13, "it.startWallTime");
                timeInfo2.endCpuTime = Long.valueOf(jLongValue12 + (jUptimeMillis - l13.longValue()));
            }
            builder2.launch_task_info.add(taskInfo);
        }
        builder.launch_business_info = builder2.build();
        PerformanceInfo.Builder builder3 = new PerformanceInfo.Builder();
        builder3.gc_record_list.addAll((CopyOnWriteArrayList) this.LJ.LIZ.getValue());
        builder3.msg_info_list.addAll(this.LJ.LIZ());
        builder3.runnable_info_list.addAll((CopyOnWriteArrayList) this.LJ.LIZJ.getValue());
        builder3.binder_info_list.addAll((CopyOnWriteArrayList) this.LJ.LIZLLL.getValue());
        builder3.lock_info_list.addAll((CopyOnWriteArrayList) this.LJ.LJ.getValue());
        builder3.io_info_list.addAll((CopyOnWriteArrayList) this.LJ.LJFF.getValue());
        builder.launch_performance_info = builder3.build();
        CustomInfo.Builder builder4 = new CustomInfo.Builder();
        builder4.title = "from_simple_monitor";
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder4.body = str;
        builder.custom_list = CollectionsKt__CollectionsJVMKt.listOf(builder4.build());
        SAppContext.LIZ.isDebug();
        PerfData.Builder builder5 = new PerfData.Builder();
        builder5.timestamp = Long.valueOf(jCurrentTimeMillis);
        builder5.data_type = Integer.valueOf(PerfInfoType.TypeSlowLaunch.getValue());
        ByteString.Companion companion = ByteString.Companion;
        byte[] bArrEncode = builder.build().encode();
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "slowLaunchBuilder.build().encode()");
        builder5.data = ByteString.Companion.of$default(companion, bArrEncode, 0, 0, 3, null);
        PerfData perfDataBuild = builder5.build();
        PerfDataRequest.Builder builder6 = new PerfDataRequest.Builder();
        builder6.build_time = Long.valueOf(j);
        builder6.datas.add(perfDataBuild);
        PerfDataRequest perfDataRequest = builder6.build();
        Intrinsics.checkNotNullExpressionValue(perfDataRequest, "perfDataRequest");
        return new C1274920jAl(perfDataRequest, interfaceC1273300j89);
    }
}
