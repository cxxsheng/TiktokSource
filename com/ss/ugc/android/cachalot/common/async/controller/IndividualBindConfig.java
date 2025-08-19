package com.ss.ugc.android.cachalot.common.async.controller;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class IndividualBindConfig {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Function0<Boolean> LJ;
    public final Function0<Unit> LJFF;
    public final Function1<RecyclerView.ViewHolder, Unit> LJI;
    public final ExecutorService LJII;
    public final Long LJIIIIZZ;
    public final boolean LJIIIZ;

    public IndividualBindConfig() {
        this(false, false, false, false, null, null, null, null, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndividualBindConfig)) {
            return false;
        }
        IndividualBindConfig individualBindConfig = (IndividualBindConfig) obj;
        return this.LIZ == individualBindConfig.LIZ && this.LIZIZ == individualBindConfig.LIZIZ && this.LIZJ == individualBindConfig.LIZJ && this.LIZLLL == individualBindConfig.LIZLLL && Intrinsics.areEqual(this.LJ, individualBindConfig.LJ) && Intrinsics.areEqual(this.LJFF, individualBindConfig.LJFF) && Intrinsics.areEqual(this.LJI, individualBindConfig.LJI) && Intrinsics.areEqual(this.LJII, individualBindConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, individualBindConfig.LJIIIIZZ) && this.LJIIIZ == individualBindConfig.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        ExecutorService executorService = this.LJII;
        int iHashCode2 = (iHashCode + (executorService == null ? 0 : executorService.hashCode())) * 31;
        Long l = this.LJIIIIZZ;
        return ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndividualBindConfig(forceBindOnMainThread=");
        sb.append(this.LIZ);
        sb.append(", notAllowDoPreloadOnMainThread=");
        sb.append(this.LIZIZ);
        sb.append(", bindNow=");
        sb.append(this.LIZJ);
        sb.append(", forcePreBind=");
        sb.append(this.LIZLLL);
        sb.append(", canContinue=");
        sb.append(this.LJ);
        sb.append(", onComplete=");
        sb.append(this.LJFF);
        sb.append(", onViewHolderCreated=");
        sb.append(this.LJI);
        sb.append(", executor=");
        sb.append(this.LJII);
        sb.append(", timeout=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isOffScreenPreBind=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getBindNow() {
        return this.LIZJ;
    }

    public final Function0<Boolean> getCanContinue() {
        return this.LJ;
    }

    public final ExecutorService getExecutor() {
        return this.LJII;
    }

    public final boolean getForceBindOnMainThread() {
        return this.LIZ;
    }

    public final boolean getForcePreBind() {
        return this.LIZLLL;
    }

    public final boolean getNotAllowDoPreloadOnMainThread() {
        return this.LIZIZ;
    }

    public final Function0<Unit> getOnComplete() {
        return this.LJFF;
    }

    public final Function1<RecyclerView.ViewHolder, Unit> getOnViewHolderCreated() {
        return this.LJI;
    }

    public final Long getTimeout() {
        return this.LJIIIIZZ;
    }

    public IndividualBindConfig(boolean z, boolean z2, boolean z3, boolean z4, Function0 canContinue, Function0 onComplete, Function1 onViewHolderCreated, ExecutorService executorService, Long l, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        z4 = (i & 8) != 0 ? false : z4;
        canContinue = (i & 16) != 0 ? AFLambdaS347S0000000_49.get$arr$(189) : canContinue;
        onComplete = (i & 32) != 0 ? AFLambdaS347S0000000_49.get$arr$(BuildConfig.VERSION_CODE) : onComplete;
        onViewHolderCreated = (i & 64) != 0 ? AFLambdaS408S0000000_49.get$arr$(59) : onViewHolderCreated;
        executorService = (i & 128) != 0 ? null : executorService;
        l = (i & 256) != 0 ? null : l;
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onViewHolderCreated, "onViewHolderCreated");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = canContinue;
        this.LJFF = onComplete;
        this.LJI = onViewHolderCreated;
        this.LJII = executorService;
        this.LJIIIIZZ = l;
        this.LJIIIZ = false;
    }
}
