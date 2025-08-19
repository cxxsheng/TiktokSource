package com.bytedance.scalpel.simplelaunch;

import X.C1274650jAK;
import X.InterfaceC1273920j99;
import android.os.SystemClock;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.scalpel.protos.MsgInfo;
import com.bytedance.scalpel.protos.TimeInfo;
import com.bytedance.scalpel.simplelaunch.LaunchPerfCollector;
import com.bytedance.scalpel.slowlaunch.SlowLaunchModel;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class LaunchPerfCollector {
    public boolean LJIIIIZZ;
    public volatile int LJIIJJI;
    public final List<PerfInfoType> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new PerfInfoType[]{PerfInfoType.TypeBlockGc, PerfInfoType.TypeRunnable, PerfInfoType.TypeLock, PerfInfoType.TypeIo, PerfInfoType.TypeLaunchTask, PerfInfoType.TypeBinder, PerfInfoType.TypeCpu});
    public String LIZIZ = "empty";
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(244));
    public final C1274650jAK LIZLLL = new InterfaceC1273920j99() { // from class: X.0jAK
        @Override // X.InterfaceC1273920j99
        public final void LIZJ(long j, long j2, String str) {
        }

        @Override // X.InterfaceC1273920j99
        public final void LIZIZ(String str) {
            LaunchPerfCollector launchPerfCollector = this.LIZ;
            if (str == null) {
                str = "empty";
            }
            launchPerfCollector.LIZIZ = str;
        }

        @Override // X.InterfaceC1273920j99
        public final void LIZ(long j, long j2, long j3, long j4) {
            if (this.LIZ.LIZ().LJ.LIZ().size() < 100) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                CopyOnWriteArrayList<MsgInfo> copyOnWriteArrayListLIZ = this.LIZ.LIZ().LJ.LIZ();
                MsgInfo.Builder builder = new MsgInfo.Builder();
                builder.name = this.LIZ.LIZIZ;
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
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(245));
    public long LJFF = 100;
    public int LJI = 3;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 39));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 40));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 41));
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 38));

    public final SlowLaunchModel LIZ() {
        return (SlowLaunchModel) this.LIZJ.getValue();
    }
}
