package com.ss.android.ugc.aweme.degrade;

import X.C1233150i5O;
import X.C1275330jBQ;
import X.C19853012fF;
import X.C816430Vte;
import Y.ARunnableS363S0100000_27;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BizDegradeStrategy {
    public static boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(532));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(523));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(528));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(525));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(529));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(531));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(530));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(527));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(526));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(524));

    public static Keva LJ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Integer] */
    @JvmStatic
    public static final void LJI() {
        if (LIZ) {
            return;
        }
        C1233150i5O c1233150i5O = (C1233150i5O) LIZLLL.getValue();
        if (c1233150i5O.LIZJ.compareAndSet(false, true) && !c1233150i5O.LIZLLL) {
            synchronized (c1233150i5O.LJ) {
                if (!c1233150i5O.LIZLLL && c1233150i5O.LIZIZ.size() > 0) {
                    c1233150i5O.LIZ.postDelayed(new ARunnableS363S0100000_27(c1233150i5O, 92), 1000L);
                    c1233150i5O.LIZLLL = true;
                }
            }
        }
        LIZ = true;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (!TetrisExecutor.LJIILL) {
            TetrisExecutor.LJIILL = true;
            TetrisExecutor.LIZ.getClass();
            Lazy lazy = TetrisExecutor.LJIIJ;
            if (!((List) lazy.getValue()).isEmpty()) {
                Iterator it = ((List) lazy.getValue()).iterator();
                while (it.hasNext()) {
                    C19853012fF.LIZ((Runnable) it.next());
                }
            }
        }
        callResult.value = Unit.INSTANCE;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 0;
        }
        callScope.getCallResult();
    }

    @JvmStatic
    public static final boolean LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (((Boolean) LIZJ.getValue()).booleanValue()) {
            return ArraysKt___ArraysKt.contains(C1275330jBQ.LIZ, name);
        }
        if (!C816430Vte.LIZ) {
            return false;
        }
        return ((Set) LJ.getValue()).contains(name);
    }

    @JvmStatic
    public static final boolean LJFF(String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (!C816430Vte.LIZ) {
            return false;
        }
        if (!ArraysKt___ArraysKt.contains((String[]) LJFF.getValue(), taskName) && !ArraysKt___ArraysKt.contains((String[]) LJIIIIZZ.getValue(), taskName)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZJ(String name, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(name, "name");
        LIZIZ(((C1233150i5O) LIZLLL.getValue()).LJFF.LIZ(), name, block);
    }

    @JvmStatic
    public static final void LIZLLL(String name, final Function0 block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            ((C1233150i5O) LIZLLL.getValue()).LIZ(0L, new Runnable() { // from class: X.07pO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.deg.biz5", "del1witcon18", "java/lang/Exception", ProfileManager.VERSION);
            block.invoke();
        }
    }

    @JvmStatic
    public static final void LIZIZ(long j, String name, final Function0 block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!LIZ(name)) {
            block.invoke();
            return;
        }
        try {
            ((C1233150i5O) LIZLLL.getValue()).LIZ(j, new Runnable() { // from class: X.0Jay
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.deg.biz5", "del1exe", "java/lang/Exception", ProfileManager.VERSION);
            block.invoke();
        }
    }
}
