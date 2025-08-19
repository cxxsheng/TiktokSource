package com.bytedance.scalpel.slowlaunch;

import X.C0ITO;
import X.C1273020j7h;
import X.C1273100j7p;
import X.C1273890j96;
import X.C1273910j98;
import X.C1274530jA8;
import X.C1274660jAL;
import X.InterfaceC1273250j84;
import X.InterfaceC1273920j99;
import Y.ARunnableS17S0110000_27;
import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigManager;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.bytedance.libcore.runnable.ScalpelRunnableCollector;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.protos.LaunchStepInfo;
import com.bytedance.scalpel.protos.MsgInfo;
import com.bytedance.scalpel.protos.TimeInfo;
import com.bytedance.scalpel.slowlaunch.WeightSlowLaunch;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.launch.ScalpelSlowLaunchConfig;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class WeightSlowLaunch extends C1273020j7h {
    public volatile boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(262));
    public String LJ = "empty";
    public final C1274660jAL LJFF = new InterfaceC1273920j99() { // from class: X.0jAL
        @Override // X.InterfaceC1273920j99
        public final void LIZJ(long j, long j2, String str) {
        }

        @Override // X.InterfaceC1273920j99
        public final void LIZIZ(String str) {
            WeightSlowLaunch weightSlowLaunch = this.LIZ;
            if (str == null) {
                str = "empty";
            }
            weightSlowLaunch.LJ = str;
        }

        @Override // X.InterfaceC1273920j99
        public final void LIZ(long j, long j2, long j3, long j4) {
            if (this.LIZ.LJII().LJ.LIZ().size() < 100) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                CopyOnWriteArrayList<MsgInfo> copyOnWriteArrayListLIZ = this.LIZ.LJII().LJ.LIZ();
                MsgInfo.Builder builder = new MsgInfo.Builder();
                builder.name = this.LIZ.LJ;
                builder.what = -1;
                TimeInfo.Builder builder2 = new TimeInfo.Builder();
                builder2.start_cpu_time = Long.valueOf(j2);
                builder2.end_cpu_time = Long.valueOf(j4);
                builder2.start_wall_time = Long.valueOf(jUptimeMillis - (j3 - j));
                builder2.end_wall_time = Long.valueOf(jUptimeMillis);
                builder.time_info = builder2.build();
                copyOnWriteArrayListLIZ.add(builder.build());
            }
        }
    };
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(263));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 46));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 47));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 45));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 44));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 48));
    public volatile boolean LJIIL;
    public boolean LJIILIIL;

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LJI() {
        LJII().LIZ = Long.valueOf(SystemClock.uptimeMillis());
    }

    public final SlowLaunchModel LJII() {
        return (SlowLaunchModel) this.LIZLLL.getValue();
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LIZIZ() {
        if (this.LIZIZ) {
            C1273100j7p.LIZ.log("SlowLaunchTracer", "markActivityCreateStart");
            Handler handlerLIZ = C0ITO.LIZ.LIZ();
            Runnable runnable = (Runnable) this.LJIIJ.getValue();
            InterfaceC1273250j84 interfaceC1273250j84 = this.LIZ;
            Intrinsics.checkNotNull(interfaceC1273250j84);
            handlerLIZ.postDelayed(runnable, interfaceC1273250j84.LIZIZ());
        }
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LIZLLL() {
        if (this.LIZIZ) {
            C1273100j7p.LIZ.log("SlowLaunchTracer", "markApplicationCreateEnd");
            this.LJIIL = true;
            ((CopyOnWriteArrayList) this.LJI.getValue()).clear();
            C0ITO c0ito = C0ITO.LIZ;
            QmiHandler.removeCallbacks2(c0ito.LIZ(), (Runnable) this.LJII.getValue());
            QmiHandler.removeCallbacks2(c0ito.LIZ(), (Runnable) this.LJIIIZ.getValue());
        }
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void report() {
        this.LIZIZ = false;
        C1273910j98 c1273910j98 = C1273890j96.LIZIZ;
        if (c1273910j98 != null) {
            C1274660jAL consumer = this.LJFF;
            Intrinsics.checkNotNullParameter(consumer, "consumer");
            c1273910j98.LIZ.remove(consumer);
        }
        ScalpelRunnableCollector.LIZLLL.decrementAndGet();
        C0ITO.LIZ.LIZ().post(new ARunnableS17S0110000_27(this, 0));
    }

    @Override // X.InterfaceC1273130j7s
    public final void LIZ() {
        if (this.LIZIZ) {
            C1273100j7p.LIZ.log("SlowLaunchTracer", "markActivityCreateStart");
            this.LIZIZ = false;
            this.LJIILIIL = true;
            ((CopyOnWriteArrayList) this.LJI.getValue()).clear();
            C0ITO c0ito = C0ITO.LIZ;
            QmiHandler.removeCallbacks2(c0ito.LIZ(), (Runnable) this.LJII.getValue());
            QmiHandler.removeCallbacks2(c0ito.LIZ(), (Runnable) this.LJIIIZ.getValue());
            C1273910j98 c1273910j98 = C1273890j96.LIZIZ;
            if (c1273910j98 != null) {
                C1274660jAL consumer = this.LJFF;
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                c1273910j98.LIZ.remove(consumer);
            }
            ScalpelRunnableCollector.LIZLLL.decrementAndGet();
            LJII().LIZ();
        }
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.LIZIZ) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            LaunchStepInfo launchStepInfo = LJII().LIZLLL.LIZ().get(name);
            if (launchStepInfo != null) {
                launchStepInfo.timeInfo.endWallTime = Long.valueOf(jUptimeMillis);
                launchStepInfo.timeInfo.endCpuTime = Long.valueOf(jCurrentThreadTimeMillis);
            }
        }
    }

    @Override // X.C1273020j7h, X.InterfaceC1273130j7s
    public final void LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.LIZIZ) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            ConcurrentHashMap<String, LaunchStepInfo> concurrentHashMapLIZ = LJII().LIZLLL.LIZ();
            LaunchStepInfo.Builder builder = new LaunchStepInfo.Builder();
            builder.name = name;
            TimeInfo.Builder builder2 = new TimeInfo.Builder();
            builder2.start_wall_time = Long.valueOf(jUptimeMillis);
            builder2.start_cpu_time = Long.valueOf(jCurrentThreadTimeMillis);
            builder.time_info = builder2.build();
            LaunchStepInfo launchStepInfoBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(launchStepInfoBuild, "Builder().also { _launchStepBuilder ->\n                    _launchStepBuilder.name = name\n                    _launchStepBuilder.time_info = TimeInfo.Builder().also { _timeBuilder ->\n                        _timeBuilder.start_wall_time = upTime\n                        _timeBuilder.start_cpu_time = cpuTime\n                    }.build()\n                }.build()");
            concurrentHashMapLIZ.put(name, launchStepInfoBuild);
        }
    }

    @Override // X.InterfaceC1273130j7s
    public final void LJFF(ScalpelSlowLaunchConfig slowLaunchConfig) {
        Intrinsics.checkNotNullParameter(slowLaunchConfig, "slowLaunchConfig");
        this.LIZ = slowLaunchConfig;
        this.LIZIZ = true;
        C1273890j96.LIZ.LIZ();
        C1273910j98 c1273910j98 = C1273890j96.LIZIZ;
        if (c1273910j98 != null) {
            c1273910j98.LIZLLL(this.LJFF);
        }
        List enableTypeList = CollectionsKt__CollectionsKt.listOf((Object[]) new PerfInfoType[]{PerfInfoType.TypeBlockGc, PerfInfoType.TypeRunnable, PerfInfoType.TypeLock, PerfInfoType.TypeIo, PerfInfoType.TypeLaunchTask});
        Lazy lazy = ScalpelPerfConfigManager.LIZ;
        synchronized (ScalpelPerfConfigManager.class) {
            Intrinsics.checkNotNullParameter(enableTypeList, "enableTypeList");
            PerfDataManager.LIZ(enableTypeList);
        }
        PerfDataManager.LIZJ((C1274530jA8) this.LJIIJJI.getValue());
        C0ITO.LIZ.LIZ().postDelayed((Runnable) this.LJIIIZ.getValue(), slowLaunchConfig.LJ());
    }
}
