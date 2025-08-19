package com.ss.android.ugc.aweme.tetris;

import X.C19853012fF;
import X.RunnableC1241450iIm;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TetrisExecutor {
    public static boolean LJIIJJI;
    public static boolean LJIIL;
    public static volatile boolean LJIILL;
    public static final TetrisExecutor LIZ = new TetrisExecutor();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(879));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1393));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1394));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(961));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(960));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(962));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(963));
    public static Set<String> LJIIIIZZ = new LinkedHashSet();
    public static final Set<Runnable> LJIIIZ = new LinkedHashSet();
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1392));
    public static final boolean LJIILIIL = true;
    public static final boolean LJIILJJIL = true;

    public static void LJ(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!LJIILJJIL) {
            block.invoke();
        } else {
            ((ExecutorService) LIZLLL.getValue()).execute(new Runnable() { // from class: X.07pX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        }
    }

    public static void LIZIZ(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!LJIILIIL) {
            block.invoke();
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.07pV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                block.invoke();
            }
        };
        ((List) LJII.getValue()).add(runnable);
        C19853012fF.LIZ(runnable);
    }

    public static void LIZLLL(final Function0 block, boolean z) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (z && !LJIILJJIL) {
            block.invoke();
        } else {
            ((ExecutorService) LIZJ.getValue()).execute(new Runnable() { // from class: X.07pW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        }
    }

    public static void LIZ(String key, Function0 block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        if (LJIIIIZZ.contains(key)) {
            List list = (List) LJI.getValue();
            boolean z = LJIIJJI;
            RunnableC1241450iIm runnableC1241450iIm = new RunnableC1241450iIm(key, block);
            if (!z) {
                runnableC1241450iIm.run();
                return;
            } else {
                list.add(runnableC1241450iIm);
                return;
            }
        }
        block.invoke();
    }

    public static void LIZJ(String key, Function0 block, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        if (z && !LJIILIIL) {
            block.invoke();
            return;
        }
        List list = (List) LJ.getValue();
        boolean z2 = LJIIJJI;
        RunnableC1241450iIm runnableC1241450iIm = new RunnableC1241450iIm(key, block);
        if (!z2) {
            runnableC1241450iIm.run();
        } else {
            list.add(runnableC1241450iIm);
        }
    }
}
