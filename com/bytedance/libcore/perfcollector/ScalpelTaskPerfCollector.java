package com.bytedance.libcore.perfcollector;

import X.C0ITO;
import X.C1274580jAD;
import X.C1274860jAf;
import Y.ARunnableS155S0000000_27;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigItem;
import com.bytedance.libcore.perfconfig.ScalpelPerfDataConfig;
import com.bytedance.scalpel.protos.TaskInfo;
import com.bytedance.scalpel.protos.TimeInfo;
import com.bytedance.scalpel.protos.TimeStampRange;
import com.squareup.wire.Message;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelTaskPerfCollector extends C1274580jAD {
    public static int LIZJ;
    public static final ScalpelTaskPerfCollector LIZIZ = new ScalpelTaskPerfCollector();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(195));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(196));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(192));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(194));
    public static final CopyOnWriteArrayList<Triple<Long, PerfInfoType, Message<?, ?>>> LJII = new CopyOnWriteArrayList<>();
    public static final ARunnableS155S0000000_27 LJIIIIZZ = new ARunnableS155S0000000_27(1);

    @Override // X.C1274580jAD, X.InterfaceC1273570j8a
    public final void init() {
        ((C1274860jAf) LJI.getValue()).init();
    }

    @Override // X.C1274580jAD, X.InterfaceC1273540j8X
    public final void start() {
        this.LIZ = true;
        C0ITO.LIZ.LIZ().postDelayed(LJIIIIZZ, 20000L);
    }

    @Override // X.C1274580jAD
    public final ScalpelPerfConfigItem LIZIZ(String threadName) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        if (Intrinsics.areEqual(threadName, "main")) {
            return ((ScalpelPerfDataConfig) LJ.getValue()).getMainThreadConfig();
        }
        return ((ScalpelPerfDataConfig) LJ.getValue()).getSubThreadConfig();
    }

    public final void LJI(final long j, final long j2, final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZJ(new Function0<Unit>() { // from class: com.bytedance.libcore.perfcollector.ScalpelTaskPerfCollector$endTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ScalpelTaskPerfCollector scalpelTaskPerfCollector = ScalpelTaskPerfCollector.LIZIZ;
                scalpelTaskPerfCollector.getClass();
                Lazy lazy = ScalpelTaskPerfCollector.LIZLLL;
                final TaskInfo taskInfo = (TaskInfo) ((ConcurrentHashMap) lazy.getValue()).get(name);
                if (taskInfo != null) {
                    final long j3 = j;
                    final long j4 = j2;
                    scalpelTaskPerfCollector.LIZJ(new Function0<Unit>() { // from class: com.bytedance.libcore.perfcollector.ScalpelTaskPerfCollector$endTask$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x00c6  */
                        @Override // kotlin.jvm.functions.Function0
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                            /*
                                Method dump skipped, instructions count: 291
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.libcore.perfcollector.ScalpelTaskPerfCollector$endTask$1$1$1.invoke():java.lang.Object");
                        }
                    });
                }
                ((ConcurrentHashMap) lazy.getValue()).remove(name);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJFF(final long j, final long j2, final String name, final String threadName) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        LIZJ(new Function0<Unit>() { // from class: com.bytedance.libcore.perfcollector.ScalpelTaskPerfCollector$beginTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ScalpelTaskPerfCollector.LIZIZ.getClass();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ScalpelTaskPerfCollector.LIZLLL.getValue();
                String str = name;
                TaskInfo.Builder builder = new TaskInfo.Builder();
                String str2 = name;
                String str3 = threadName;
                long j3 = j;
                long j4 = j2;
                builder.name = str2;
                builder.thread_name = str3;
                TimeInfo.Builder builder2 = new TimeInfo.Builder();
                builder2.start_wall_time = Long.valueOf(j3);
                builder2.start_cpu_time = Long.valueOf(j4);
                builder.time_info = builder2.build();
                TimeStampRange.Builder builder3 = new TimeStampRange.Builder();
                builder3.start_timestamp = Long.valueOf(System.currentTimeMillis());
                builder3.end_timestamp = 0L;
                builder.time_stamp_range = builder3.build();
                TaskInfo taskInfoBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(taskInfoBuild, "Builder().also { _taskBuilder ->\n                _taskBuilder.name = name\n                _taskBuilder.thread_name = threadName\n                _taskBuilder.time_info = TimeInfo.Builder().also { _timeBuilder ->\n                    _timeBuilder.start_wall_time = uptime\n                    _timeBuilder.start_cpu_time = cpuTime\n                }.build()\n                _taskBuilder.time_stamp_range = TimeStampRange.Builder().also {_timeStampRangeBuilder ->\n                    _timeStampRangeBuilder.start_timestamp = System.currentTimeMillis()\n                    _timeStampRangeBuilder.end_timestamp = 0\n                }.build()\n            }.build()");
                concurrentHashMap.put(str, taskInfoBuild);
                return Unit.INSTANCE;
            }
        });
    }
}
