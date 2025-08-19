package com.bytedance.lighten.core.executor;

import X.C1IV7;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.Executor;

/* loaded from: classes50.dex */
public final class ExecutorSupplierConfig {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final ExecutorTransformer LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final boolean LJIIJJI;

    public interface ExecutorTransformer {

        /* loaded from: classes37.dex */
        public enum ExecutorType {
            IO,
            DECODE,
            BACKGROUND,
            LIGHT_WEIGHT_BACKGROUND
        }

        Executor LIZ(Executor executor, ExecutorType executorType);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExecutorSupplierConfig{mEnable=");
        sb.append(this.LIZ);
        sb.append(", mUsePriorityExecutor=");
        sb.append(this.LIZIZ);
        sb.append(", mNumCpuBoundThreads=");
        sb.append(this.LIZJ);
        sb.append(", mIOBoundExecutorPriority=");
        sb.append(this.LIZLLL);
        sb.append(", mDecodeExecutorPriority=");
        sb.append(this.LJ);
        sb.append(", mBackgroundExecutorPriority=");
        sb.append(this.LJFF);
        sb.append(", mLightWeightBackgroundExecutorPriority=");
        sb.append(this.LJI);
        sb.append(", mIOBoundThreadPoolSize=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mDecodeThreadPoolSize=");
        sb.append(this.LJIIIZ);
        sb.append(", mLightWeightBackgroundThreadPoolSize=");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ExecutorSupplierConfig(C1IV7 c1iv7) {
        this.LIZ = c1iv7.LIZ;
        this.LIZIZ = c1iv7.LIZIZ;
        this.LIZJ = c1iv7.LIZJ;
        this.LIZLLL = c1iv7.LIZLLL;
        this.LJ = c1iv7.LJ;
        this.LJFF = c1iv7.LJFF;
        this.LJI = c1iv7.LJI;
        this.LJII = c1iv7.LJII;
        this.LJIIIIZZ = c1iv7.LJIIIIZZ;
        this.LJIIIZ = c1iv7.LJIIIZ;
        this.LJIIJ = c1iv7.LJIIJ;
        this.LJIIJJI = c1iv7.LJIIJJI;
    }
}
