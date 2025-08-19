package com.bytedance.timonbase.v2.kit;

import X.C1242550iKY;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public interface ITimonSystem<T> {
    HookType LIZ();

    ExecuteResult LIZIZ(C1242550iKY<T> c1242550iKY);

    void LIZJ();

    boolean LIZLLL();

    boolean LJ(C1242550iKY<T> c1242550iKY);

    Domain domain();

    String name();

    Stage stage();

    public static class ExecuteResult {
        public final int LIZ;
        public final Function0<Map<String, String>> LIZIZ;
        public final Map<String, Object> LIZJ;

        /* JADX WARN: Multi-variable type inference failed */
        public ExecuteResult(int i, Function0<? extends Map<String, String>> function0, Map<String, ? extends Object> map) {
            this.LIZ = i;
            this.LIZIZ = function0;
            this.LIZJ = map;
        }

        public /* synthetic */ ExecuteResult(int i, AFLambdaS325S0000000_27 aFLambdaS325S0000000_27, int i2) {
            this(i, (Function0<? extends Map<String, String>>) ((i2 & 2) != 0 ? AFLambdaS325S0000000_27.get$arr$(373) : aFLambdaS325S0000000_27), (Map<String, ? extends Object>) null);
        }
    }
}
