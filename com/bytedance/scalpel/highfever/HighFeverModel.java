package com.bytedance.scalpel.highfever;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.protos.MethodStack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class HighFeverModel {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(233));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(228));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(227));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(101));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(234));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(232));
    public final Lazy LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(231));
    public final Lazy LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(230));
    public final Lazy LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(229));

    public final CopyOnWriteArrayList<MethodStack> LIZ() {
        return (CopyOnWriteArrayList) this.LJIIIZ.getValue();
    }

    public final ConcurrentHashMap<String, Long> LIZIZ() {
        return (ConcurrentHashMap) this.LJII.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("triggerIngTime:");
        sb.append(this.LIZ);
        sb.append(", reportTime:");
        sb.append(this.LIZJ);
        sb.append(", powerInfoList: ");
        sb.append(((CopyOnWriteArrayList) this.LJ.getValue()).size());
        sb.append(", cpuInfoList: ");
        sb.append(((CopyOnWriteArrayList) this.LJFF.getValue()).size());
        sb.append(", clusterFreqInfoList: ");
        sb.append(((CopyOnWriteArrayList) this.LJI.getValue()).size());
        sb.append(", trafficInfoMap:");
        sb.append(LIZIZ().size());
        sb.append(", runnableInfoList:");
        sb.append(((CopyOnWriteArrayList) this.LJIIIIZZ.getValue()).size());
        sb.append(", methodStackList:");
        sb.append(LIZ().size());
        return StringBuilderCache.release(sb);
    }
}
