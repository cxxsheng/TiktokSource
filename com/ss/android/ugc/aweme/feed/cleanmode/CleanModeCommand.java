package com.ss.android.ugc.aweme.feed.cleanmode;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CleanModeCommand {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public final int LJI;
    public int LJII;
    public List<Integer> LJIIIIZZ;
    public boolean LJIIIZ;

    public final void LIZIZ() {
        this.LJII &= -2;
    }

    public final void LIZJ() {
        this.LJII &= -9;
    }

    public final void LIZLLL() {
        this.LJII &= -3;
    }

    public final CleanModeCommand LJ() {
        return (CleanModeCommand) this.LIZJ.getValue();
    }

    public final boolean LJFF() {
        if ((this.LJII & 4) == 4) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if ((this.LJII & 1) == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if ((this.LJII & 2) == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public final void LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.LJII &= -5;
    }

    public final String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stateOn: ");
        sb.append(this.LIZ);
        sb.append(", caller: ");
        sb.append(this.LIZIZ);
        sb.append(", priority: ");
        sb.append(this.LIZLLL);
        sb.append(", autoQuit: ");
        sb.append(this.LJFF);
        sb.append(", seekbar:");
        if ((this.LJII & 8) == 8) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIIZZ(List skipViews) {
        Intrinsics.checkNotNullParameter(skipViews, "skipViews");
        this.LJIIIIZZ.addAll(skipViews);
    }

    public CleanModeCommand(boolean z, String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.LIZ = z;
        this.LIZIZ = requestId;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 293));
        this.LIZLLL = 1;
        this.LJ = -1;
        this.LJFF = true;
        this.LJI = 4;
        this.LJII = 47;
        this.LJIIIIZZ = new ArrayList();
    }
}
