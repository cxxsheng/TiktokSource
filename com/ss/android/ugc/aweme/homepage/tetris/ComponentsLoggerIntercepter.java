package com.ss.android.ugc.aweme.homepage.tetris;

import X.C0O4I;
import X.C0O4J;
import X.C0UW4;
import X.C1259950imc;
import X.C1284600jQN;
import X.C1286050jSi;
import X.C19853012fF;
import X.C335201Br;
import X.C997103oM;
import X.RunnableC1241450iIm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.degrade.experiment.ComponentDegradeConfigExp;
import com.ss.android.ugc.aweme.degrade.experiment.ComponentDegradeOptExp;
import com.ss.android.ugc.aweme.degrade.experiment.ComponentToBackgroundListExp;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS146S0400000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ComponentsLoggerIntercepter implements C0UW4<State> {
    public static final ComponentsLoggerIntercepter LIZ = new ComponentsLoggerIntercepter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(936));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(937));

    public static String LIZJ(String str, State state, C0O4J c0o4j) {
        String str2 = (String) ((Map) LIZIZ.getValue()).get(str);
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = (String) ((Map) LIZJ.getValue()).get(state);
        if (str4 != null) {
            str3 = str4;
        }
        String strKey = c0o4j.key();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(str3);
        sb.append(strKey);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(Object obj, State state, C0O4J component) {
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(component, "component");
        String str2 = "";
        if (obj == null || (str = (String) ((Map) LIZIZ.getValue()).get(obj.getClass().getSimpleName())) == null) {
            str = "";
        }
        String str3 = (String) ((Map) LIZJ.getValue()).get(state);
        if (str3 != null) {
            str2 = str3;
        }
        String simpleName = component.getClass().getSimpleName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        sb.append(simpleName);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0UW4
    public final void LIZIZ(List componentStateInfos, Object state, String holderName, Function0 run) {
        Intrinsics.checkNotNullParameter(componentStateInfos, "componentStateInfos");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(holderName, "holderName");
        Intrinsics.checkNotNullParameter(run, "run");
        run.invoke();
    }

    @Override // X.C0UW4
    public final void LIZ(C0O4I componentStateInfo, Object obj, Object obj2, String holderName, Function0 run) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(componentStateInfo, "componentStateInfo");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(holderName, "holderName");
        Intrinsics.checkNotNullParameter(run, "run");
        C1259950imc c1259950imc = C997103oM.LIZ;
        boolean z = false;
        if (c1259950imc.LJ) {
            C335201Br.LIZ.getClass();
            if (C335201Br.LIZIZ) {
                String strLIZLLL = LIZLLL(obj2, state, componentStateInfo.LIZIZ);
                c1259950imc.LIZLLL(strLIZLLL, false);
                C1286050jSi c1286050jSi = C1284600jQN.LIZ;
                if (c1286050jSi != null) {
                    c1286050jSi.LIZLLL("launch", strLIZLLL);
                }
                System.currentTimeMillis();
                run.invoke();
                C1286050jSi c1286050jSi2 = C1284600jQN.LIZ;
                if (c1286050jSi2 != null) {
                    c1286050jSi2.LIZ("launch", strLIZLLL);
                }
                c1259950imc.LJI(strLIZLLL, false);
                return;
            }
        }
        ALambdaS146S0400000_27 aLambdaS146S0400000_27 = new ALambdaS146S0400000_27(run, (Function0<Unit>) obj2, (Object) state, (State) componentStateInfo, (C0O4I<State>) 2);
        if (((Boolean) ComponentDegradeOptExp.LIZ.getValue()).booleanValue()) {
            String key = LIZJ(holderName, state, componentStateInfo.LIZIZ);
            if (((Set) ComponentDegradeConfigExp.LJFF.getValue()).contains(key)) {
                return;
            }
            if (((Set) ComponentDegradeConfigExp.LIZLLL.getValue()).contains(key)) {
                TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
                Intrinsics.checkNotNullParameter(key, "key");
                if (TetrisExecutor.LJIILL) {
                    aLambdaS146S0400000_27.invoke();
                    return;
                } else {
                    TetrisExecutor.LIZ.getClass();
                    ((List) TetrisExecutor.LJIIJ.getValue()).add(new RunnableC1241450iIm(key, aLambdaS146S0400000_27));
                    return;
                }
            }
            if (((Set) ComponentDegradeConfigExp.LJ.getValue()).contains(key)) {
                TetrisExecutor.LIZ.getClass();
                TetrisExecutor.LIZJ(key, aLambdaS146S0400000_27, false);
                return;
            }
            if (((Set) ComponentDegradeConfigExp.LJI.getValue()).contains(key)) {
                TetrisExecutor tetrisExecutor2 = TetrisExecutor.LIZ;
                if (ComponentDegradeConfigExp.LIZ().getSpreadType() == 1) {
                    z = true;
                }
                tetrisExecutor2.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                RunnableC1241450iIm runnableC1241450iIm = new RunnableC1241450iIm(key, aLambdaS146S0400000_27);
                TetrisExecutor.LJIIIZ.add(runnableC1241450iIm);
                if (z) {
                    ThreadUtils.runOnUiThread(runnableC1241450iIm);
                    return;
                } else {
                    C19853012fF.LIZ(runnableC1241450iIm);
                    return;
                }
            }
            aLambdaS146S0400000_27.invoke();
            return;
        }
        Lazy lazy = ComponentToBackgroundListExp.LIZIZ;
        if ((true ^ ((Set) lazy.getValue()).isEmpty()) && ((Set) lazy.getValue()).contains(LIZJ(holderName, state, componentStateInfo.LIZIZ))) {
            TetrisExecutor.LIZ.getClass();
            TetrisExecutor.LIZLLL(aLambdaS146S0400000_27, false);
        } else {
            aLambdaS146S0400000_27.invoke();
        }
    }
}
