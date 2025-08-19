package com.ss.android.ugc.aweme.pad_impl.performance.base;

import X.C2336501GRh;
import X.C786160Ulv;
import X.C786190Uly;
import com.ss.android.ugc.aweme.pad_impl.performance.experiment.PadEventDistributorExperiment;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class CpuMonitor {
    public static volatile boolean LIZLLL;
    public static volatile C2336501GRh LJII;
    public static final CpuMonitor LIZ = new CpuMonitor();
    public static final long LIZIZ = PadEventDistributorExperiment.LIZ().LIZ();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(789));
    public static long LJ = -1;
    public static final LinkedBlockingQueue<C786190Uly> LJFF = new LinkedBlockingQueue<>();
    public static final ConcurrentHashMap<String, C786160Ulv> LJI = new ConcurrentHashMap<>();
}
